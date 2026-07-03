package com.m1zaru.kasir_toko_komputer.gui;

import com.m1zaru.kasir_toko_komputer.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

public class TransaksiPanel extends JPanel {

    private final MainFrame mainFrame;
    private Kasir     kasir;
    private Transaksi transaksi;

    private JLabel lblIdTrx;
    private JLabel lblStatus;

    private DefaultTableModel barangModel;
    private JTable            barangTable;

    private DefaultTableModel keranjangModel;
    private JTable            keranjangTable;

    private JPanel      panelPilih;
    private JPanel      panelBayar;
    private CardLayout  innerCard;
    private JPanel      innerContainer;

    private JTextField tfQty;
    private JLabel     lblStokInfo;
    private JLabel     lblQtyError;

    private JLabel lblSubtotal, lblDiskon, lblPajak, lblGrandTotal;

    private JTextField tfBayar;
    private JLabel     lblBayarError;

    private JButton btnTambahItem;
    private JButton btnSelesaiPilih;
    private JButton btnBayar;

    public TransaksiPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(AppTheme.BG_DARK);
        setLayout(new BorderLayout(0, 0));
        buildUI();
    }

    private void buildUI() {
        add(makeHeader(), BorderLayout.NORTH);

        JPanel left  = makeLeftPanel();
        JPanel right = makeRightPanel();

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(500);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setBackground(AppTheme.BG_DARK);
        split.setContinuousLayout(true);
        add(split, BorderLayout.CENTER);
    }

    private JPanel makeHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BG_CARD);
        header.setBorder(new EmptyBorder(16, 28, 16, 28));

        JPanel left = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JButton btnBack = AppTheme.makeSecondaryButton("Kembali");
        btnBack.setIcon(FontIcon.of(FontAwesomeSolid.ARROW_LEFT, 12, AppTheme.TEXT_MUTED));
        btnBack.addActionListener(e -> {
            int ok = JOptionPane.showConfirmDialog(mainFrame,
                    "Transaksi akan dibatalkan. Lanjutkan?", "Batalkan Transaksi",
                    JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) mainFrame.navigateTo(MainFrame.CARD_MENU);
        });

        JPanel titleRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        titleRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.SHOPPING_CART, 16, AppTheme.ACCENT2)));
        titleRow.add(AppTheme.makeLabel("Transaksi Baru", AppTheme.FONT_HEADING, AppTheme.ACCENT2));

        left.add(btnBack);
        left.add(Box.createHorizontalStrut(16));
        left.add(titleRow);

        lblIdTrx = AppTheme.makeLabel("", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblIdTrx.setHorizontalAlignment(SwingConstants.RIGHT);

        header.add(left, BorderLayout.WEST);
        header.add(lblIdTrx, BorderLayout.EAST);
        return header;
    }

    private JPanel makeLeftPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(AppTheme.BG_DARK);
        panel.setBorder(new EmptyBorder(20, 24, 20, 12));

        panel.add(AppTheme.makeLabel("Daftar Barang", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), BorderLayout.NORTH);

        String[] cols = {"Kode", "Nama Barang", "Harga", "Stok"};
        barangModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        barangTable = new JTable(barangModel);
        AppTheme.styleTable(barangTable);
        barangTable.getColumnModel().getColumn(0).setPreferredWidth(70);
        barangTable.getColumnModel().getColumn(1).setPreferredWidth(210);
        barangTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        barangTable.getColumnModel().getColumn(3).setPreferredWidth(60);
        barangTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(AppTheme.makeScrollPane(barangTable), BorderLayout.CENTER);

        JPanel qtyPanel = AppTheme.makeCardPanel();
        qtyPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.gridx = 0; gbc.weightx = 1;

        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 6, 0);
        lblStokInfo = AppTheme.makeLabel("Pilih barang dari tabel di atas", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        qtyPanel.add(lblStokInfo, gbc);

        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 6, 0);
        JPanel qtyRow = AppTheme.transparentPanel(new BorderLayout(10, 0));
        tfQty = AppTheme.makeTextField(6);
        tfQty.setPreferredSize(new Dimension(0, 38));
        btnTambahItem = AppTheme.makeSuccessButton("Tambah ke Keranjang");
        btnTambahItem.setIcon(FontIcon.of(FontAwesomeSolid.CART_PLUS, 13, AppTheme.TEXT_PRIMARY));
        qtyRow.add(AppTheme.makeLabel("Jumlah:", AppTheme.FONT_LABEL, AppTheme.TEXT_PRIMARY), BorderLayout.WEST);
        qtyRow.add(tfQty, BorderLayout.CENTER);
        qtyRow.add(btnTambahItem, BorderLayout.EAST);
        qtyPanel.add(qtyRow, gbc);

        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 0, 0);
        lblQtyError = AppTheme.makeLabel(" ", AppTheme.FONT_SMALL, AppTheme.DANGER);
        qtyPanel.add(lblQtyError, gbc);

        panel.add(qtyPanel, BorderLayout.SOUTH);

        btnTambahItem.addActionListener(e -> tambahItemKeKeranjang());
        return panel;
    }

    private JPanel makeRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(AppTheme.BG_DARK);
        panel.setBorder(new EmptyBorder(20, 12, 20, 24));

        panel.add(AppTheme.makeLabel("Keranjang", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), BorderLayout.NORTH);

        String[] cols = {"Nama Barang", "Qty", "Subtotal"};
        keranjangModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        keranjangTable = new JTable(keranjangModel);
        AppTheme.styleTable(keranjangTable);
        keranjangTable.getColumnModel().getColumn(0).setPreferredWidth(200);
        keranjangTable.getColumnModel().getColumn(1).setPreferredWidth(50);
        keranjangTable.getColumnModel().getColumn(2).setPreferredWidth(120);

        panel.add(AppTheme.makeScrollPane(keranjangTable), BorderLayout.CENTER);

        innerCard      = new CardLayout();
        innerContainer = new JPanel(innerCard);
        innerContainer.setBackground(AppTheme.BG_DARK);

        panelPilih = buildPanelPilih();
        panelBayar = buildPanelBayar();

        innerContainer.add(panelPilih, "PILIH");
        innerContainer.add(panelBayar, "BAYAR");
        innerCard.show(innerContainer, "PILIH");

        panel.add(innerContainer, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildPanelPilih() {
        JPanel p = AppTheme.makeCardPanel();
        p.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.gridx = 0; gbc.weightx = 1;

        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 8, 0);
        lblStatus = AppTheme.makeLabel("Belum ada item dalam keranjang", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        p.add(lblStatus, gbc);

        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 0, 0);
        btnSelesaiPilih = AppTheme.makePrimaryButton("Selesai Pilih  →  Lanjut Bayar");
        btnSelesaiPilih.setIcon(FontIcon.of(FontAwesomeSolid.CHECK_CIRCLE, 13, AppTheme.TEXT_PRIMARY));
        btnSelesaiPilih.setEnabled(false);
        btnSelesaiPilih.setPreferredSize(new Dimension(0, 46));
        btnSelesaiPilih.addActionListener(e -> {
            transaksi.hitungTotal();
            updateRingkasan();
            innerCard.show(innerContainer, "BAYAR");
        });
        p.add(btnSelesaiPilih, gbc);

        return p;
    }

    private JPanel buildPanelBayar() {
        JPanel p = AppTheme.makeCardPanel();
        p.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.gridx = 0; gbc.weightx = 1;
        gbc.insets = new Insets(0, 0, 8, 0);

        gbc.gridy = 0;
        p.add(AppTheme.makeLabel("RINGKASAN TRANSAKSI", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);

        gbc.gridy = 1;
        lblSubtotal = AppTheme.makeLabel("Subtotal   : -", AppTheme.FONT_BODY, AppTheme.TEXT_PRIMARY);
        p.add(lblSubtotal, gbc);

        gbc.gridy = 2;
        lblDiskon = AppTheme.makeLabel("Diskon     : -", AppTheme.FONT_BODY, AppTheme.SUCCESS);
        p.add(lblDiskon, gbc);

        gbc.gridy = 3;
        lblPajak = AppTheme.makeLabel("PPN 11%    : -", AppTheme.FONT_BODY, AppTheme.WARNING);
        p.add(lblPajak, gbc);

        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 12, 0);
        lblGrandTotal = AppTheme.makeLabel("GRAND TOTAL: -", new Font("SansSerif", Font.BOLD, 15), AppTheme.ACCENT);
        p.add(lblGrandTotal, gbc);

        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 6, 0);
        p.add(AppTheme.makeLabel("Uang Bayar (Rp):", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);

        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 4, 0);
        tfBayar = AppTheme.makeTextField(15);
        tfBayar.setPreferredSize(new Dimension(0, 40));
        p.add(tfBayar, gbc);

        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 10, 0);
        lblBayarError = AppTheme.makeLabel(" ", AppTheme.FONT_SMALL, AppTheme.DANGER);
        p.add(lblBayarError, gbc);

        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 6, 0);
        btnBayar = AppTheme.makePrimaryButton("Proses Pembayaran");
        btnBayar.setIcon(FontIcon.of(FontAwesomeSolid.CREDIT_CARD, 13, AppTheme.TEXT_PRIMARY));
        btnBayar.setPreferredSize(new Dimension(0, 46));
        btnBayar.addActionListener(e -> prosesBayar());
        p.add(btnBayar, gbc);

        gbc.gridy = 9; gbc.insets = new Insets(0, 0, 0, 0);
        JButton btnBatal = AppTheme.makeSecondaryButton("Ubah Item");
        btnBatal.setIcon(FontIcon.of(FontAwesomeSolid.ARROW_LEFT, 11, AppTheme.TEXT_MUTED));
        btnBatal.addActionListener(e -> innerCard.show(innerContainer, "PILIH"));
        p.add(btnBatal, gbc);

        return p;
    }

    private void tambahItemKeKeranjang() {
        int row = barangTable.getSelectedRow();
        if (row < 0) {
            lblQtyError.setText("Pilih barang dari tabel terlebih dahulu.");
            return;
        }

        String kode = (String) barangModel.getValueAt(row, 0);
        Barang barang = kasir.cariBarangByKode(kode);
        if (barang == null || !barang.tersedia()) {
            lblQtyError.setText("Barang tidak tersedia / stok habis.");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(tfQty.getText().trim());
        } catch (NumberFormatException ex) {
            lblQtyError.setText("Jumlah harus angka bulat.");
            return;
        }
        if (qty <= 0) {
            lblQtyError.setText("Jumlah harus lebih dari 0.");
            return;
        }
        if (qty > barang.getStok()) {
            lblQtyError.setText("Stok tidak cukup! Tersedia: " + barang.getStok());
            return;
        }

        barang.kurangiStok(qty);
        ItemTransaksi item = new ItemTransaksi(barang, qty);
        transaksi.tambahItem(item);

        keranjangModel.addRow(new Object[]{
                barang.getNama(),
                qty,
                Util.formatRupiah(item.getSubtotal())
        });

        lblQtyError.setText(" ");
        tfQty.setText("");
        lblStatus.setText(transaksi.getJumlahItem() + " item dalam keranjang");
        btnSelesaiPilih.setEnabled(transaksi.getJumlahItem() > 0);

        refreshBarangTable();
    }

    private void prosesBayar() {
        double bayar;
        try {
            bayar = Double.parseDouble(tfBayar.getText().trim());
        } catch (NumberFormatException ex) {
            lblBayarError.setText("Nominal tidak valid. Masukkan angka.");
            return;
        }
        if (!transaksi.bayar(bayar)) {
            lblBayarError.setText("Uang kurang! Grand Total: " + Util.formatRupiah(transaksi.getGrandTotal()));
            return;
        }

        kasir.simpanTransaksi(transaksi);
        mainFrame.onTransaksiSelesai(transaksi);
    }

    private void updateRingkasan() {
        lblSubtotal.setText(String.format("Subtotal   : %s", Util.formatRupiah(transaksi.getTotalSebelumDiskon())));
        if (transaksi.getDiskon() > 0) {
            lblDiskon.setText(String.format("Diskon 10%% : - %s", Util.formatRupiah(transaksi.getDiskon())));
        } else {
            lblDiskon.setText("Diskon     : Tidak ada");
        }
        lblPajak.setText(String.format("PPN 11%%    : + %s", Util.formatRupiah(transaksi.getPajakNominal())));
        lblGrandTotal.setText(String.format("GRAND TOTAL: %s", Util.formatRupiah(transaksi.getGrandTotal())));
    }

    private void refreshBarangTable() {
        barangModel.setRowCount(0);
        if (kasir == null) return;
        for (int i = 0; i < kasir.getJumlahBarang(); i++) {
            Barang b = kasir.getDaftarBarang()[i];
            barangModel.addRow(new Object[]{
                    b.getKode(), b.getNama(), Util.formatRupiah(b.getHarga()), b.getStok()
            });
        }
    }

    public void mulaiTransaksiBaru(Kasir kasir) {
        this.kasir     = kasir;
        this.transaksi = kasir.buatTransaksiBaru();

        lblIdTrx.setText("ID: " + transaksi.getIdTransaksi());
        keranjangModel.setRowCount(0);
        tfQty.setText("");
        tfBayar.setText("");
        lblQtyError.setText(" ");
        lblBayarError.setText(" ");
        lblStatus.setText("Belum ada item dalam keranjang");
        btnSelesaiPilih.setEnabled(false);

        innerCard.show(innerContainer, "PILIH");
        refreshBarangTable();
    }
}
