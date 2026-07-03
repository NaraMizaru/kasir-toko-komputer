package com.m1zaru.kasir_toko_komputer;

public class Kasir {

    private static final int MAX_BARANG    = 50;
    private static final int MAX_TRANSAKSI = 100;
    private static final int MAX_ITEM      = 20;

    private Barang[]    daftarBarang;
    private int         jumlahBarang;
    private Transaksi[] daftarTransaksi;
    private int         jumlahTransaksi;
    private String      namaKasirAktif;

    public Kasir(String namaKasir) {
        this.namaKasirAktif  = namaKasir;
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

    public String tambahBarangBaru(String kode, String nama, double harga, int stok) {
        if (jumlahBarang >= MAX_BARANG) {
            return "Kapasitas barang sudah penuh! Maksimum " + MAX_BARANG + " barang.";
        }
        if (kode == null || kode.isEmpty()) {
            return "Kode barang tidak boleh kosong.";
        }
        if (nama == null || nama.isEmpty()) {
            return "Nama barang tidak boleh kosong.";
        }
        if (harga <= 0) {
            return "Harga harus lebih dari 0.";
        }
        if (stok < 0) {
            return "Stok tidak boleh negatif.";
        }
        if (cariBarangByKode(kode) != null) {
            return "Kode '" + kode + "' sudah digunakan. Coba kode lain.";
        }
        daftarBarang[jumlahBarang] = new Barang(kode.toUpperCase(), nama, harga, stok);
        jumlahBarang++;
        return null;
    }

    public Barang cariBarangByKode(String kode) {
        for (int i = 0; i < jumlahBarang; i++) {
            if (daftarBarang[i].getKode().equalsIgnoreCase(kode)) {
                return daftarBarang[i];
            }
        }
        return null;
    }

    public Transaksi buatTransaksiBaru() {
        String idTrx = "TRX-" + Util.getTanggalId() + "-" + String.format("%03d", jumlahTransaksi + 1);
        return new Transaksi(idTrx, namaKasirAktif, MAX_ITEM);
    }

    public void simpanTransaksi(Transaksi transaksi) {
        if (jumlahTransaksi < MAX_TRANSAKSI) {
            daftarTransaksi[jumlahTransaksi] = transaksi;
            jumlahTransaksi++;
        }
    }

    public Barang[]    getDaftarBarang()    { return daftarBarang; }
    public int         getJumlahBarang()    { return jumlahBarang; }
    public Transaksi[] getDaftarTransaksi() { return daftarTransaksi; }
    public int         getJumlahTransaksi() { return jumlahTransaksi; }
    public String      getNamaKasirAktif()  { return namaKasirAktif; }
    public int         getMaxBarang()       { return MAX_BARANG; }
}
