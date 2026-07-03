package com.m1zaru.kasir_toko_komputer.gui;

import com.m1zaru.kasir_toko_komputer.Barang;
import com.m1zaru.kasir_toko_komputer.Kasir;
import com.m1zaru.kasir_toko_komputer.Util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

public class BarangPanel extends JPanel {

    private final MainFrame mainFrame;
    private Kasir kasir;

    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel lblTotal;

    private JTextField tfKode, tfNama, tfHarga, tfStok;
    private JLabel     lblFormError;

    private JTextField tfCari;

    public BarangPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(AppTheme.BG_DARK);
        setLayout(new BorderLayout(0, 0));
        buildUI();
    }

    private void buildUI() {
        add(makeHeader(), BorderLayout.NORTH);
        add(makeCenter(), BorderLayout.CENTER);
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
        titleRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.BOX, 16, AppTheme.ACCENT)));
        titleRow.add(AppTheme.makeLabel("Data Barang", AppTheme.FONT_HEADING, AppTheme.ACCENT));

        left.add(btnBack);
        left.add(Box.createHorizontalStrut(16));
        left.add(titleRow);

        header.add(left, BorderLayout.WEST);
        return header;
    }

    private JSplitPane makeCenter() {
        JPanel tablePanel = new JPanel(new BorderLayout(0, 12));
        tablePanel.setBackground(AppTheme.BG_DARK);
        tablePanel.setBorder(new EmptyBorder(20, 24, 20, 12));

        JPanel toolbar = AppTheme.transparentPanel(new BorderLayout(12, 0));
        tfCari = AppTheme.makeTextField(20);

        JButton btnCari = AppTheme.makePrimaryButton("Cari");
        btnCari.setIcon(FontIcon.of(FontAwesomeSolid.SEARCH, 12, AppTheme.TEXT_PRIMARY));
        JPanel cariPanel = AppTheme.transparentPanel(new BorderLayout(8, 0));
        cariPanel.add(tfCari, BorderLayout.CENTER);
        cariPanel.add(btnCari, BorderLayout.EAST);

        lblTotal = AppTheme.makeLabel("", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);

        toolbar.add(cariPanel, BorderLayout.WEST);
        toolbar.add(lblTotal, BorderLayout.EAST);
        tablePanel.add(toolbar, BorderLayout.NORTH);

        String[] cols = {"Kode", "Nama Barang", "Harga Satuan", "Stok", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        AppTheme.styleTable(table);
        table.getColumnModel().getColumn(0).setPreferredWidth(70);
        table.getColumnModel().getColumn(1).setPreferredWidth(230);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        table.getColumnModel().getColumn(3).setPreferredWidth(60);
        table.getColumnModel().getColumn(4).setPreferredWidth(90);

        JScrollPane scroll = AppTheme.makeScrollPane(table);
        tablePanel.add(scroll, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBackground(AppTheme.BG_DARK);
        formPanel.setBorder(new EmptyBorder(20, 12, 20, 24));

        JPanel formCard = AppTheme.makeCardPanel();
        formCard.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1;

        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 20, 0);
        JPanel formTitleRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        formTitleRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.PLUS_CIRCLE, 14, AppTheme.ACCENT)));
        formTitleRow.add(AppTheme.makeLabel("Tambah Barang Baru", AppTheme.FONT_HEADING, AppTheme.ACCENT));
        formCard.add(formTitleRow, gbc);

        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 6, 0);
        formCard.add(AppTheme.makeLabel("Kode Barang *", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 14, 0);
        tfKode = AppTheme.makeTextField(15);
        formCard.add(tfKode, gbc);

        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 6, 0);
        formCard.add(AppTheme.makeLabel("Nama Barang *", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 14, 0);
        tfNama = AppTheme.makeTextField(15);
        formCard.add(tfNama, gbc);

        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 6, 0);
        formCard.add(AppTheme.makeLabel("Harga Satuan (Rp) *", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 14, 0);
        tfHarga = AppTheme.makeTextField(15);
        formCard.add(tfHarga, gbc);

        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 6, 0);
        formCard.add(AppTheme.makeLabel("Jumlah Stok *", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);
        gbc.gridy = 8; gbc.insets = new Insets(0, 0, 14, 0);
        tfStok = AppTheme.makeTextField(15);
        formCard.add(tfStok, gbc);

        gbc.gridy = 9; gbc.insets = new Insets(0, 0, 12, 0);
        lblFormError = AppTheme.makeLabel(" ", AppTheme.FONT_SMALL, AppTheme.DANGER);
        formCard.add(lblFormError, gbc);

        gbc.gridy = 10; gbc.insets = new Insets(0, 0, 8, 0);
        JButton btnSimpan = AppTheme.makeSuccessButton("Simpan Barang");
        btnSimpan.setIcon(FontIcon.of(FontAwesomeSolid.SAVE, 13, AppTheme.TEXT_PRIMARY));
        btnSimpan.setPreferredSize(new Dimension(0, 44));
        formCard.add(btnSimpan, gbc);

        gbc.gridy = 11; gbc.insets = new Insets(0, 0, 0, 0);
        JButton btnReset = AppTheme.makeSecondaryButton("Reset Form");
        btnReset.setIcon(FontIcon.of(FontAwesomeSolid.UNDO, 12, AppTheme.TEXT_MUTED));
        btnReset.setPreferredSize(new Dimension(0, 38));
        formCard.add(btnReset, gbc);

        formPanel.add(formCard, BorderLayout.NORTH);

        btnSimpan.addActionListener(e -> simpanBarang());
        btnReset.addActionListener(e -> resetForm());
        btnCari.addActionListener(e -> cariBarang());
        tfCari.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) cariBarang();
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    tfCari.setText("");
                    refreshTabel();
                }
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tablePanel, formPanel);
        split.setDividerLocation(600);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setBackground(AppTheme.BG_DARK);
        split.setContinuousLayout(true);
        return split;
    }

    private void simpanBarang() {
        String kode     = tfKode.getText().trim().toUpperCase();
        String nama     = tfNama.getText().trim();
        String hargaStr = tfHarga.getText().trim();
        String stokStr  = tfStok.getText().trim();

        double harga;
        int    stok;
        try {
            harga = Double.parseDouble(hargaStr);
        } catch (NumberFormatException ex) {
            lblFormError.setText("Harga tidak valid. Masukkan angka.");
            return;
        }
        try {
            stok = Integer.parseInt(stokStr);
        } catch (NumberFormatException ex) {
            lblFormError.setText("Stok tidak valid. Masukkan angka bulat.");
            return;
        }

        String error = kasir.tambahBarangBaru(kode, nama, harga, stok);
        if (error != null) {
            lblFormError.setText(error);
            return;
        }

        lblFormError.setText(" ");
        resetForm();
        refreshTabel();
        JOptionPane.showMessageDialog(mainFrame,
                "Barang '" + nama + "' berhasil ditambahkan!",
                "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }

    private void resetForm() {
        tfKode.setText("");
        tfNama.setText("");
        tfHarga.setText("");
        tfStok.setText("");
        lblFormError.setText(" ");
        tfKode.requestFocus();
    }

    private void cariBarang() {
        String keyword = tfCari.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        if (kasir == null) return;
        int found = 0;
        for (int i = 0; i < kasir.getJumlahBarang(); i++) {
            Barang b = kasir.getDaftarBarang()[i];
            if (b.getNama().toLowerCase().contains(keyword) || b.getKode().toLowerCase().contains(keyword)) {
                addRow(b);
                found++;
            }
        }
        lblTotal.setText("Ditemukan: " + found + " barang");
    }

    private void refreshTabel() {
        tableModel.setRowCount(0);
        if (kasir == null) return;
        for (int i = 0; i < kasir.getJumlahBarang(); i++) {
            addRow(kasir.getDaftarBarang()[i]);
        }
        lblTotal.setText("Total: " + kasir.getJumlahBarang() + " barang");
    }

    private void addRow(Barang b) {
        String status = b.getStok() == 0 ? "Habis" : (b.getStok() <= 3 ? "Sedikit" : "Tersedia");
        tableModel.addRow(new Object[]{
                b.getKode(),
                b.getNama(),
                Util.formatRupiah(b.getHarga()),
                b.getStok(),
                status
        });
    }

    public void refresh(Kasir kasir) {
        this.kasir = kasir;
        tfCari.setText("");
        resetForm();
        refreshTabel();
    }
}
