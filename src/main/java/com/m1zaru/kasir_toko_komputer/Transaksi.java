package com.m1zaru.kasir_toko_komputer;

public class Transaksi {

    private static final double BATAS_DISKON      = 500_000.0;
    private static final double PERSENTASE_DISKON = 0.10;
    private static final double PERSENTASE_PAJAK  = 0.11;

    private String          idTransaksi;
    private String          waktu;
    private String          namaKasir;
    private ItemTransaksi[] items;
    private int             jumlahItem;
    private double          totalSebelumDiskon;
    private double          diskon;
    private double          pajakNominal;
    private double          grandTotal;
    private double          uangBayar;
    private double          kembalian;
    private boolean         sudahDibayar;

    public Transaksi(String idTransaksi, String namaKasir, int kapasitasMax) {
        this.idTransaksi  = idTransaksi;
        this.namaKasir    = namaKasir;
        this.waktu        = Util.getWaktuSekarang();
        this.items        = new ItemTransaksi[kapasitasMax];
        this.jumlahItem   = 0;
        this.sudahDibayar = false;
    }

    public boolean tambahItem(ItemTransaksi item) {
        if (jumlahItem < items.length) {
            items[jumlahItem] = item;
            jumlahItem++;
            return true;
        }
        return false;
    }

    public void hitungTotal() {
        totalSebelumDiskon = 0.0;
        for (int i = 0; i < jumlahItem; i++) {
            totalSebelumDiskon += items[i].getSubtotal();
        }

        if (totalSebelumDiskon > BATAS_DISKON) {
            diskon = totalSebelumDiskon * PERSENTASE_DISKON;
        } else {
            diskon = 0.0;
        }

        double setelahDiskon = totalSebelumDiskon - diskon;
        pajakNominal = setelahDiskon * PERSENTASE_PAJAK;
        grandTotal   = setelahDiskon + pajakNominal;
    }

    public boolean bayar(double uangBayar) {
        if (uangBayar >= grandTotal) {
            this.uangBayar    = uangBayar;
            this.kembalian    = uangBayar - grandTotal;
            this.sudahDibayar = true;
            return true;
        } else {
            return false;
        }
    }

    public String getIdTransaksi()       { return idTransaksi; }
    public String getWaktu()             { return waktu; }
    public String getNamaKasir()         { return namaKasir; }
    public ItemTransaksi[] getItems()    { return items; }
    public int getJumlahItem()           { return jumlahItem; }
    public double getTotalSebelumDiskon(){ return totalSebelumDiskon; }
    public double getDiskon()            { return diskon; }
    public double getPajakNominal()      { return pajakNominal; }
    public double getGrandTotal()        { return grandTotal; }
    public double getUangBayar()         { return uangBayar; }
    public double getKembalian()         { return kembalian; }
    public boolean isSudahDibayar()      { return sudahDibayar; }

    public String getInfoDiskon() {
        if (diskon > 0) {
            return "10% (Total > Rp 500.000)";
        } else {
            return "Tidak ada diskon";
        }
    }
}
