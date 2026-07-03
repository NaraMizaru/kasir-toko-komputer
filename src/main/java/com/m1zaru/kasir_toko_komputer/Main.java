package com.m1zaru.kasir_toko_komputer;

import java.util.Scanner;

public class Main {

    private static final String USERNAME_VALID = "admin";
    private static final String PASSWORD_VALID = "kasir123";

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        tampilkanSplash();

        boolean programBerjalan = true;
        do {
            String namaKasir = prosesLogin();

            if (namaKasir != null) {
                Kasir   kasir   = new Kasir(namaKasir, scanner);
                Laporan laporan = new Laporan();

                boolean keluar = tampilkanMenuUtama(kasir, laporan);

                if (keluar) {
                    programBerjalan = false;
                }
            }

        } while (programBerjalan);

        System.out.println();
        Util.cetakGaris();
        Util.cetakTengah("Terima kasih telah menggunakan");
        Util.cetakTengah(Util.NAMA_TOKO);
        Util.cetakGaris();
        scanner.close();
    }

    private static void tampilkanSplash() {
        System.out.println();
        Util.cetakGaris();
        Util.cetakTengah("====================================");
        Util.cetakTengah(Util.NAMA_TOKO);
        Util.cetakTengah("====================================");
        Util.cetakTengah("Sistem Kasir v1.0");
        Util.cetakTengah(Util.ALAMAT_TOKO);
        Util.cetakTengah("Telp: " + Util.TELEPON_TOKO);
        Util.cetakGaris();
        System.out.println("  Aplikasi Kasir - Project UAS PBO");
        Util.cetakGaris();
        System.out.println();
    }

    private static String prosesLogin() {
        System.out.println("  ========== LOGIN KASIR ==========");
        System.out.println("  (Ketik 'exit' untuk keluar program)");
        System.out.println();

        int percobaan    = 0;
        int maxPercobaan = 3;

        while (percobaan < maxPercobaan) {
            System.out.print("  Username : ");
            String username = scanner.nextLine().trim();

            if (username.equalsIgnoreCase("exit")) {
                System.exit(0);
            }

            System.out.print("  Password : ");
            String password = scanner.nextLine().trim();

            if (username.equals(USERNAME_VALID) && password.equals(PASSWORD_VALID)) {
                System.out.println();
                System.out.println("  [OK] Login berhasil! Selamat datang, " + username.toUpperCase() + "!");
                System.out.println("  Waktu login: " + Util.getWaktuSekarang());
                System.out.println();
                return username;

            } else if (username.isEmpty() || password.isEmpty()) {
                System.out.println("  [!] Username dan password tidak boleh kosong!");

            } else {
                percobaan++;
                int sisaPercobaan = maxPercobaan - percobaan;
                System.out.println("  [X] Username atau password salah!");

                if (sisaPercobaan > 0) {
                    System.out.println("  Sisa percobaan: " + sisaPercobaan);
                } else {
                    System.out.println("  [!] Percobaan habis. Program dihentikan.");
                    System.exit(0);
                }
            }
            System.out.println();
        }

        return null;
    }

    private static boolean tampilkanMenuUtama(Kasir kasir, Laporan laporan) {
        boolean logout = false;
        boolean keluar = false;

        do {
            tampilkanMenu(kasir.getNamaKasirAktif());

            System.out.print("  Pilih menu (1-7) : ");
            String inputPilihan = scanner.nextLine().trim();

            int pilihan = 0;
            try {
                pilihan = Integer.parseInt(inputPilihan);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Input tidak valid. Masukkan angka 1-7.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    kasir.tambahBarang();
                    tungguEnter();
                    break;

                case 2:
                    kasir.tampilkanBarang();
                    tungguEnter();
                    break;

                case 3:
                    kasir.cariBarang();
                    tungguEnter();
                    break;

                case 4:
                    kasir.prosesTransaksi();
                    tungguEnter();
                    break;

                case 5:
                    laporan.cetakLaporan(kasir.getDaftarTransaksi(), kasir.getJumlahTransaksi());
                    tungguEnter();
                    break;

                case 6:
                    System.out.println();
                    System.out.println("  [OK] Logout berhasil. Sampai jumpa, "
                            + kasir.getNamaKasirAktif().toUpperCase() + "!");
                    logout = true;
                    break;

                case 7:
                    System.out.println();
                    System.out.println("  [OK] Terima kasih. Program ditutup.");
                    keluar = true;
                    logout = true;
                    break;

                default:
                    System.out.println("  [!] Pilihan tidak valid! Masukkan angka 1-7.");
                    break;
            }

        } while (!logout);

        return keluar;
    }

    private static void tampilkanMenu(String namaKasir) {
        System.out.println();
        Util.cetakGaris();
        Util.cetakTengah("MENU UTAMA");
        Util.cetakTengah("Kasir: " + namaKasir.toUpperCase() + "  |  " + Util.getWaktuSekarang());
        Util.cetakGaris();
        System.out.println("  1. Tambah Barang");
        System.out.println("  2. Lihat Barang");
        System.out.println("  3. Cari Barang");
        System.out.println("  4. Transaksi");
        System.out.println("  5. Cetak Laporan");
        System.out.println("  6. Logout");
        System.out.println("  7. Keluar");
        Util.cetakGaris();
    }

    private static void tungguEnter() {
        System.out.println();
        System.out.print("  Tekan [Enter] untuk kembali ke menu...");
        scanner.nextLine();
    }
}
