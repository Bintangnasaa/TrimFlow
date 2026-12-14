package Trimflow;

public abstract class LayananBarber implements DapatDipesan {
    private String kodeLayanan;
    private String namaLayanan;
    private double hargaDasar;

    public LayananBarber(String kodeLayanan, String namaLayanan, double hargaDasar) {
        this.kodeLayanan = kodeLayanan;
        this.namaLayanan = namaLayanan;
        this.hargaDasar = hargaDasar;
    }

    public String getKodeLayanan() {
        return kodeLayanan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public void setHargaDasar(double hargaDasar) {
        if (hargaDasar > 0) {
            this.hargaDasar = hargaDasar;
        }
    }

    public abstract double hitungTotalBiaya();
    public abstract String deskripsiLayanan();

    @Override
    public boolean cekKetersediaan(String waktuBooking) {
        return waktuBooking != null && !waktuBooking.trim().isEmpty();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Estimasi: %d mnt | Harga: Rp%,.0f",
                kodeLayanan, namaLayanan, this.getClass().getSimpleName(),
                getEstimasiMenit(), hitungTotalBiaya());
    }
}