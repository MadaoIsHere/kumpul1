

# Aplikasi Manajemen Jadwal Kuliah 🎓

Aplikasi konsol sederhana berbasis Java yang dikembangkan untuk mencatat, mengelola, dan menampilkan jadwal mata kuliah mahasiswa, dengan menerapkan batasan total Satuan Kredit Semester (SKS)[cite: 681].

## Fitur dan Logika Bisnis ✨

* **Pencatatan Mata Kuliah:** Menyimpan data dasar (`KodeMataKuliah`, `namaMataKuliah`, `jumlahSks`).
* **Pengelolaan Jadwal:** Mengaitkan `MataKuliah` dengan detail Hari dan Kelas (`JadwalItem`).
* **Validasi Batasan SKS:** Mencegah penambahan mata kuliah jika total SKS (`totalSKS`) melebihi batas maksimum **24 SKS**. Logika ini diimplementasikan di kelas `JadwalKuliah`.
* **Penghitungan SKS:** Menghitung total SKS dari semua mata kuliah yang berhasil ditambahkan.

-----

## Struktur Kelas Utama 🧩

1.  **`MataKuliah`**: Kelas model yang menyimpan properti (`KodeMataKuliah`, `namaMataKuliah`, `jumlahSks`).
2.  **`JadwalItem`**: Entri jadwal yang mengaitkan objek `MataKuliah` dengan detail waktu (`hari`, `kelas`).
3.  **`JadwalKuliah`**: **Pengelola Jadwal**. Bertanggung jawab atas daftar dan menerapkan validasi batasan SKS.
4.  **`AplikasiJadwalKuliah`**: Kelas *entry point* (memuat `main` dan `run` method) untuk inisialisasi data dan eksekusi program.

-----

## Dokumentasi dan Kesiapan Tugas 2

Semua kelas, konstruktor, dan *method* utama (`tambahJadwal`, `hitungTotalSKS`, `run`, dll.) telah dilengkapi dengan **JavaDoc** yang mendetail[cite: 679].
* File ini berfungsi sebagai deskripsi dan panduan proyek.

### Contoh Hasil Output di Konsol 💻

Berikut adalah hasil eksekusi program `AplikasiJadwalKuliah.java` dengan data yang diinisialisasi di *method* `run()`:

```
Selamat datang, Abdullah Ali Zulfik!
--- Jadwal Kuliah Anda ---
Kode: IT001, Nama: Pemrograman Dasar, SKS: 3
Di hari: Senin, Kelas: A
Kode: IT002, Nama: Struktur Data, SKS: 4
Di hari: Selasa, Kelas: B
Kode: IT003, Nama: Basis Data, SKS: 3
Di hari: Rabu, Kelas: A
Kode: IT004, Nama: Jaringan Komputer, SKS: 4
Di hari: Kamis, Kelas: C
Kode: IT005, Nama: Sistem Operasi, SKS: 4
Di hari: Jumat, Kelas: B
SKS Total: 18
```