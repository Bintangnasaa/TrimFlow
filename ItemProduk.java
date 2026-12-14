package Trimflow;

public class ItemProduk {
    private ProdukGrooming produk;
    private int jumlah;

    public ItemProduk(ProdukGrooming produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public ProdukGrooming getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getSubtotal() {
        return produk.getHarga() * jumlah;
    }

    @Override
    public String toString() {
        return String.format("%s x%d (Rp%,.0f)", produk.getNamaProduk(), jumlah, getSubtotal());
    }
}