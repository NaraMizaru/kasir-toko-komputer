package com.m1zaru.kasir_toko_komputer;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Util {

    public static final String NAMA_TOKO    = "TOKO KOMPUTER";
    public static final String ALAMAT_TOKO  = "Jl. Teknologi No. 42, Bandung";
    public static final String TELEPON_TOKO = "0812-3456-7890";

    private static final int LEBAR = 50;

    public static String formatRupiah(double nominal) {
        NumberFormat format = NumberFormat.getInstance(Locale.of("id", "ID"));
        return "Rp " + format.format((long) nominal);
    }

    public static String getWaktuSekarang() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        return sdf.format(new Date());
    }

    public static String getTanggalId() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        return sdf.format(new Date());
    }

    public static void cetakGaris() {
        for (int i = 0; i < LEBAR; i++) {
            System.out.print("=");
        }
        System.out.println();
    }

    public static void cetakGarisTipis() {
        for (int i = 0; i < LEBAR; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public static void cetakTengah(String teks) {
        int padding = (LEBAR - teks.length()) / 2;
        for (int i = 0; i < padding; i++) {
            System.out.print(" ");
        }
        System.out.println(teks);
    }

    public static void cetakBaris(String label, String nilai) {
        int sisaSpasi = LEBAR - label.length() - nilai.length();
        System.out.print(label);
        for (int i = 0; i < sisaSpasi; i++) {
            System.out.print(" ");
        }
        System.out.println(nilai);
    }

    public static void bersihkanLayar() {
        for (int i = 0; i < 3; i++) {
            System.out.println();
        }
    }
}
