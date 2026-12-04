# Sistem Informasi Jasa Fotografi (PBO 2)

Aplikasi desktop berbasis Java Swing dan MySQL yang menerapkan konsep **Pemrograman Berorientasi Objek (OOP)** dengan arsitektur pemisahan antara lapisan antarmuka pengguna (`JFrame`) dan pengelolaan basis data (`CRUD`).

## Identitas Mahasiswa
* **Nama Lengkap:** Muhammad Reynaldy Abhista Putra
* **NPM:** 2410010010
* **Kelas:** 5A Non Reguler Banjarmasin
* **Program Studi:** Teknik Informatika
* **Perguruan Tinggi:** Universitas Islam Kalimantan Muhammad Arsyad Al Banjari (UNISKA)
* **Mata Kuliah:** Pemrograman Berorientasi Objek 2 (PBO 2)

---

## Referensi Jurnal
Perancangan basis data pada project ini mengacu pada pemodelan *Logical Record Structure* (LRS) dari jurnal ilmiah:
* **Judul:** *Extreme Programming Dalam Perancangan Sistem Informasi Jasa Fotografi*
* **Penulis:** Doni Andriansyah, Ilamsyah, Lukman Nulhakim
* **Publikasi:** ICIT Journal

---

## Struktur Database (`Jasa_2410010010`)
Basis data `Jasa_2410010010` terdiri dari **5 tabel relasional utama** yang menangani alur pemesanan layanan fotografi tanpa memerlukan tabel `admin` atau `login` terpisah:

1. **`kategori_paket`** *(Tabel Master Kategori)*
   * Menyimpan pengelompokan jenis layanan fotografi (contoh: *Prewedding Packages*, *Wedding Packages*).
   * Atribut: `id_kategori` (PK), `nm_kategori`.
2. **`paket`** *(Tabel Katalog Jasa)*
   * Menyimpan rincian paket layanan, deskripsi fasilitas, dan harga paket.
   * Atribut: `id_paket` (PK), `id_kategori` (FK), `nm_paket`, `deskripsi_paket`, `harga_paket`.
3. **`order`** *(Tabel Transaksi & Pelanggan)*
   * Mencatat transaksi pemesanan jasa sekaligus menyimpan biodata dan kredensial kontak pelanggan secara langsung.
   * Atribut: `id_order` (PK), `id_paket` (FK), `tgl_order`, `nm_pelanggan`, `alamat`, `nohp`, `noktp`, `email`, `password`, `lokasi`, `deskripsi_order`, `status_order`.
4. **`bank`** *(Tabel Master Bank)*
   * Menyimpan daftar rekening bank tujuan pembayaran transfer.
   * Atribut: `id_bank` (PK), `nm_bank`.
5. **`pembayaran`** *(Tabel Transaksi Pembayaran)*
   * Mencatat riwayat pembayaran DP maupun pelunasan yang terhubung dengan transaksi pemesanan dan rekening bank.
   * Atribut: `id_pembayaran` (PK), `id_order` (FK), `id_bank` (FK), `tgl_pembayaran`, `jumlah_bayar`, `deskripsi_pembayaran`, `bukti_bayar`, `status_bayar`.

---

## Struktur Project & Teknologi
* **Bahasa Pemrograman:** Java (Java Swing GUI)
* **IDE:** Apache NetBeans
* **Database & Driver:** MySQL (`mysql-connector-java-5.1.23-bin.jar`)
* **Susunan Package:**
  * `CRUD/crud.java` — Class penghubung JDBC MySQL dan method operasi database (`INSERT`, `UPDATE`, `DELETE`) menggunakan `PreparedStatement` maupun `Statement`.
  * `frame/framePaket.java` — Form antarmuka pengguna (`JFrame`) untuk input data tabel `paket` dengan 4 variasi metode penyimpanan JDBC.
  * `sistemjasa_2410010010/SistemJasa_2410010010.java` — Class utama (`main`) untuk pengujian eksekusi method CRUD.

---

## Cara Menjalankan Project
1. Jalankan modul **Apache** dan **MySQL** melalui **XAMPP Control Panel**.
2. Buka **phpMyAdmin**, lalu impor file `Jasa_2410010010.sql` untuk membuat database beserta kelima tabelnya.
3. Buka project di **NetBeans**, pastikan library `mysql-connector-java-5.1.23-bin.jar` sudah terpasang pada bagian **Libraries > Classpath**.
4. Klik kanan pada file `frame/framePaket.java` dan pilih **Run File** (`Shift + F6`).
