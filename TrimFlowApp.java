package Trimflow;

import java.util.List;
import java.util.Scanner;

public class TrimFlowApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BarbershopSystem system = BarbershopSystem.getInstance();

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n==========================================");
            System.out.println("   TRIMFLOW: BARBERSHOP MANAGEMENT    ");
            System.out.println("==========================================");
            System.out.println("1. Manajemen Layanan, Kapster & Stok Produk");
            System.out.println("2. Reservasi Pangkas & Checkout Transaksi");
            System.out.println("3. Laporan Omzet Harian & Komisi Kapster");
            System.out.println("0. Keluar Sistem");
            System.out.print("Pilih menu [0-3]: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Input harus angka! Pilih menu [0-3]: ");
                scanner.next();
            }
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    menuKatalogDanStok();
                    break;
                case 2:
                    menuTransaksiReservasi();
                    break;
                case 3:
                    System.out.println(system.cetakNota());
                    break;
                case 0:
                    System.out.println("Menutup sistem TrimFlow. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }

    private static void menuKatalogDanStok() {
        System.out.println("\n--- ALUR 1: LAYANAN, KAPSTER & PRODUK ---");
        System.out.println("1. Lihat Katalog Layanan, Kapster & Stok");
        System.out.println("2. Tambah Paket Layanan Baru (Factory Pattern)");
        System.out.println("3. Restock Produk Grooming");
        System.out.print("Pilih aksi: ");
        int sub = scanner.nextInt();
        scanner.nextLine();

        if (sub == 1) {
            System.out.println("\n[KATALOG LAYANAN BARBER]");
            for (LayananBarber l : system.getDaftarLayanan()) {
                System.out.println("- " + l);
            }
            System.out.println("\n[DAFTAR KAPSTER]");
            for (Kapster k : system.getDaftarKapster()) {
                System.out.println("- " + k);
            }
            System.out.println("\n[STOK PRODUK GROOMING]");
            for (ProdukGrooming p : system.getDaftarProduk()) {
                System.out.println("- " + p);
            }
        } else if (sub == 2) {
            System.out.println("Pilih Jenis Layanan: 1. Potong Reguler | 2. Hair Coloring | 3. Beard Trim");
            System.out.print("Tipe: ");
            int tipe = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Kode Layanan (misal SRV-04): ");
            String kode = scanner.nextLine();
            System.out.print("Nama Paket Layanan: ");
            String nama = scanner.nextLine();
            System.out.print("Harga Dasar (Rp): ");
            double harga = scanner.nextDouble();

            if (tipe == 1) {
                System.out.print("Termasuk Cuci Rambut? (1=Ya, 0=Tidak): ");
            } else if (tipe == 2) {
                System.out.print("Tingkat Bleaching (0 / 1 / 2): ");
            } else {
                System.out.print("Pakai Hot Towel? (1=Ya, 0=Tidak): ");
            }
            int ekstra = scanner.nextInt();
            scanner.nextLine();

            LayananBarber layananBaru = LayananFactory.buatLayanan(tipe, kode, nama, harga, ekstra);
            system.tambahLayanan(layananBaru);
            System.out.println("Layanan baru berhasil ditambahkan: " + layananBaru.getNamaLayanan());
        } else if (sub == 3) {
            List<ProdukGrooming> produkList = system.getDaftarProduk();
            for (int i = 0; i < produkList.size(); i++) {
                System.out.println((i + 1) + ". " + produkList.get(i));
            }
            System.out.print("Pilih nomor produk untuk restock (0 batal): ");
            int idx = scanner.nextInt() - 1;
            if (idx >= 0 && idx < produkList.size()) {
                System.out.print("Jumlah stok tambahan: ");
                int qty = scanner.nextInt();
                produkList.get(idx).tambahStok(qty);
                System.out.println("Stok produk berhasil diperbarui!");
            }
            scanner.nextLine();
        }
    }

    private static void menuTransaksiReservasi() {
        System.out.println("\n--- ALUR 2: RESERVASI & TRANSAKSI BARBER ---");
        System.out.print("Nama Pelanggan: ");
        String pelanggan = scanner.nextLine();
        System.out.print("Jam Booking (misal 15:30): ");
        String jam = scanner.nextLine();

        List<Kapster> kapsterList = system.getDaftarKapster();
        System.out.println("\nPilih Kapster:");
        for (int i = 0; i < kapsterList.size(); i++) {
            System.out.println((i + 1) + ". " + kapsterList.get(i));
        }
        System.out.print("Nomor Kapster: ");
        int idxKapster = scanner.nextInt() - 1;
        if (idxKapster < 0 || idxKapster >= kapsterList.size()) {
            System.out.println("Kapster tidak valid.");
            return;
        }
        Kapster kapsterPilihan = kapsterList.get(idxKapster);

        List<LayananBarber> layananList = system.getDaftarLayanan();
        System.out.println("\nPilih Paket Layanan:");
        for (int i = 0; i < layananList.size(); i++) {
            System.out.println((i + 1) + ". " + layananList.get(i));
        }
        System.out.print("Nomor Layanan: ");
        int idxLayanan = scanner.nextInt() - 1;
        if (idxLayanan < 0 || idxLayanan >= layananList.size()) {
            System.out.println("Layanan tidak valid.");
            return;
        }
        LayananBarber layananPilihan = layananList.get(idxLayanan);

        if (!layananPilihan.cekKetersediaan(jam)) {
            System.out.println("Waktu booking tidak valid!");
            return;
        }

        String kodeTrx = "TRX-" + String.format("%03d", system.getRiwayatTransaksi().size() + 1);
        TransaksiBarber transaksi = new TransaksiBarber(kodeTrx, pelanggan, jam, kapsterPilihan, layananPilihan);

        List<ProdukGrooming> produkList = system.getDaftarProduk();
        System.out.println("\nTambah Produk Grooming? (ketik 0 jika selesai):");
        while (true) {
            for (int i = 0; i < produkList.size(); i++) {
                System.out.println((i + 1) + ". " + produkList.get(i));
            }
            System.out.print("Pilih nomor produk (0 selesai): ");
            int idxPrd = scanner.nextInt() - 1;
            if (idxPrd == -1) break;
            if (idxPrd >= 0 && idxPrd < produkList.size()) {
                System.out.print("Jumlah beli: ");
                int qty = scanner.nextInt();
                if (transaksi.tambahProduk(produkList.get(idxPrd), qty)) {
                    System.out.println("Produk ditambahkan ke keranjang.");
                } else {
                    System.out.println("Gagal: stok produk tidak mencukupi!");
                }
            }
        }
        scanner.nextLine();

        transaksi.selesaikanTransaksi();
        system.catatTransaksi(transaksi);
        System.out.println(transaksi.cetakNota());
    }
}