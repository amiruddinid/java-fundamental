import java.util.Scanner;

/**
 * Kalkulator OOP - Soal 2
 * Program kalkulator dengan pendekatan Object-Oriented Programming
 *
 * TODO: Lengkapi program ini untuk menggunakan class-class operasi
 */
public class Kalkulator {

    public static void main(String[] args) {
        // TODO: Buat object Scanner untuk menerima input
        Scanner scanner = new Scanner(System.in);

        // TODO: Tampilkan header program
        System.out.println("=== Kalkulator OOP ===");

        // TODO: Minta input angka pertama dari user
        System.out.print("Masukkan angka pertama: ");
        // double angka1 = ...

        // TODO: Minta input operator dari user (+, -, *, /)
        System.out.print("Masukkan operator (+, -, *, /): ");
        // String operator = ...

        // TODO: Minta input angka kedua dari user
        System.out.print("Masukkan angka kedua: ");
        // double angka2 = ...

        // TODO: Deklarasikan variabel untuk menyimpan object Operasi
        // Operasi operasi = null;

        // TODO: Gunakan switch atau if-else untuk memilih operasi yang sesuai
        // Manfaatkan polymorphism: buat object dari class yang sesuai
        // switch(operator) {
        //     case "+":
        //         operasi = new Penjumlahan();
        //         break;
        //     case "-":
        //         operasi = new Pengurangan();
        //         break;
        //     case "*":
        //         operasi = new Perkalian();
        //         break;
        //     case "/":
        //         operasi = new Pembagian();
        //         break;
        //     default:
        //         System.out.println("Error: Operator tidak valid!");
        //         scanner.close();
        //         return;
        // }

        // TODO: Tampilkan nama operasi yang digunakan
        // System.out.println("Menggunakan operasi: " + operasi.getNamaOperasi());

        // TODO: Hitung hasil menggunakan method hitung()
        // double hasil = operasi.hitung(angka1, angka2);

        // TODO: Tampilkan hasil
        // System.out.println("Hasil: " + angka1 + " " + operator + " " + angka2 + " = " + hasil);

        // TODO: Jangan lupa tutup scanner
        scanner.close();
    }
}
