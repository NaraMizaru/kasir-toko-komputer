package com.m1zaru.kasir_toko_komputer;

public class Laporan {

    public void cetakLaporan(Transaksi[] daftarTransaksi, int jumlahTransaksi) {
        Util.bersihkanLayar();
        Util.cetakGaris();
        Util.cetakTengah("LAPORAN TRANSAKSI");
        Util.cetakTengah(Util.NAMA_TOKO);
        Util.cetakTengah("Dicetak: " + Util.getWaktuSekarang());
        Util.cetakGaris();

        if (jumlahTransaksi == 0) {
            System.out.println("  [!] Belum ada transaksi yang tercatat.");
            Util.cetakGaris();
            return;
        }

        double totalPendapatan      = 0.0;
        double totalDiskonDiberikan = 0.0;
        int    totalItemTerjual     = 0;

        for (int i = 0; i < jumlahTransaksi; i++) {
            Transaksi trx = daftarTransaksi[i];

            System.out.println();
            System.out.printf("  [%d] %s\n", (i + 1), trx.getIdTransaksi());
            Util.cetakGarisTipis();
            System.out.printf("      Waktu   : %s\n", trx.getWaktu());
            System.out.printf("      Kasir   : %s\n", trx.getNamaKasir());
            System.out.printf("      Barang  : %d item\n", trx.getJumlahItem());

            for (int j = 0; j < trx.getJumlahItem(); j++) {
                ItemTransaksi item = trx.getItems()[j];
                System.out.printf("        - %-18s x%-3d = %s\n",
                        item.getBarang().getNama(),
                        item.getJumlahBeli(),
                        Util.formatRupiah(item.getSubtotal()));
            }

            Util.cetakGarisTipis();
            System.out.printf("      Subtotal  : %s\n", Util.formatRupiah(trx.getTotalSebelumDiskon()));

            if (trx.getDiskon() > 0) {
                System.out.printf("      Diskon    : - %s (10%%)\n", Util.formatRupiah(trx.getDiskon()));
            } else {
                System.out.printf("      Diskon    : Tidak ada\n");
            }

            System.out.printf("      PPN 11%%   : + %s\n", Util.formatRupiah(trx.getPajakNominal()));
            System.out.printf("      Grand Total: %s\n", Util.formatRupiah(trx.getGrandTotal()));

            totalPendapatan      += trx.getGrandTotal();
            totalDiskonDiberikan += trx.getDiskon();
            totalItemTerjual     += trx.getJumlahItem();
        }

        System.out.println();
        Util.cetakGaris();
        System.out.println("  RINGKASAN LAPORAN:");
        Util.cetakGarisTipis();
        System.out.printf("  Total Transaksi   : %d transaksi\n", jumlahTransaksi);
        System.out.printf("  Total Item Terjual: %d item\n", totalItemTerjual);
        Util.cetakBaris("  Total Diskon      :", Util.formatRupiah(totalDiskonDiberikan));
        Util.cetakBaris("  TOTAL PENDAPATAN  :", Util.formatRupiah(totalPendapatan));
        Util.cetakGaris();
    }
}
