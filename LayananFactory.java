package Trimflow;

public class LayananFactory {
    public static LayananBarber buatLayanan(int tipe, String kode, String nama, double hargaDasar, int opsiEkstra) {
        switch (tipe) {
            case 1:
                return new PotongReguler(kode, nama, hargaDasar, opsiEkstra == 1);
            case 2:
                return new HairColoring(kode, nama, hargaDasar, opsiEkstra);
            case 3:
                return new BeardTrim(kode, nama, hargaDasar, opsiEkstra == 1);
            default:
                throw new IllegalArgumentException("Tipe layanan tidak dikenal!");
        }
    }
}