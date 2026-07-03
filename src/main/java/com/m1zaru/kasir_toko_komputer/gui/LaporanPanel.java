package com.m1zaru.kasir_toko_komputer.gui;

import com.m1zaru.kasir_toko_komputer.ItemTransaksi;
import com.m1zaru.kasir_toko_komputer.Kasir;
import com.m1zaru.kasir_toko_komputer.Transaksi;
import com.m1zaru.kasir_toko_komputer.Util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

public class LaporanPanel extends JPanel {

    private final MainFrame mainFrame;

    private DefaultTableModel trxModel;
    private JTable            trxTable;
    private DefaultTableModel itemModel;
    private JTable            itemTable;

    private JLabel lblTotalTrx, lblTotalItem, lblTotalDiskon, lblTotalPendapatan;
    private JLabel lblWaktuCetak;

    public LaporanPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(AppTheme.BG_DARK);
        setLayout(new BorderLayout(0, 0));
        buildUI();
    }

    private void buildUI() {
        add(makeHeader(), BorderLayout.NORTH);
        add(makeCenter(), BorderLayout.CENTER);
        add(makeSummaryPanel(), BorderLayout.SOUTH);
    }

    private JPanel makeHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BG_CARD);
        header.setBorder(new EmptyBorder(16, 28, 16, 28));

        JPanel left = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JButton btnBack = AppTheme.makeSecondaryButton("Kembali");
        btnBack.setIcon(FontIcon.of(FontAwesomeSolid.ARROW_LEFT, 12, AppTheme.TEXT_MUTED));
        btnBack.addActionListener(e -> mainFrame.navigateTo(MainFrame.CARD_MENU));

        JPanel titleRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        titleRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.CHART_BAR, 16, AppTheme.WARNING)));
        titleRow.add(AppTheme.makeLabel("Laporan Transaksi", AppTheme.FONT_HEADING, AppTheme.WARNING));

        left.add(btnBack);
        left.add(Box.createHorizontalStrut(16));
        left.add(titleRow);

        lblWaktuCetak = AppTheme.makeLabel("", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblWaktuCetak.setHorizontalAlignment(SwingConstants.RIGHT);

        header.add(left, BorderLayout.WEST);
        header.add(lblWaktuCetak, BorderLayout.EAST);
        return header;
    }

    private JSplitPane makeCenter() {
        JPanel leftPanel = new JPanel(new BorderLayout(0, 10));
        leftPanel.setBackground(AppTheme.BG_DARK);
        leftPanel.setBorder(new EmptyBorder(20, 24, 20, 12));

        leftPanel.add(AppTheme.makeLabel("Daftar Transaksi", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), BorderLayout.NORTH);

        String[] cols1 = {"No", "ID Transaksi", "Kasir", "Item", "Grand Total"};
        trxModel = new DefaultTableModel(cols1, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        trxTable = new JTable(trxModel);
        AppTheme.styleTable(trxTable);
        trxTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        trxTable.getColumnModel().getColumn(1).setPreferredWidth(180);
        trxTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        trxTable.getColumnModel().getColumn(3).setPreferredWidth(50);
        trxTable.getColumnModel().getColumn(4).setPreferredWidth(120);
        trxTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        leftPanel.add(AppTheme.makeScrollPane(trxTable), BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(0, 10));
        rightPanel.setBackground(AppTheme.BG_DARK);
        rightPanel.setBorder(new EmptyBorder(20, 12, 20, 24));

        rightPanel.add(AppTheme.makeLabel("Detail Item Transaksi", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), BorderLayout.NORTH);

        String[] cols2 = {"Nama Barang", "Qty", "Harga Satuan", "Subtotal"};
        itemModel = new DefaultTableModel(cols2, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        itemTable = new JTable(itemModel);
        AppTheme.styleTable(itemTable);
        itemTable.getColumnModel().getColumn(0).setPreferredWidth(200);
        itemTable.getColumnModel().getColumn(1).setPreferredWidth(50);
        itemTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        itemTable.getColumnModel().getColumn(3).setPreferredWidth(120);

        rightPanel.add(AppTheme.makeScrollPane(itemTable), BorderLayout.CENTER);

        trxTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = trxTable.getSelectedRow();
                if (row >= 0) tampilkanDetailItem(row);
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        split.setDividerLocation(520);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setContinuousLayout(true);
        return split;
    }

    private JPanel makeSummaryPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 16, 0));
        panel.setBackground(AppTheme.BG_CARD);
        panel.setBorder(new EmptyBorder(16, 28, 16, 28));

        lblTotalTrx        = AppTheme.makeLabel("-", AppTheme.FONT_HEADING, AppTheme.ACCENT);
        lblTotalItem       = AppTheme.makeLabel("-", AppTheme.FONT_HEADING, AppTheme.TEXT_PRIMARY);
        lblTotalDiskon     = AppTheme.makeLabel("-", AppTheme.FONT_HEADING, AppTheme.SUCCESS);
        lblTotalPendapatan = AppTheme.makeLabel("-", AppTheme.FONT_HEADING, AppTheme.WARNING);

        panel.add(makeSummaryCard(FontAwesomeSolid.RECEIPT, "Total Transaksi", lblTotalTrx, AppTheme.ACCENT));
        panel.add(makeSummaryCard(FontAwesomeSolid.BOXES, "Total Item Terjual", lblTotalItem, AppTheme.TEXT_PRIMARY));
        panel.add(makeSummaryCard(FontAwesomeSolid.TAG, "Total Diskon Diberikan", lblTotalDiskon, AppTheme.SUCCESS));
        panel.add(makeSummaryCard(FontAwesomeSolid.COINS, "Total Pendapatan", lblTotalPendapatan, AppTheme.WARNING));

        return panel;
    }

    private JPanel makeSummaryCard(org.kordamp.ikonli.Ikon ikon, String label, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel(new GridLayout(3, 1, 0, 4)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(AppTheme.BG_CARD2);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(accent);
                g2.fillRoundRect(0, 0, 4, getHeight(), 4, 4);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(12, 20, 12, 12));

        JLabel lblIcon = new JLabel(FontIcon.of(ikon, 14, accent));
        JLabel lblL = AppTheme.makeLabel(label, AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        card.add(lblIcon);
        card.add(lblL);
        card.add(valueLabel);
        return card;
    }

    private Kasir currentKasir;

    private void tampilkanDetailItem(int trxRow) {
        if (currentKasir == null || trxRow >= currentKasir.getJumlahTransaksi()) return;
        Transaksi trx = currentKasir.getDaftarTransaksi()[trxRow];
        if (trx == null) return;

        itemModel.setRowCount(0);
        for (int i = 0; i < trx.getJumlahItem(); i++) {
            ItemTransaksi item = trx.getItems()[i];
            itemModel.addRow(new Object[]{
                    item.getBarang().getNama(),
                    item.getJumlahBeli(),
                    Util.formatRupiah(item.getBarang().getHarga()),
                    Util.formatRupiah(item.getSubtotal())
            });
        }
    }

    public void refresh(Kasir kasir) {
        this.currentKasir = kasir;
        lblWaktuCetak.setText("Dicetak: " + Util.getWaktuSekarang());

        trxModel.setRowCount(0);
        itemModel.setRowCount(0);

        double totalPendapatan  = 0;
        double totalDiskon      = 0;
        int    totalItemTerjual = 0;

        for (int i = 0; i < kasir.getJumlahTransaksi(); i++) {
            Transaksi trx = kasir.getDaftarTransaksi()[i];
            if (trx == null) continue;
            trxModel.addRow(new Object[]{
                    i + 1,
                    trx.getIdTransaksi(),
                    trx.getNamaKasir(),
                    trx.getJumlahItem() + " item",
                    Util.formatRupiah(trx.getGrandTotal())
            });
            totalPendapatan  += trx.getGrandTotal();
            totalDiskon      += trx.getDiskon();
            totalItemTerjual += trx.getJumlahItem();
        }

        lblTotalTrx.setText(kasir.getJumlahTransaksi() + " transaksi");
        lblTotalItem.setText(totalItemTerjual + " item");
        lblTotalDiskon.setText(Util.formatRupiah(totalDiskon));
        lblTotalPendapatan.setText(Util.formatRupiah(totalPendapatan));

        if (kasir.getJumlahTransaksi() == 0) {
            lblTotalTrx.setText("Belum ada transaksi");
        }
    }
}
