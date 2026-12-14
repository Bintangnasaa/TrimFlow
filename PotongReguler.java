package Trimflow;

public class PotongReguler extends LayananBarber {
    private boolean termasukCuciRambut;

    public PotongReguler(String kodeLayanan, String namaLayanan, double hargaDasar, boolean termasukCuciRambut) {
        super(kodeLayanan, namaLayanan, hargaDasar);
        this.termasukCuciRambut = termasukCuciRambut;
    }

    public boolean isTermasukCuciRambut() {
        return termasukCuciRambut;
    }

    @Override
    public double hitungTotalBiaya() {
        return getHargaDasar() + (termasukCuciRambut ? 15000 : 0);
    }

    @Override
    public int getEstimasiMenit() {
        return termasukCuciRambut ? 45 : 30;
    }

    @Override
    public String deskripsiLayanan() {
        return getNamaLayanan() + (termasukCuciRambut ? " + Hair Wash & Tonic" : " (Dry Cut)");
    }
}