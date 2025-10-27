/**
 * Kelas yang merepresentasikan satu mata kuliah, berisi kode, nama, dan jumlah SKS.
 *
 * @author Abdullah Ali Zulfik
 */
public class MataKuliah {

    /** Kode unik mata kuliah (misalnya "IT001"). */
    public String KodeMataKuliah;
    /** Nama lengkap mata kuliah. */
    public String namaMataKuliah;
    /** Jumlah SKS mata kuliah. */
    public int jumlahSks;

    /**
     * Konstruktor untuk membuat objek MataKuliah baru.
     *
     * @param k Kode mata kuliah.
     * @param namaMataKuliah Nama lengkap mata kuliah.
     * @param jumlahSks Jumlah SKS mata kuliah.
     */
    public MataKuliah(String k, String namaMataKuliah, int jumlahSks) {
        this.KodeMataKuliah = k;
        this.namaMataKuliah = namaMataKuliah;
        this.jumlahSks = jumlahSks;
    }

    /**
     * Menampilkan informasi dasar mata kuliah (Kode, Nama, SKS) ke konsol.
     */
    public void info() {
        System.out.println("Kode: " + KodeMataKuliah + ", Nama: " + namaMataKuliah + ", SKS: " + jumlahSks);
    }
}