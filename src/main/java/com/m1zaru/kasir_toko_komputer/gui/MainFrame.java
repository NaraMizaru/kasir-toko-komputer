package com.m1zaru.kasir_toko_komputer.gui;

import com.m1zaru.kasir_toko_komputer.Kasir;
import com.m1zaru.kasir_toko_komputer.Transaksi;
import com.m1zaru.kasir_toko_komputer.Util;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public static final String CARD_LOGIN     = "LOGIN";
    public static final String CARD_MENU      = "MENU";
    public static final String CARD_BARANG    = "BARANG";
    public static final String CARD_TRANSAKSI = "TRANSAKSI";
    public static final String CARD_STRUK     = "STRUK";
    public static final String CARD_LAPORAN   = "LAPORAN";

    private CardLayout  cardLayout;
    private JPanel      cardPanel;

    private LoginPanel     loginPanel;
    private MenuPanel      menuPanel;
    private BarangPanel    barangPanel;
    private TransaksiPanel transaksiPanel;
    private StrukPanel     strukPanel;
    private LaporanPanel   laporanPanel;

    private Kasir kasir;

    public MainFrame() {
        setTitle(Util.NAMA_TOKO + " - Sistem Kasir v1.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 680);
        setMinimumSize(new Dimension(900, 620));
        setLocationRelativeTo(null);
        setResizable(true);

        initComponents();
        navigateTo(CARD_LOGIN);
    }

    private void initComponents() {
        cardLayout = new CardLayout();
        cardPanel  = new JPanel(cardLayout);
        cardPanel.setBackground(AppTheme.BG_DARK);

        loginPanel     = new LoginPanel(this);
        menuPanel      = new MenuPanel(this);
        barangPanel    = new BarangPanel(this);
        transaksiPanel = new TransaksiPanel(this);
        strukPanel     = new StrukPanel(this);
        laporanPanel   = new LaporanPanel(this);

        cardPanel.add(loginPanel,     CARD_LOGIN);
        cardPanel.add(menuPanel,      CARD_MENU);
        cardPanel.add(barangPanel,    CARD_BARANG);
        cardPanel.add(transaksiPanel, CARD_TRANSAKSI);
        cardPanel.add(strukPanel,     CARD_STRUK);
        cardPanel.add(laporanPanel,   CARD_LAPORAN);

        add(cardPanel);
    }

    public void navigateTo(String cardName) {
        cardLayout.show(cardPanel, cardName);
    }

    public void onLoginBerhasil(String namaKasir) {
        this.kasir = new Kasir(namaKasir);
        menuPanel.refresh(namaKasir);
        navigateTo(CARD_MENU);
    }

    public void onLogout() {
        this.kasir = null;
        loginPanel.reset();
        navigateTo(CARD_LOGIN);
    }

    public void bukaBarang() {
        barangPanel.refresh(kasir);
        navigateTo(CARD_BARANG);
    }

    public void bukaTransaksi() {
        transaksiPanel.mulaiTransaksiBaru(kasir);
        navigateTo(CARD_TRANSAKSI);
    }

    public void onTransaksiSelesai(Transaksi transaksi) {
        strukPanel.tampilkanStruk(transaksi);
        navigateTo(CARD_STRUK);
    }

    public void bukaLaporan() {
        laporanPanel.refresh(kasir);
        navigateTo(CARD_LAPORAN);
    }

    public Kasir getKasir() { return kasir; }
}
