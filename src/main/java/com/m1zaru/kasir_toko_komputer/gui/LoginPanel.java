package com.m1zaru.kasir_toko_komputer.gui;

import com.m1zaru.kasir_toko_komputer.Util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

public class LoginPanel extends JPanel {

    private static final String USERNAME_VALID = "admin";
    private static final String PASSWORD_VALID = "kasir123";
    private static final int    MAX_PERCOBAAN  = 3;

    private final MainFrame mainFrame;

    private JTextField     tfUsername;
    private JPasswordField pfPassword;
    private JButton        btnLogin;
    private JLabel         lblError;
    private JLabel         lblPercobaan;
    private int            percobaan = 0;

    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(AppTheme.BG_DARK);
        setLayout(new GridBagLayout());
        buildUI();
    }

    private void buildUI() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(AppTheme.BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(AppTheme.BORDER_COLOR);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(420, 520));
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(40, 48, 40, 48));

        JPanel content = AppTheme.transparentPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 0, 0);
        gbc.gridx = 0;
        gbc.gridwidth = 1;

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 8, 0);
        JLabel lblIcon = new JLabel(FontIcon.of(FontAwesomeSolid.DESKTOP, 48, AppTheme.ACCENT));
        lblIcon.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(lblIcon, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 4, 0);
        JLabel lblNamaToko = AppTheme.makeLabel(Util.NAMA_TOKO, AppTheme.FONT_TITLE, AppTheme.ACCENT);
        lblNamaToko.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(lblNamaToko, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 32, 0);
        JLabel lblSub = AppTheme.makeLabel("Sistem Kasir v1.0", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblSub.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(lblSub, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 6, 0);
        content.add(AppTheme.makeLabel("Username", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 18, 0);
        tfUsername = AppTheme.makeTextField(20);
        tfUsername.setPreferredSize(new Dimension(0, 42));
        content.add(tfUsername, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 6, 0);
        content.add(AppTheme.makeLabel("Password", AppTheme.FONT_LABEL, AppTheme.TEXT_MUTED), gbc);

        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 10, 0);
        pfPassword = AppTheme.makePasswordField(20);
        pfPassword.setPreferredSize(new Dimension(0, 42));
        content.add(pfPassword, gbc);

        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 4, 0);
        lblError = AppTheme.makeLabel(" ", AppTheme.FONT_SMALL, AppTheme.DANGER);
        lblError.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(lblError, gbc);

        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 20, 0);
        lblPercobaan = AppTheme.makeLabel(" ", AppTheme.FONT_SMALL, AppTheme.TEXT_MUTED);
        lblPercobaan.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(lblPercobaan, gbc);

        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 16, 0);
        btnLogin = AppTheme.makePrimaryButton("MASUK");
        btnLogin.setIcon(FontIcon.of(FontAwesomeSolid.SIGN_IN_ALT, 14, AppTheme.TEXT_PRIMARY));
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnLogin.setPreferredSize(new Dimension(0, 46));
        content.add(btnLogin, gbc);

        gbc.gridy = 10;
        gbc.insets = new Insets(0, 0, 0, 0);
        JLabel lblHint = AppTheme.makeLabel("admin / kasir123", AppTheme.FONT_SMALL,
                new Color(0x3A, 0x4A, 0x6C));
        lblHint.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(lblHint, gbc);

        card.add(content, BorderLayout.CENTER);
        add(card);

        KeyAdapter enterKey = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) prosesLogin();
            }
        };
        tfUsername.addKeyListener(enterKey);
        pfPassword.addKeyListener(enterKey);
        btnLogin.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String username = tfUsername.getText().trim();
        String password = new String(pfPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            tampilkanError("Username dan password tidak boleh kosong!");
            return;
        }

        if (username.equals(USERNAME_VALID) && password.equals(PASSWORD_VALID)) {
            percobaan = 0;
            lblError.setText(" ");
            lblPercobaan.setText(" ");
            mainFrame.onLoginBerhasil(username);
        } else {
            percobaan++;
            int sisa = MAX_PERCOBAAN - percobaan;
            tampilkanError("Username atau password salah!");
            if (sisa > 0) {
                lblPercobaan.setText("Sisa percobaan: " + sisa);
            } else {
                lblError.setText("Percobaan habis. Aplikasi ditutup.");
                btnLogin.setEnabled(false);
                Timer t = new Timer(1500, e -> System.exit(0));
                t.setRepeats(false);
                t.start();
            }
        }
        pfPassword.setText("");
    }

    private void tampilkanError(String pesan) {
        lblError.setText(pesan);
        Point orig = mainFrame.getLocationOnScreen();
        Timer shake = new Timer(40, null);
        final int[] count = {0};
        final int[] dir   = {1};
        shake.addActionListener(e -> {
            mainFrame.setLocation(mainFrame.getX() + dir[0] * 6, mainFrame.getY());
            dir[0] = -dir[0];
            count[0]++;
            if (count[0] >= 6) { shake.stop(); mainFrame.setLocation(orig); }
        });
        shake.start();
    }

    public void reset() {
        tfUsername.setText("");
        pfPassword.setText("");
        lblError.setText(" ");
        lblPercobaan.setText(" ");
        percobaan = 0;
        btnLogin.setEnabled(true);
    }
}
