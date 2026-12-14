package Trimflow;

import java.util.ArrayList;
import java.util.List;

public class TransaksiBarber implements CetakStruk {
    private String kodeTransaksi;
    private String namaPelanggan;
    private String jamBooking;
    private Kapster kapster;
    private LayananBarber layanan;
    private List<ItemProduk> daftarBelanja;
    private double totalTagihan;

    public TransaksiBarber(String kodeTransaksi, String namaPelanggan, String jamBooking,
                           Kapster kapster, LayananBarber layanan) {
        this.kodeTransaksi = kodeTransaksi;
        this.namaPelanggan = namaPelanggan;
        this.jamBooking = jamBooking;
        this.kapster = kapster;
        this.layanan = layanan;
        this.daftarBelanja = new ArrayList<>();
    }

    public boolean tambahProduk(ProdukGrooming produk, int qty) {
        if (produk.kurangiStok(qty)) {
            daftarBelanja.add(new ItemProduk(produk, qty));
            return true;
        }
        return false;
    }

    public void selesaikanTransaksi() {
        double biayaJasa = layanan.hitungTotalBiaya();
        double biayaProduk = 0;
        for (ItemProduk item : daftarBelanja) {
            biayaProduk += item.getSubtotal();
        }
        this.totalTagihan = biayaJasa + biayaProduk;
        kapster.tambahKomisi(biayaJasa);
    }

    public double getTotalTagihan() {
        return totalTagihan;
    }

    public String getKodeTransaksi() {
        return kodeTransaksi;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    @Override
    public String cetakNota() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n==============================================\n");
        sb.append("            STRUK TRANSAKSI TRIMFLOW          \n");
        sb.append("==============================================\n");
        sb.append("No. Nota   : ").append(kodeTransaksi).append("\n");
        sb.append("Pelanggan  : ").append(namaPelanggan).append(" (Jam: ").append(jamBooking).append(")\n");
        sb.append("Kapster    : ").append(kapster.getNamaKapster()).append(" [").append(kapster.getLevel()).append("]\n");
        sb.append("----------------------------------------------\n");
        sb.append("Layanan    : ").append(layanan.deskripsiLayanan()).append("\n");
        sb.append("Durasi     : ").append(layanan.getEstimasiMenit()).append(" menit\n");
        sb.append(String.format("Biaya Jasa : Rp%,.0f\n", layanan.hitungTotalBiaya()));

        if (!daftarBelanja.isEmpty()) {
            sb.append("Produk Grooming:\n");
            for (ItemProduk item : daftarBelanja) {
                sb.append("  - ").append(item).append("\n");
            }
        }
        sb.append("----------------------------------------------\n");
        sb.append(String.format("TOTAL BAYAR: Rp%,.0f\n", totalTagihan));
        sb.append("==============================================");
        return sb.toString();
    }
}