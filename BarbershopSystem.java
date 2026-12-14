package Trimflow;

import java.util.ArrayList;
import java.util.List;

public class BarbershopSystem implements CetakStruk {
    private static BarbershopSystem instance;
    private List<LayananBarber> daftarLayanan;
    private List<Kapster> daftarKapster;
    private List<ProdukGrooming> daftarProduk;
    private List<TransaksiBarber> riwayatTransaksi;

    private BarbershopSystem() {
        daftarLayanan = new ArrayList<>();
        daftarKapster = new ArrayList<>();
        daftarProduk = new ArrayList<>();
        riwayatTransaksi = new ArrayList<>();
        muatDataAwal();
    }

    public static BarbershopSystem getInstance() {
        if (instance == null) {
            instance = new BarbershopSystem();
        }
        return instance;
    }

    private void muatDataAwal() {
        daftarLayanan.add(LayananFactory.buatLayanan(1, "SRV-01", "Gentleman Cut", 35000, 1));
        daftarLayanan.add(LayananFactory.buatLayanan(2, "SRV-02", "Ash Grey Coloring", 120000, 2));
        daftarLayanan.add(LayananFactory.buatLayanan(3, "SRV-03", "Royal Beard Sculpt", 25000, 1));

        daftarKapster.add(new Kapster("KPS-01", "Raka", "Senior"));
        daftarKapster.add(new Kapster("KPS-02", "Dimas", "Junior"));

        daftarProduk.add(new ProdukGrooming("PRD-01", "Waterbased Clay Pomade", 65000, 20));
        daftarProduk.add(new ProdukGrooming("PRD-02", "Ginseng Hair Tonic", 45000, 15));
        daftarProduk.add(new ProdukGrooming("PRD-03", "Matte Styling Powder", 55000, 12));
    }

    public List<LayananBarber> getDaftarLayanan() { return daftarLayanan; }
    public List<Kapster> getDaftarKapster() { return daftarKapster; }
    public List<ProdukGrooming> getDaftarProduk() { return daftarProduk; }
    public List<TransaksiBarber> getRiwayatTransaksi() { return riwayatTransaksi; }

    public void tambahLayanan(LayananBarber layanan) { daftarLayanan.add(layanan); }
    public void catatTransaksi(TransaksiBarber trx) { riwayatTransaksi.add(trx); }

    @Override
    public String cetakNota() {
        double totalOmzet = 0;
        for (TransaksiBarber trx : riwayatTransaksi) {
            totalOmzet += trx.getTotalTagihan();
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n======================================================\n");
        sb.append("         LAPORAN HARIAN BARBERSHOP TRIMFLOW           \n");
        sb.append("======================================================\n");
        sb.append("Total Pelanggan Dilayani : ").append(riwayatTransaksi.size()).append(" transaksi\n");
        sb.append(String.format("Total Omzet Kotor        : Rp%,.0f\n", totalOmzet));
        sb.append("------------------------------------------------------\n");
        sb.append("REKAP KOMISI KAPSTER:\n");
        for (Kapster k : daftarKapster) {
            sb.append("- ").append(k).append("\n");
        }
        sb.append("------------------------------------------------------\n");
        sb.append("RIWAYAT TRANSAKSI:\n");
        if (riwayatTransaksi.isEmpty()) {
            sb.append("- Belum ada transaksi hari ini.\n");
        } else {
            for (TransaksiBarber t : riwayatTransaksi) {
                sb.append(String.format("- [%s] %s -> Total: Rp%,.0f\n",
                        t.getKodeTransaksi(), t.getNamaPelanggan(), t.getTotalTagihan()));
            }
        }
        sb.append("======================================================");
        return sb.toString();
    }
}