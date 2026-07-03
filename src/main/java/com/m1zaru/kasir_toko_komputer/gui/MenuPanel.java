package com.m1zaru.kasir_toko_komputer.gui;

import com.m1zaru.kasir_toko_komputer.Util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.Ikon;

public class MenuPanel extends JPanel {

    private final MainFrame mainFrame;

    private JLabel lblKasir;
    private JLabel lblWaktu;
    private Timer  clockTimer;

    public MenuPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(AppTheme.BG_DARK);
        setLayout(new BorderLayout());
        buildUI();
    }

    private void buildUI() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BG_CARD);
        header.setBorder(new EmptyBorder(20, 32, 20, 32));

        JPanel headerLeft = AppTheme.transparentPanel(new GridLayout(2, 1, 0, 2));
        JPanel tokoRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        tokoRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.DESKTOP, 18, AppTheme.ACCENT)));
        tokoRow.add(AppTheme.makeLabel(Util.NAMA_TOKO, AppTheme.FONT_HEADING, AppTheme.ACCENT));
        JLabel lblAlamat = AppTheme.makeLabel(
                Util.ALAMAT_TOKO + "  |  " + Util.TELEPON_TOKO, AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        headerLeft.add(tokoRow);
        headerLeft.add(lblAlamat);

        JPanel headerRight = AppTheme.transparentPanel(new GridLayout(2, 1, 0, 4));
        lblKasir = AppTheme.makeLabel("", AppTheme.FONT_LABEL, AppTheme.TEXT_PRIMARY);
        lblKasir.setHorizontalAlignment(SwingConstants.RIGHT);
        lblWaktu = AppTheme.makeLabel(Util.getWaktuSekarang(), AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblWaktu.setHorizontalAlignment(SwingConstants.RIGHT);
        headerRight.add(lblKasir);
        headerRight.add(lblWaktu);

        header.add(headerLeft, BorderLayout.WEST);
        header.add(headerRight, BorderLayout.EAST);
        header.add(AppTheme.makeSeparator(), BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(AppTheme.BG_DARK);
        center.setBorder(new EmptyBorder(32, 48, 16, 48));

        JPanel grid = new JPanel(new GridLayout(2, 3, 20, 20));
        grid.setOpaque(false);

        grid.add(makeMenuCard(FontAwesomeSolid.BOX, "Data Barang",
                "Lihat & tambah barang", AppTheme.ACCENT,
                () -> mainFrame.bukaBarang()));

        grid.add(makeMenuCard(FontAwesomeSolid.SHOPPING_CART, "Transaksi",
                "Proses penjualan baru", AppTheme.ACCENT2,
                () -> mainFrame.bukaTransaksi()));

        grid.add(makeMenuCard(FontAwesomeSolid.CHART_BAR, "Laporan",
                "Riwayat semua transaksi", AppTheme.WARNING,
                () -> mainFrame.bukaLaporan()));

        JPanel empty1 = new JPanel(); empty1.setOpaque(false);
        JPanel empty2 = new JPanel(); empty2.setOpaque(false);
        grid.add(empty1);
        grid.add(empty2);

        grid.add(makeMenuCard(FontAwesomeSolid.SIGN_OUT_ALT, "Logout",
                "Ganti akun kasir", AppTheme.DANGER,
                () -> {
                    int ok = JOptionPane.showConfirmDialog(mainFrame,
                            "Yakin mau logout?", "Konfirmasi Logout",
                            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                    if (ok == JOptionPane.YES_OPTION) mainFrame.onLogout();
                }));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1; gbc.weighty = 1;
        center.add(grid, gbc);

        add(center, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setBackground(AppTheme.BG_CARD);
        footer.setBorder(new EmptyBorder(8, 0, 8, 0));
        footer.add(AppTheme.makeLabel(
                "Sistem Kasir v1.0  |  Tugas UAS PBO", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED));
        add(footer, BorderLayout.SOUTH);

        clockTimer = new Timer(1000, e -> lblWaktu.setText(Util.getWaktuSekarang()));
        clockTimer.start();
    }

    private JPanel makeMenuCard(Ikon ikon, String title, String desc, Color accent, Runnable onClick) {
        JPanel card = new JPanel() {
            boolean hover = false;
            {
                addMouseListener(new MouseAdapter() {
                    @Override public void mouseEntered(MouseEvent e) {
                        hover = true; repaint();
                        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                    }
                    @Override public void mouseExited(MouseEvent e) {
                        hover = false; repaint();
                        setCursor(Cursor.getDefaultCursor());
                    }
                    @Override public void mouseClicked(MouseEvent e) { onClick.run(); }
                });
            }
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hover ? AppTheme.BG_CARD2 : AppTheme.BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(accent);
                g2.fillRoundRect(0, 0, 5, getHeight(), 4, 4);
                g2.setColor(hover ? accent : AppTheme.BORDER_COLOR);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(24, 20, 24, 20));

        JPanel inner = AppTheme.transparentPanel(new GridLayout(3, 1, 0, 8));

        JLabel lblIcon = new JLabel(FontIcon.of(ikon, 36, accent));
        lblIcon.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblTitle = AppTheme.makeLabel(title, AppTheme.FONT_HEADING, accent);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblDesc = AppTheme.makeLabel(desc, AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblDesc.setHorizontalAlignment(SwingConstants.CENTER);

        inner.add(lblIcon);
        inner.add(lblTitle);
        inner.add(lblDesc);

        GridBagConstraints gbc = new GridBagConstraints();
        card.add(inner, gbc);
        return card;
    }

    public void refresh(String namaKasir) {
        JPanel kasirRow = AppTheme.transparentPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        kasirRow.add(new JLabel(FontIcon.of(FontAwesomeSolid.USER, 12, AppTheme.TEXT_MUTED)));
        lblKasir.setText(namaKasir.toUpperCase());
    }
}
