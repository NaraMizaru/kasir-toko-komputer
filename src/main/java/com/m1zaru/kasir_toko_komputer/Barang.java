package com.m1zaru.kasir_toko_komputer;

public class Barang {

    private String kode;
    private String nama;
    private double harga;
    private int stok;

    public Barang(String kode, String nama, double harga, int stok) {
        this.kode  = kode;
        this.nama  = nama;
        this.harga = harga;
        this.stok  = stok;
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    public void setKode(String kode) { this.kode = kode; }
    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(double harga) { this.harga = harga; }
    public void setStok(int stok) { this.stok = stok; }

    public boolean kurangiStok(int jumlah) {
        if (jumlah > 0 && jumlah <= this.stok) {
            this.stok -= jumlah;
            return true;
        }
        return false;
    }

    public boolean tersedia() {
        return this.stok > 0;
    }

    public void tampilkan() {
        System.out.printf("| %-6s | %-20s | %13s | %6d |\n",
                kode,
                nama,
                Util.formatRupiah(harga),
                stok);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (Stok: %d)",
                kode, nama, Util.formatRupiah(harga), stok);
    }
}
