package Trimflow;

public class HairColoring extends LayananBarber {
    private int tingkatBleaching; // 0 = tanpa bleaching, 1 = single, 2 = double

    public HairColoring(String kodeLayanan, String namaLayanan, double hargaDasar, int tingkatBleaching) {
        super(kodeLayanan, namaLayanan, hargaDasar);
        this.tingkatBleaching = tingkatBleaching;
    }

    public int getTingkatBleaching() {
        return tingkatBleaching;
    }

    @Override
    public double hitungTotalBiaya() {
        return getHargaDasar() + (tingkatBleaching * 50000);
    }

    @Override
    public int getEstimasiMenit() {
        return 60 + (tingkatBleaching * 30);
    }

    @Override
    public String deskripsiLayanan() {
        return getNamaLayanan() + " (Bleaching Level " + tingkatBleaching + ")";
    }
}
