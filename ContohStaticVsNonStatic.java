/**
 * Contoh Static vs Non-Static
 * Demonstrasi perbedaan antara static dan non-static members
 */
public class ContohStaticVsNonStatic {

    // ============= VARIABEL =============

    // Static variable (milik class, shared oleh semua instance)
    static int jumlahMobil = 0;
    static String pabrik = "Toyota";

    // Non-static variable (milik instance/object, tiap object punya nilai sendiri)
    String warna;
    String platNomor;
    int tahunProduksi;

    // ============= CONSTRUCTOR =============

    public ContohStaticVsNonStatic(String warna, String platNomor, int tahun) {
        this.warna = warna;
        this.platNomor = platNomor;
        this.tahunProduksi = tahun;
        jumlahMobil++; // Setiap mobil dibuat, counter bertambah (shared)
    }

    // ============= STATIC METHOD =============

    /**
     * Static method: Bisa dipanggil tanpa membuat object
     * Hanya bisa akses static members
     */
    public static void infoPabrik() {
        System.out.println("Pabrik: " + pabrik);
        System.out.println("Total mobil diproduksi: " + jumlahMobil);

        // ❌ TIDAK BISA akses non-static variable
        // System.out.println(warna); // ERROR!
        // System.out.println(this.warna); // ERROR! 'this' tidak ada di static
    }

    public static int hitungDiskon(int harga, int persen) {
        return harga * persen / 100;
    }

    // ============= NON-STATIC METHOD =============

    /**
     * Non-static method: Harus dipanggil via object
     * Bisa akses static DAN non-static members
     */
    public void infoMobil() {
        // ✅ Bisa akses non-static variable
        System.out.println("Warna: " + this.warna);
        System.out.println("Plat Nomor: " + this.platNomor);
        System.out.println("Tahun: " + this.tahunProduksi);

        // ✅ Bisa akses static variable juga
        System.out.println("Dibuat oleh: " + pabrik);
    }

    public void cat(String warnaBaru) {
        System.out.println("Mengecat mobil dari " + this.warna + " menjadi " + warnaBaru);
        this.warna = warnaBaru;
    }

    // ============= MAIN METHOD =============

    public static void main(String[] args) {
        System.out.println("=== DEMONSTRASI STATIC VS NON-STATIC ===\n");

        // ───────────────────────────────────────────────────────
        // 1. STATIC METHOD - Dipanggil tanpa object
        // ───────────────────────────────────────────────────────
        System.out.println("1. Memanggil STATIC method (tanpa object):");
        ContohStaticVsNonStatic.infoPabrik(); // Pakai nama class
        // Atau bisa langsung karena di dalam class yang sama:
        // infoPabrik();

        System.out.println("\n2. Static method untuk hitung:");
        int diskon = ContohStaticVsNonStatic.hitungDiskon(100000, 10);
        System.out.println("Diskon 10% dari 100.000 = " + diskon);

        // ───────────────────────────────────────────────────────
        // 3. NON-STATIC - Harus buat object dulu
        // ───────────────────────────────────────────────────────
        System.out.println("\n3. Membuat 3 object mobil:");
        ContohStaticVsNonStatic mobil1 = new ContohStaticVsNonStatic("Merah", "B 1234 CD", 2020);
        ContohStaticVsNonStatic mobil2 = new ContohStaticVsNonStatic("Hitam", "B 5678 EF", 2021);
        ContohStaticVsNonStatic mobil3 = new ContohStaticVsNonStatic("Putih", "B 9012 GH", 2022);

        // ───────────────────────────────────────────────────────
        // 4. Setiap object punya data sendiri (non-static)
        // ───────────────────────────────────────────────────────
        System.out.println("\n4. Info masing-masing mobil (NON-STATIC):");
        System.out.println("--- Mobil 1 ---");
        mobil1.infoMobil();

        System.out.println("\n--- Mobil 2 ---");
        mobil2.infoMobil();

        System.out.println("\n--- Mobil 3 ---");
        mobil3.infoMobil();

        // ───────────────────────────────────────────────────────
        // 5. Static variable SHARED oleh semua object
        // ───────────────────────────────────────────────────────
        System.out.println("\n5. Static variable (SHARED):");
        System.out.println("Total mobil diproduksi: " + jumlahMobil); // Hasil: 3

        // ───────────────────────────────────────────────────────
        // 6. Mengubah non-static variable (hanya affect 1 object)
        // ───────────────────────────────────────────────────────
        System.out.println("\n6. Mengubah NON-STATIC variable (hanya mobil1):");
        mobil1.cat("Biru");
        System.out.println("Mobil 1 warna sekarang: " + mobil1.warna); // Biru
        System.out.println("Mobil 2 warna tetap: " + mobil2.warna);    // Hitam (tidak berubah)

        // ───────────────────────────────────────────────────────
        // 7. Mengubah static variable (affect SEMUA object)
        // ───────────────────────────────────────────────────────
        System.out.println("\n7. Mengubah STATIC variable (affect semua):");
        pabrik = "Honda"; // Ubah static variable

        System.out.println("--- Semua mobil sekarang pabriknya Honda ---");
        mobil1.infoMobil();
        System.out.println("---");
        mobil2.infoMobil();

        // ───────────────────────────────────────────────────────
        // 8. Kesimpulan
        // ───────────────────────────────────────────────────────
        System.out.println("\n=== KESIMPULAN ===");
        System.out.println("Static = Milik CLASS (shared semua object)");
        System.out.println("Non-Static = Milik OBJECT (tiap object beda)");
    }
}
