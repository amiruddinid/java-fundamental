import java.util.Scanner;

/**
 * Kalkulator Sederhana - Soal 1
 * Program kalkulator sederhana dalam satu file
 *
 * TODO: Lengkapi program ini untuk dapat melakukan operasi matematika dasar
 */
public class KalkulatorSederhana {

    public static void main(String[] args) {
        // TODO: Buat object Scanner untuk menerima input
        Scanner scanner = new Scanner(System.in);

        // TODO: Tampilkan header program
        System.out.println("=== Kalkulator Sederhana ===");

        // TODO: Minta input angka pertama dari user
        System.out.print("Masukkan angka pertama: ");
        // double angka1 = ...

        // TODO: Minta input operator dari user (+, -, *, /)
        System.out.print("Masukkan operator (+, -, *, /): ");
        // String operator = ...

        // TODO: Minta input angka kedua dari user
        System.out.print("Masukkan angka kedua: ");
        // double angka2 = ...

        // TODO: Buat variabel untuk menyimpan hasil
        double hasil = 0;
        boolean operasiValid = true;

        // TODO: Gunakan switch atau if-else untuk menangani berbagai operator
        // switch(operator) {
        //     case "+":
        //         // Lakukan penjumlahan
        //         break;
        //     case "-":
        //         // Lakukan pengurangan
        //         break;
        //     case "*":
        //         // Lakukan perkalian
        //         break;
        //     case "/":
        //         // Lakukan pembagian
        //         // PENTING: Cek apakah angka2 == 0
        //         break;
        //     default:
        //         // Operator tidak valid
        //         operasiValid = false;
        //         break;
        // }

        // TODO: Tampilkan hasil atau error message
        // if (operasiValid) {
        //     System.out.println("Hasil: " + angka1 + " " + operator + " " + angka2 + " = " + hasil);
        // } else {
        //     System.out.println("Error: Operator tidak valid!");
        // }

        // TODO: Jangan lupa tutup scanner
        scanner.close();
    }
}
