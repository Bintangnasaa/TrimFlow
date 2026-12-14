# TrimFlow — Sistem Manajemen & Kasir Barbershop (Java OOP)

**TrimFlow** adalah aplikasi berbasis terminal (*Command-Line Interface*) yang dibangun menggunakan Java untuk mengelola operasional barbershop—mulai dari pemesanan layanan potong/perawatan rambut, perhitungan komisi kapster otomatis, pengelolaan stok produk *grooming*, hingga pencetakan nota transaksi.

Proyek ini dikembangkan untuk memenuhi tugas mata kuliah **Pemrograman Berorientasi Objek (PBO)** dengan menerapkan 13 entitas (11 *class* dan 2 *interface*), 4 pilar utama OOP, relasi antar-objek UML lengkap, serta *Design Pattern* (**Singleton** dan **Factory**).

---

## Fitur Utama
* **Manajemen Layanan Polimorfis:** Mendukung berbagai jenis layanan (`PotongReguler`, `HairColoring`, `BeardTrim`) dengan kalkulasi biaya tambahan dan estimasi durasi dinamis.
* **Transaksi & Cetak Struk:** Mencatat pemesanan layanan sekaligus pembelian produk *grooming* dalam satu nota terpadu (`CetakStruk`).
* **Kontrol Stok & Komisi Otomatis:** Stok produk berkurang otomatis saat transaksi selesai, diikuti penambahan komisi jasa untuk kapster yang melayani.
* **Pusat Data Terpadu (Singleton):** Menyimpan seluruh daftar layanan, kapster, produk, dan riwayat transaksi dalam satu instans sistem (`BarbershopSystem`).

---

## Arsitektur & Konsep OOP (13 Entitas)

| Konsep / Relasi | Implementasi pada Proyek |
| :--- | :--- |
| **Interface** | `DapatDipesan`, `CetakStruk` |
| **Abstraction** | `LayananBarber` (*abstract class*) |
| **Inheritance & Polymorphism** | `PotongReguler`, `HairColoring`, `BeardTrim` *extends* `LayananBarber` |
| **Encapsulation** | Validasi atribut `private` pada `ProdukGrooming` (`stok`) & `Kapster` (`totalKomisi`) |
| **Composition (`*--`)** | `TransaksiBarber` memiliki `ItemProduk` |
| **Aggregation (`o--`)** | `ItemProduk` merujuk ke master `ProdukGrooming` |
| **Association (`-->`)** | `TransaksiBarber` terhubung ke `Kapster` dan `LayananBarber` |
| **Dependency (`..>`)** | `TrimFlowApp` memanggil `LayananFactory` dan `BarbershopSystem` saat *runtime* |
| **Design Pattern** | **Singleton** (`BarbershopSystem`) & **Factory** (`LayananFactory`) |

---
## Link Penjelasan Projek 
https://www.youtube.com/watch?v=yV-acFR9Gys&feature=youtu.be

## Cara Menjalankan Program

1. **Clone repositori ini:**
   ```bash
   git clone [https://github.com/username-kamu/trimflow.git](https://github.com/username-kamu/trimflow.git)
   cd trimflow


   
