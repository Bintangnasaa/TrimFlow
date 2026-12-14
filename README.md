# Trimflow

**Trimflow** adalah aplikasi sistem manajemen barbershop berbasis Java (*Object-Oriented Programming*) yang dirancang untuk menyederhanakan serta mempercepat alur kerja operasional pangkas rambut, mulai dari pencatatan layanan potong rambut, pengelolaan produk tambahan, hingga transaksi pelanggan dan pencetakan nota secara ringkas dan efisien.

## Fitur Utama

* **Manajemen Layanan Barbershop:** Mengelola berbagai pilihan layanan (seperti potong rambut dan perawatan) lengkap dengan rincian harga.
* **Katalog Produk Tambahan:** Mendukung penambahan item produk perawatan rambut ke dalam transaksi pelanggan.
* **Proses Transaksi Terintegrasi:** Menghitung total biaya layanan dan produk secara otomatis dalam satu alur transaksi.
* **Cetak Nota Otomatis:** Menghasilkan rincian struk pembayaran yang rapi setelah transaksi selesai diproses.

## Struktur Proyek

* `Main.java` — Titik masuk utama program dan antarmuka interaksi pengguna (*console*).
* `Layanan.java` & `PotongRambut.java` — Representasi kelas dasar dan turunan untuk layanan barbershop.
* `Produk.java` — Pengelolaan data produk tambahan yang dijual di barbershop.
* `TransaksiBarber.java` — Logika inti pemrosesan transaksi, penambahan produk, penyelesaian pembayaran, dan pencetakan nota.

## Cara Menjalankan

1. **Clone repositori ini:**
   ```bash
   git clone [https://github.com/username/trimflow.git](https://github.com/username/trimflow.git)
   cd trimflow
