/**
 * Kelas utama yang menjalankan aplikasi manajemen jadwal kuliah.
 * Bertanggung jawab untuk inisialisasi user, data jadwal, dan pengujian fitur.
 *
 * @author Abdullah Ali Zulfik
 */
public class AplikasiJadwalKuliah {
    /** Nama pengguna aplikasi. */
    public String nama;
    /** Objek JadwalKuliah yang menyimpan daftar mata kuliah. */
    public JadwalKuliah jadwal;

    /**
     * Konstruktor untuk menginisialisasi aplikasi.
     * Membuat objek jadwal baru dan menyimpan nama pengguna.
     *
     * @param namaUser Nama pengguna yang menjalankan aplikasi.
     */
    public AplikasiJadwalKuliah(String namaUser) {
        this.nama = namaUser;
        this.jadwal = new JadwalKuliah();
    }

    /**
     * Metode utama yang berisi logika eksekusi program.
     * Melakukan inisialisasi mata kuliah, item jadwal, dan menampilkan jadwal.
     */
    public void run() {
        System.out.println("Selamat datang, " + nama + "!");

        // Inisialisasi Mata Kuliah
        MataKuliah mk1 = new MataKuliah("IT001", "Pemrograman Dasar", 3);
        MataKuliah mk2 = new MataKuliah("IT002", "Struktur Data", 4);
        MataKuliah mk3 = new MataKuliah("IT003", "Basis Data", 3);
        MataKuliah mk4 = new MataKuliah("IT004", "Jaringan Komputer", 4);
        MataKuliah mk5 = new MataKuliah("IT005", "Sistem Operasi", 4);

        // Inisialisasi Item Jadwal
        JadwalItem ji1 = new JadwalItem(mk1, "Senin", "A");
        JadwalItem ji2 = new JadwalItem(mk2, "Selasa", "B");
        JadwalItem ji3 = new JadwalItem(mk3, "Rabu", "A");
        JadwalItem ji4 = new JadwalItem(mk4, "Kamis", "C");
        JadwalItem ji5 = new JadwalItem(mk5, "Jumat", "B");

        // Tambah Jadwal
        jadwal.tambahJadwal(ji1);
        jadwal.tambahJadwal(ji2);
        jadwal.tambahJadwal(ji3);
        jadwal.tambahJadwal(ji4);
        jadwal.tambahJadwal(ji5);

        // Tampilkan Jadwal Awal
        jadwal.tampilkan();
    }

    /**
     * Titik masuk (entry point) aplikasi Java.
     * Termasuk pengujian fitur hapus dan cari.
     *
     * @param args Argumen baris perintah (tidak digunakan).
     */
    public static void main(String[] args) {
        String user = "Abdullah Ali Zulfik";
        AplikasiJadwalKuliah app = new AplikasiJadwalKuliah(user);
        app.run(); // Menjalankan inisialisasi dan menampilkan jadwal awal

        System.out.println("\n==================================");
        System.out.println(">>> PENGUJIAN FITUR TAMBAHAN <<<");
        System.out.println("==================================");

        // 1. UJI FITUR HAPUS: Hapus Mata Kuliah "Basis Data" (Kode: IT003)
        System.out.println("\n[1. UJI HAPUS]");
        app.jadwal.hapusJadwalBerdasarkanKode("IT003");


        app.jadwal.tampilkan();


        System.out.println("\n[2. UJI CARI]");
        app.jadwal.cariJadwalBerdasarkanHari("Selasa");


        System.out.println("\n[3. UJI CARI NON-EXISTENT]");
        app.jadwal.cariJadwalBerdasarkanHari("Minggu");
    }
}
