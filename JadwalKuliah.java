import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Kelas yang bertugas mengelola daftar jadwal kuliah dan total SKS.
 * Memiliki batas maksimum SKS.
 *
 * @author Abdullah Ali Zulfik
 */
public class JadwalKuliah {
    /** Daftar item jadwal yang sudah ditambahkan. */
    public List<JadwalItem> daftarJadwal;
    /** Total SKS dari semua mata kuliah yang ada di daftar. */
    public int totalSKS = 0;
    private static final int BATAS_SKS = 24;

    /**
     * Konstruktor default. Menginisialisasi daftar jadwal.
     */
    public JadwalKuliah() {
        this.daftarJadwal = new ArrayList<>();
    }

    /**
     * Menambahkan item jadwal ke daftar jika total SKS tidak melebihi batas (24 SKS).
     *
     * @param item Objek JadwalItem yang akan ditambahkan.
     */
    public void tambahJadwal(JadwalItem item) {
        if (totalSKS + item.getMatkul().jumlahSks <= BATAS_SKS) {
            daftarJadwal.add(item);
            totalSKS = totalSKS + item.getMatkul().jumlahSks;
        } else {
            System.out.println("Gagal menambahkan. Total SKS melebihi batas " + BATAS_SKS);
        }
    }

    /**
     * Menghapus item jadwal berdasarkan Kode Mata Kuliah.
     * Menggunakan Iterator untuk penghapusan yang aman.
     *
     * @param kodeMK Kode Mata Kuliah yang akan dihapus.
     */
    public void hapusJadwalBerdasarkanKode(String kodeMK) {

        Iterator<JadwalItem> iterator = daftarJadwal.iterator();
        boolean ditemukan = false;
        while (iterator.hasNext()) {
            JadwalItem item = iterator.next();
            if (item.getMatkul().KodeMataKuliah.equalsIgnoreCase(kodeMK)) {
                totalSKS -= item.getMatkul().jumlahSks;
                iterator.remove();
                ditemukan = true;
                System.out.println("Mata Kuliah dengan kode " + kodeMK + " berhasil dihapus.");
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Mata Kuliah dengan kode " + kodeMK + " tidak ditemukan.");
        }
        // -----------------------------------------------------
    }

    /**
     * Mencari dan menampilkan semua jadwal yang jatuh pada hari tertentu.
     *
     * @param hari Hari yang ingin dicari.
     */
    public void cariJadwalBerdasarkanHari(String hari) {

        System.out.println("--- Hasil Pencarian Jadwal Hari " + hari + " ---");
        boolean ditemukan = false;
        for (JadwalItem item : daftarJadwal) {
            if (item.getHari().equalsIgnoreCase(hari)) {
                item.display();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada jadwal pada hari " + hari + ".");
        }
        // -----------------------------------------------------
    }

    /**
     * Menghitung dan mengembalikan total SKS dari semua mata kuliah yang terdaftar.
     *
     * @return Total SKS saat ini.
     */
    public int hitungTotalSKS() {
        return totalSKS;
    }

    /**
     * Menampilkan seluruh daftar jadwal mata kuliah beserta total SKS.
     */
    public void tampilkan() {
        System.out.println("--- Jadwal Kuliah Anda ---");
        for (JadwalItem item : daftarJadwal) {
            item.display();
        }
        System.out.println("SKS Total: " + hitungTotalSKS());
    }
}
