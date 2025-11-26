package operasi;

/**
 * Class Pembagian
 * Implementasi operasi pembagian
 *
 * TODO: Implementasikan interface Operasi
 */
public class Pembagian implements Operasi {

    /**
     * Menghitung hasil pembagian
     */
    @Override
    public double hitung(double angka1, double angka2) {
        // TODO: Implementasikan pembagian
        // PENTING: Jangan lupa cek apakah angka2 == 0
        // Jika angka2 == 0, throw exception atau return 0 dengan pesan error

        return 0; // Ganti dengan implementasi yang benar
    }

    /**
     * Mendapatkan nama operasi
     */
    @Override
    public String getNamaOperasi() {
        // TODO: Return nama operasi
        return "Pembagian";
    }
}
