/**
 * Kelas yang merepresentasikan satu entri jadwal kuliah (mata kuliah, hari, dan kelas).
 * Digunakan sebagai elemen dalam daftar jadwal.
 *
 * @author Abdullah Ali Zulfik
 */
public class JadwalItem {

    private MataKuliah matkul;
    private String hari;
    private String kelas;

    /**
     * Konstruktor untuk membuat objek JadwalItem baru.
     *
     * @param matkul Objek MataKuliah yang terkait.
     * @param hari Hari pelaksanaan kuliah.
     * @param kelas Kode kelas (misalnya "A", "B", "C").
     */
    public JadwalItem(MataKuliah matkul, String hari, String kelas) {
        this.setMatkul(matkul);
        this.setHari(hari);
        this.setKelas(kelas);
    }

    /**
     * Menampilkan informasi detail jadwal ke konsol, termasuk info mata kuliah.
     */
    public void display() {
        getMatkul().info();
        System.out.println("Di hari: " + getHari() + ", Kelas: " + getKelas());
    }

    /**
     * Mengembalikan objek MataKuliah yang terkait dengan jadwal ini.
     *
     * @return Objek MataKuliah.
     */
    public MataKuliah getMatkul() {
        return matkul;
    }

    /**
     * Menetapkan objek MataKuliah untuk jadwal ini.
     *
     * @param matkul Objek MataKuliah baru.
     */
    public void setMatkul(MataKuliah matkul) {
        this.matkul = matkul;
    }

    /**
     * Mengembalikan hari pelaksanaan kuliah.
     *
     * @return Hari kuliah (String).
     */
    public String getHari() {
        return hari;
    }

    /**
     * Menetapkan hari pelaksanaan kuliah.
     *
     * @param hari Hari kuliah baru.
     */
    public void setHari(String hari) {
        this.hari = hari;
    }

    /**
     * Mengembalikan kode kelas.
     *
     * @return Kode kelas (String).
     */
    public String getKelas() {
        return kelas;
    }

    /**
     * Menetapkan kode kelas.
     *
     * @param kelas Kode kelas baru.
     */
    public void setKelas(String kelas) {
        this.kelas = kelas;
    }
}