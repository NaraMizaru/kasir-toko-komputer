package com.m1zaru.kasir_toko_komputer;

import java.util.Scanner;

public class Kasir {

    private static final int MAX_BARANG    = 50;
    private static final int MAX_TRANSAKSI = 100;
    private static final int MAX_ITEM      = 20;

    private Barang[]    daftarBarang;
    private int         jumlahBarang;
    private Transaksi[] daftarTransaksi;
    private int         jumlahTransaksi;
    private String      namaKasirAktif;
    private Scanner     scanner;

    public Kasir(String namaKasir, Scanner scanner) {
        this.namaKasirAktif  = namaKasir;
        this.scanner         = scanner;
        this.daftarBarang    = new Barang[MAX_BARANG];
        this.daftarTransaksi = new Transaksi[MAX_TRANSAKSI];
        this.jumlahBarang    = 0;
        this.jumlahTransaksi = 0;
        muatDataAwal();
    }

    private void muatDataAwal() {
        tambahBarangLangsung("KB001", "Keyboard Logitech K120",    150_000, 20);
        tambahBarangLangsung("MS001", "Mouse Logitech M100",        85_000, 25);
        tambahBarangLangsung("MN001", "Monitor LG 24 inch",      2_500_000,  8);
        tambahBarangLangsung("CPU01", "Processor Intel i5-12400", 3_200_000,  5);
        tambahBarangLangsung("RAM01", "RAM DDR4 8GB Kingston",      450_000, 15);
        tambahBarangLangsung("SSD01", "SSD 256GB Samsung 870",      700_000, 10);
        tambahBarangLangsung("HDD01", "HDD 1TB Seagate Barracuda",  650_000, 12);
        tambahBarangLangsung("PSU01", "PSU 450W Corsair VS450",     800_000,  7);
        tambahBarangLangsung("CAB01", "Casing PC ATX Mid Tower",    550_000,  6);
        tambahBarangLangsung("FAN01", "CPU Cooler DeepCool",        250_000, 18);
    }

    private void tambahBarangLangsung(String kode, String nama, double harga, int stok) {
        if (jumlahBarang < MAX_BARANG) {
            daftarBarang[jumlahBarang] = new Barang(kode, nama, harga, stok);
            jumlahBarang++;
        }
    }

