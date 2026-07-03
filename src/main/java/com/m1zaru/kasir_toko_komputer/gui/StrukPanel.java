package com.m1zaru.kasir_toko_komputer.gui;

import com.m1zaru.kasir_toko_komputer.ItemTransaksi;
import com.m1zaru.kasir_toko_komputer.Transaksi;
import com.m1zaru.kasir_toko_komputer.Util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

public class StrukPanel extends JPanel {

    private final MainFrame mainFrame;
    private JPanel          strukturContent;

    public StrukPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(AppTheme.BG_DARK);
        setLayout(new BorderLayout(0, 0));
        buildUI();
    }

    private void buildUI() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BG_CARD);
        header.setBorder(new EmptyBorder(16, 28, 16, 28));

        JPanel titleRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        titleRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.RECEIPT, 16, AppTheme.SUCCESS)));
        titleRow.add(AppTheme.makeLabel("Struk Pembayaran", AppTheme.FONT_HEADING, AppTheme.SUCCESS));
        JPanel left = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        left.add(titleRow);
        header.add(left, BorderLayout.WEST);

        JPanel btnPanel = AppTheme.transparentPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        JButton btnTrxBaru = AppTheme.makeSuccessButton("Transaksi Baru");
        btnTrxBaru.setIcon(FontIcon.of(FontAwesomeSolid.PLUS, 12, AppTheme.TEXT_PRIMARY));
        JButton btnMenu = AppTheme.makeSecondaryButton("Menu Utama");
        btnMenu.setIcon(FontIcon.of(FontAwesomeSolid.HOME, 12, AppTheme.TEXT_MUTED));
        btnTrxBaru.addActionListener(e -> mainFrame.bukaTransaksi());
        btnMenu.addActionListener(e -> mainFrame.navigateTo(MainFrame.CARD_MENU));
        btnPanel.add(btnTrxBaru);
        btnPanel.add(btnMenu);
        header.add(btnPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        strukturContent = new JPanel();
        strukturContent.setBackground(AppTheme.BG_DARK);
        strukturContent.setLayout(new GridBagLayout());

        JScrollPane scroll = AppTheme.makeScrollPane(strukturContent);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    public void tampilkanStruk(Transaksi trx) {
        strukturContent.removeAll();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1;

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(AppTheme.BG_CARD);
        card.setBorder(new EmptyBorder(36, 48, 36, 48));

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0; c.weightx = 1;
        c.insets = new Insets(0, 0, 8, 0);

        int row = 0;

        c.gridy = row++; c.insets = new Insets(0, 0, 8, 0);
        JPanel logoRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        logoRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.DESKTOP, 22, AppTheme.ACCENT)));
        JLabel lblToko = AppTheme.makeLabel(Util.NAMA_TOKO, new Font("SansSerif", Font.BOLD, 20), AppTheme.ACCENT);
        logoRow.add(lblToko);
        card.add(logoRow, c);

        c.gridy = row++;
        JLabel lblAlamat = AppTheme.makeLabel(Util.ALAMAT_TOKO, AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblAlamat.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(lblAlamat, c);

        c.gridy = row++; c.insets = new Insets(0, 0, 20, 0);
        JLabel lblTelp = AppTheme.makeLabel("Telp: " + Util.TELEPON_TOKO, AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblTelp.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(lblTelp, c);

        c.gridy = row++; c.insets = new Insets(0, 0, 16, 0);
        card.add(AppTheme.makeSeparator(), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 6, 0);
        card.add(makeInfoRow("No. Transaksi", trx.getIdTransaksi()), c);
        c.gridy = row++;
        card.add(makeInfoRow("Tanggal", trx.getWaktu()), c);
        c.gridy = row++; c.insets = new Insets(0, 0, 16, 0);
        card.add(makeInfoRow("Kasir", trx.getNamaKasir().toUpperCase()), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 12, 0);
        card.add(AppTheme.makeSeparator(), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 10, 0);
        card.add(AppTheme.makeLabel("ITEM YANG DIBELI", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), c);

        for (int i = 0; i < trx.getJumlahItem(); i++) {
            ItemTransaksi item = trx.getItems()[i];
            c.gridy = row++; c.insets = new Insets(0, 0, 4, 0);
            card.add(makeItemRow(item), c);
        }

        c.gridy = row++; c.insets = new Insets(12, 0, 12, 0);
        card.add(AppTheme.makeSeparator(), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 4, 0);
        card.add(makeTotalRow("Subtotal", Util.formatRupiah(trx.getTotalSebelumDiskon()), AppTheme.TEXT_PRIMARY), c);

        c.gridy = row++;
        String diskonTeks = trx.getDiskon() > 0
                ? "- " + Util.formatRupiah(trx.getDiskon()) + " (10%)"
                : "Tidak ada";
        card.add(makeTotalRow("Diskon", diskonTeks, AppTheme.SUCCESS), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 8, 0);
        card.add(makeTotalRow("PPN 11%", "+ " + Util.formatRupiah(trx.getPajakNominal()), AppTheme.WARNING), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 16, 0);
        card.add(makeGrandTotalRow(Util.formatRupiah(trx.getGrandTotal())), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 4, 0);
        card.add(makeTotalRow("Uang Bayar", Util.formatRupiah(trx.getUangBayar()), AppTheme.TEXT_PRIMARY), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 20, 0);
        card.add(makeTotalRow("Kembalian", Util.formatRupiah(trx.getKembalian()), AppTheme.ACCENT), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 8, 0);
        card.add(AppTheme.makeSeparator(), c);

        c.gridy = row++; c.insets = new Insets(0, 0, 4, 0);
        JPanel terimaRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        terimaRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.STAR, 12, AppTheme.ACCENT)));
        terimaRow.add(AppTheme.makeLabel("Terima Kasih Atas Kunjungan Anda!", AppTheme.FONT_LABEL, AppTheme.ACCENT));
        terimaRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.STAR, 12, AppTheme.ACCENT)));
        card.add(terimaRow, c);

        c.gridy = row++;
        JLabel lblNote = AppTheme.makeLabel("Barang yang sudah dibeli tidak dapat dikembalikan.",
                AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblNote.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(lblNote, c);

        JPanel wrapper = AppTheme.transparentPanel(new GridBagLayout());
        GridBagConstraints wc = new GridBagConstraints();
        wc.gridx = 0; wc.gridy = 0;
        wc.fill = GridBagConstraints.NONE;
        wc.anchor = GridBagConstraints.CENTER;
        card.setPreferredSize(new Dimension(520, card.getPreferredSize().height));
        wrapper.add(card, wc);

        gbc.gridy = 0; gbc.anchor = GridBagConstraints.NORTH;
        strukturContent.add(wrapper, gbc);
        strukturContent.revalidate();
        strukturContent.repaint();
    }

    private JPanel makeInfoRow(String label, String value) {
        JPanel row = AppTheme.transparentPanel(new BorderLayout());
        row.add(AppTheme.makeLabel(label, AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED), BorderLayout.WEST);
        row.add(AppTheme.makeLabel(value, AppTheme.FONT_BODY, AppTheme.TEXT_PRIMARY), BorderLayout.EAST);
        return row;
    }

    private JPanel makeItemRow(ItemTransaksi item) {
        JPanel row = AppTheme.transparentPanel(new BorderLayout());
        JLabel lblNama = AppTheme.makeLabel(
                item.getBarang().getNama() + "  x" + item.getJumlahBeli(),
                AppTheme.FONT_BODY, AppTheme.TEXT_PRIMARY);
        JLabel lblSub = AppTheme.makeLabel(
                Util.formatRupiah(item.getSubtotal()), AppTheme.FONT_BODY, AppTheme.TEXT_PRIMARY);
        row.add(lblNama, BorderLayout.WEST);
        row.add(lblSub, BorderLayout.EAST);
        return row;
    }

    private JPanel makeTotalRow(String label, String value, Color valueColor) {
        JPanel row = AppTheme.transparentPanel(new BorderLayout());
        row.add(AppTheme.makeLabel(label, AppTheme.FONT_BODY, AppTheme.TEXT_MUTED), BorderLayout.WEST);
        row.add(AppTheme.makeLabel(value, AppTheme.FONT_BODY, valueColor), BorderLayout.EAST);
        return row;
    }

    private JPanel makeGrandTotalRow(String value) {
        JPanel row = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(AppTheme.ACCENT.getRed(), AppTheme.ACCENT.getGreen(),
                        AppTheme.ACCENT.getBlue(), 40));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
            }
        };
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(10, 14, 10, 14));
        row.add(AppTheme.makeLabel("GRAND TOTAL", new Font("SansSerif", Font.BOLD, 15), AppTheme.TEXT_PRIMARY), BorderLayout.WEST);
        row.add(AppTheme.makeLabel(value, new Font("SansSerif", Font.BOLD, 16), AppTheme.ACCENT), BorderLayout.EAST);
        return row;
    }
}
