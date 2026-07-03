package com.m1zaru.kasir_toko_komputer;

public class ItemTransaksi {

    private Barang barang;
    private int    jumlahBeli;
    private double subtotal;

    public ItemTransaksi(Barang barang, int jumlahBeli) {
        this.barang     = barang;
        this.jumlahBeli = jumlahBeli;
        this.subtotal   = barang.getHarga() * jumlahBeli;
    }

    public Barang getBarang() { return barang; }
    public int getJumlahBeli() { return jumlahBeli; }
    public double getSubtotal() { return subtotal; }

    public void setBarang(Barang barang) {
        this.barang   = barang;
        this.subtotal = barang.getHarga() * this.jumlahBeli;
    }

    public void setJumlahBeli(int jumlahBeli) {
        this.jumlahBeli = jumlahBeli;
        this.subtotal   = this.barang.getHarga() * jumlahBeli;
    }

    public void tampilkan() {
        System.out.printf("  %-20s x%-4d %13s\n",
                barang.getNama(),
                jumlahBeli,
                Util.formatRupiah(subtotal));
    }
}