    public void tambahBarang() {
        Util.bersihkanLayar();
        Util.cetakGaris();
        Util.cetakTengah("TAMBAH BARANG BARU");
        Util.cetakGaris();

        if (jumlahBarang >= MAX_BARANG) {
            System.out.println("[!] Kapasitas barang sudah penuh! Maksimum " + MAX_BARANG + " barang.");
            return;
        }

        String kode = "";
        boolean kodeValid = false;
        while (!kodeValid) {
            System.out.print("  Kode Barang (contoh: KB002) : ");
            kode = scanner.nextLine().trim().toUpperCase();

            if (kode.isEmpty()) {
                System.out.println("  [!] Kode tidak boleh kosong.");
            } else if (cariBarangByKode(kode) != null) {
                System.out.println("  [!] Kode '" + kode + "' sudah digunakan. Coba kode lain.");
            } else {
                kodeValid = true;
            }
        }

        String nama = "";
        while (nama.isEmpty()) {
            System.out.print("  Nama Barang                 : ");
            nama = scanner.nextLine().trim();
            if (nama.isEmpty()) {
                System.out.println("  [!] Nama tidak boleh kosong.");
            }
        }

        double harga = 0;
        boolean hargaValid = false;
        while (!hargaValid) {
            System.out.print("  Harga Satuan (Rupiah)       : ");
            String inputHarga = scanner.nextLine().trim();
            try {
                harga = Double.parseDouble(inputHarga);
                if (harga > 0) {
                    hargaValid = true;
                } else {
                    System.out.println("  [!] Harga harus lebih dari 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input harga tidak valid. Masukkan angka.");
            }
        }

        int stok = 0;
        boolean stokValid = false;
        while (!stokValid) {
            System.out.print("  Jumlah Stok                 : ");
            String inputStok = scanner.nextLine().trim();
            try {
                stok = Integer.parseInt(inputStok);
                if (stok >= 0) {
                    stokValid = true;
                } else {
                    System.out.println("  [!] Stok tidak boleh negatif.");
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input stok tidak valid. Masukkan angka bulat.");
            }
        }

        daftarBarang[jumlahBarang] = new Barang(kode, nama, harga, stok);
        jumlahBarang++;

        System.out.println();
        Util.cetakGarisTipis();
        System.out.println("  [OK] Barang '" + nama + "' berhasil ditambahkan!");
        Util.cetakGarisTipis();
    }

    public void tampilkanBarang() {
        Util.bersihkanLayar();
        Util.cetakGaris();
        Util.cetakTengah("DAFTAR BARANG");
        Util.cetakGaris();

        if (jumlahBarang == 0) {
            System.out.println("  [!] Belum ada barang yang terdaftar.");
        } else {
            System.out.printf("| %-6s | %-20s | %13s | %-6s |\n",
                    "Kode", "Nama Barang", "Harga", "Stok");
            Util.cetakGarisTipis();

            for (int i = 0; i < jumlahBarang; i++) {
                daftarBarang[i].tampilkan();
            }

            Util.cetakGarisTipis();
            System.out.println("  Total barang terdaftar: " + jumlahBarang);
        }
        Util.cetakGaris();
    }

    public void cariBarang() {
        Util.bersihkanLayar();
        Util.cetakGaris();
        Util.cetakTengah("CARI BARANG");
        Util.cetakGaris();

        System.out.print("  Masukkan Kode Barang : ");
        String kode = scanner.nextLine().trim().toUpperCase();

        Barang ditemukan = cariBarangByKode(kode);

        if (ditemukan != null) {
            System.out.println();
            System.out.println("  [OK] Barang ditemukan:");
            Util.cetakGarisTipis();
            System.out.printf("  Kode    : %s\n", ditemukan.getKode());
            System.out.printf("  Nama    : %s\n", ditemukan.getNama());
            System.out.printf("  Harga   : %s\n", Util.formatRupiah(ditemukan.getHarga()));
            System.out.printf("  Stok    : %d unit\n", ditemukan.getStok());
            Util.cetakGarisTipis();
        } else {
            System.out.println();
            System.out.println("  [!] Barang dengan kode '" + kode + "' tidak ditemukan.");
        }

        Util.cetakGaris();
    }

    private Barang cariBarangByKode(String kode) {
        for (int i = 0; i < jumlahBarang; i++) {
            if (daftarBarang[i].getKode().equalsIgnoreCase(kode)) {
                return daftarBarang[i];
            }
        }
        return null;
    }

    public void prosesTransaksi() {
        Util.bersihkanLayar();

        if (jumlahBarang == 0) {
            System.out.println("[!] Belum ada barang. Silakan tambah barang terlebih dahulu.");
            return;
        }

        String idTrx = "TRX-" + Util.getTanggalId() + "-" + String.format("%03d", jumlahTransaksi + 1);
        Transaksi transaksi = new Transaksi(idTrx, namaKasirAktif, MAX_ITEM);

        Util.cetakGaris();
        Util.cetakTengah("TRANSAKSI BARU");
        Util.cetakTengah("ID: " + idTrx);
        Util.cetakGaris();

        boolean lanjutTambahItem;
        do {
            tampilkanBarang();
            System.out.println();

            Barang barangDipilih = null;
            while (barangDipilih == null) {
                System.out.print("  Kode Barang (ketik 'SELESAI' untuk berhenti) : ");
                String kode = scanner.nextLine().trim().toUpperCase();

                if (kode.equals("SELESAI")) {
                    if (transaksi.getJumlahItem() == 0) {
                        System.out.println("  [!] Harus ada minimal 1 item dalam transaksi.");
                    } else {
                        lanjutTambahItem = false;
                        barangDipilih = new Barang("EXIT", "EXIT", 0, 0);
                        break;
                    }
                } else {
                    barangDipilih = cariBarangByKode(kode);

                    if (barangDipilih == null) {
                        System.out.println("  [!] Barang tidak ditemukan. Coba kode lain.");
                    } else if (!barangDipilih.tersedia()) {
                        System.out.println("  [!] Stok barang '" + barangDipilih.getNama() + "' habis!");
                        barangDipilih = null;
                    }
                }
            }

            if (barangDipilih != null && barangDipilih.getKode().equals("EXIT")) {
                lanjutTambahItem = false;
                break;
            }

            int jumlahBeli = 0;
            boolean jumlahValid = false;
            while (!jumlahValid) {
                System.out.printf("  Jumlah Beli (stok tersedia: %d) : ", barangDipilih.getStok());
                String inputJumlah = scanner.nextLine().trim();
                try {
                    jumlahBeli = Integer.parseInt(inputJumlah);
                    if (jumlahBeli > 0 && jumlahBeli <= barangDipilih.getStok()) {
                        jumlahValid = true;
                    } else if (jumlahBeli <= 0) {
                        System.out.println("  [!] Jumlah harus lebih dari 0.");
                    } else {
                        System.out.println("  [!] Stok tidak mencukupi! Tersedia: " + barangDipilih.getStok());
                    }
                } catch (NumberFormatException e) {
                    System.out.println("  [!] Input tidak valid. Masukkan angka.");
                }
            }

            barangDipilih.kurangiStok(jumlahBeli);
            ItemTransaksi item = new ItemTransaksi(barangDipilih, jumlahBeli);
            transaksi.tambahItem(item);

            System.out.println("  [OK] " + barangDipilih.getNama() + " x" + jumlahBeli
                    + " = " + Util.formatRupiah(item.getSubtotal()) + " ditambahkan.");

            System.out.print("  Tambah barang lagi? (y/n) : ");
            String lanjut = scanner.nextLine().trim().toLowerCase();
            lanjutTambahItem = lanjut.equals("y") || lanjut.equals("ya");

        } while (lanjutTambahItem);

        if (transaksi.getJumlahItem() == 0) {
            System.out.println("[!] Transaksi dibatalkan karena tidak ada item.");
            return;
        }

        transaksi.hitungTotal();

        System.out.println();
        Util.cetakGaris();
        System.out.println("  RINGKASAN TRANSAKSI:");
        Util.cetakGarisTipis();
        Util.cetakBaris("  Subtotal :", Util.formatRupiah(transaksi.getTotalSebelumDiskon()));
        Util.cetakBaris("  Diskon   :", "- " + Util.formatRupiah(transaksi.getDiskon()));
        Util.cetakBaris("  PPN 11%  :", "+ " + Util.formatRupiah(transaksi.getPajakNominal()));
        Util.cetakGarisTipis();
        Util.cetakBaris("  GRAND TOTAL :", Util.formatRupiah(transaksi.getGrandTotal()));
        Util.cetakGaris();

        boolean pembayaranBerhasil = false;
        while (!pembayaranBerhasil) {
            System.out.print("  Uang Bayar : Rp ");
            String inputBayar = scanner.nextLine().trim();
            try {
                double uangBayar = Double.parseDouble(inputBayar);
                if (transaksi.bayar(uangBayar)) {
                    pembayaranBerhasil = true;
                } else {
                    System.out.println("  [!] Uang kurang! Grand Total: "
                            + Util.formatRupiah(transaksi.getGrandTotal()));
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input tidak valid.");
            }
        }

        daftarTransaksi[jumlahTransaksi] = transaksi;
        jumlahTransaksi++;

        cetakStruk(transaksi);
    }

    public void cetakStruk(Transaksi transaksi) {
        System.out.println();
        Util.cetakGaris();
        Util.cetakTengah(Util.NAMA_TOKO);
        Util.cetakTengah(Util.ALAMAT_TOKO);
        Util.cetakTengah("Telp: " + Util.TELEPON_TOKO);
        Util.cetakGaris();

        Util.cetakBaris("  No. Transaksi :", transaksi.getIdTransaksi());
        Util.cetakBaris("  Tanggal       :", transaksi.getWaktu());
        Util.cetakBaris("  Kasir         :", transaksi.getNamaKasir());
        Util.cetakGarisTipis();

        System.out.println("  ITEM YANG DIBELI:");
        for (int i = 0; i < transaksi.getJumlahItem(); i++) {
            transaksi.getItems()[i].tampilkan();
        }

        Util.cetakGarisTipis();

        Util.cetakBaris("  Subtotal          :", Util.formatRupiah(transaksi.getTotalSebelumDiskon()));

        if (transaksi.getDiskon() > 0) {
            Util.cetakBaris("  Diskon (10%)      :", "- " + Util.formatRupiah(transaksi.getDiskon()));
        } else {
            Util.cetakBaris("  Diskon            :", "Tidak ada");
        }

        Util.cetakBaris("  PPN (11%)         :", "+ " + Util.formatRupiah(transaksi.getPajakNominal()));
        Util.cetakGarisTipis();
        Util.cetakBaris("  GRAND TOTAL       :", Util.formatRupiah(transaksi.getGrandTotal()));
        Util.cetakGaris();
        Util.cetakBaris("  Uang Bayar        :", Util.formatRupiah(transaksi.getUangBayar()));
        Util.cetakBaris("  Kembalian         :", Util.formatRupiah(transaksi.getKembalian()));
        Util.cetakGaris();

        Util.cetakTengah("*** Terima Kasih ***");
        Util.cetakTengah("Barang yang sudah dibeli tidak");
        Util.cetakTengah("dapat dikembalikan.");
        Util.cetakGaris();
    }

    public Transaksi[] getDaftarTransaksi() { return daftarTransaksi; }
    public int getJumlahTransaksi()         { return jumlahTransaksi; }
    public String getNamaKasirAktif()       { return namaKasirAktif; }
}
