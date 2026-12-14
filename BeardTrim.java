package Trimflow;

public class BeardTrim extends LayananBarber {
    private boolean hotTowel;

    public BeardTrim(String kodeLayanan, String namaLayanan, double hargaDasar, boolean hotTowel) {
        super(kodeLayanan, namaLayanan, hargaDasar);
        this.hotTowel = hotTowel;
    }

    public boolean isHotTowel() {
        return hotTowel;
    }

    @Override
    public double hitungTotalBiaya() {
        return getHargaDasar() + (hotTowel ? 10000 : 0);
    }

    @Override
    public int getEstimasiMenit() {
        return hotTowel ? 25 : 15;
    }

    @Override
    public String deskripsiLayanan() {
        return getNamaLayanan() + (hotTowel ? " + Hot Towel Compress" : " (Standard Trim)");
    }
}