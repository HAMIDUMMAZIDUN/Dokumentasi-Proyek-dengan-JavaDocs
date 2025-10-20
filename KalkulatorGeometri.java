/**
 * Kelas ini menyediakan berbagai metode statis untuk menghitung besaran
 * geometri dasar seperti luas dan keliling.
 * <p>
 * Digunakan untuk tujuan perhitungan matematika dalam proyek utama. Kelas ini tidak dapat
 * diinstansiasi karena semua metodenya adalah statis.
 *
 * @author Hamid Abdul Aziz
 * @version 1.0
 * @since 2023-10-05
 */
public class KalkulatorGeometri {
    /** Nilai konstanta Pi (π) yang digunakan dalam perhitungan. */
    private static final double PI = 3.14159265359;
    
    /**
     * Menghitung luas dari sebuah persegi panjang.
     * <p>
     * Metode ini mengalikan nilai panjang dan lebar yang diberikan untuk mendapatkan luas.
     *
     * @param panjang Nilai panjang persegi panjang. Harus lebih dari 0.
     * @param lebar Nilai lebar persegi panjang. Harus lebih dari 0.
     * @return Luas total persegi panjang dalam satuan kuadrat yang sama dengan input.
     * @throws IllegalArgumentException Jika nilai {@code panjang} atau {@code lebar}
     * adalah nol atau negatif.
     */
    public static double hitungLuasPersegiPanjang(double panjang, double lebar) {
        if (panjang <= 0 || lebar <= 0) {
            throw new IllegalArgumentException("Panjang dan lebar harus positif.");
        }
        return panjang * lebar;
    }
    
    /**
     * Menghitung keliling dari sebuah lingkaran.
     * <p>
     * Perhitungan menggunakan rumus keliling lingkaran, yaitu 2 * Pi * jari-jari.
     *
     * @param jariJari Nilai jari-jari lingkaran. Harus lebih dari 0.
     * @return Keliling total lingkaran.
     * @throws IllegalArgumentException Jika nilai {@code jariJari} adalah nol atau negatif.
     * @see KalkulatorGeometri#hitungLuasPersegiPanjang(double, double)
     */
    public static double hitungKelilingLingkaran(double jariJari) {
        if (jariJari <= 0) {
            throw new IllegalArgumentException("Jari-jari harus positif.");
        }
        return 2 * PI * jariJari;
    }
}