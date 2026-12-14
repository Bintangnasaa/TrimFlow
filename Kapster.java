package Trimflow;

public class Kapster {
    private String idKapster;
    private String namaKapster;
    private String level; // Junior/Senior
    private double totalKomisi;

    public Kapster(String idKapster, String namaKapster, String level) {
        this.idKapster = idKapster;
        this.namaKapster = namaKapster;
        this.level = level;
        this.totalKomisi = 0;
    }

    public String getIdKapster() {
        return idKapster;
    }

    public String getNamaKapster() {
        return namaKapster;
    }

    public String getLevel() {
        return level;
    }

    public double getTotalKomisi() {
        return totalKomisi;
    }

    public void tambahKomisi(double nilaiJasa) {
        double persentase = level.equalsIgnoreCase("Senior") ? 0.40 : 0.30;
        this.totalKomisi += (nilaiJasa * persentase);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Akumulasi Komisi: Rp%,.0f",
                idKapster, namaKapster, level, totalKomisi);
    }
}