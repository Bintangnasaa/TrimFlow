package Trimflow;

public class ProdukGrooming {
    private String kodeProduk;
    private String namaProduk;
    private double harga;
    private int stok;

    public ProdukGrooming(String kodeProduk, String namaProduk, double harga, int stok) {
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
        }
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah > 0 && this.stok >= jumlah) {
            this.stok -= jumlah;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - Rp%,.0f (Stok: %d)",
                kodeProduk, namaProduk, harga, stok);
    }
}
