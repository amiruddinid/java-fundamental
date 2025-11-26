# Soal 2: Kalkulator dengan OOP (Beberapa File)

## Deskripsi
Buatlah program kalkulator menggunakan prinsip **Object-Oriented Programming (OOP)** dengan memisahkan kode ke dalam beberapa file/class. Program ini harus dapat melakukan operasi matematika dasar dengan struktur yang lebih terorganisir.

## Requirement

### 1. Class Structure
Program harus terdiri dari minimal **3 file/class**:

#### a. `Operasi.java` (Interface atau Abstract Class)
- Buat interface atau abstract class yang mendefinisikan method untuk operasi matematika
- Method yang harus ada: `hitung(double angka1, double angka2)`

#### b. Class Implementasi Operasi (4 file terpisah)
Buat class terpisah untuk setiap operasi yang mengimplementasikan interface `Operasi`:
- `Penjumlahan.java` - implementasi operasi penjumlahan
- `Pengurangan.java` - implementasi operasi pengurangan
- `Perkalian.java` - implementasi operasi perkalian
- `Pembagian.java` - implementasi operasi pembagian (harus menangani pembagian dengan nol)

#### c. `Kalkulator.java` (Main Class)
- Class utama yang berisi method `main`
- Menggunakan object dari class-class operasi
- Menangani input dari user
- Menampilkan hasil

### 2. Fitur Program
- Program harus menerima input dari user (angka pertama, operator, angka kedua)
- Program harus memilih operasi yang sesuai berdasarkan operator
- Program harus menampilkan hasil operasi
- Program harus menangani error (operator tidak valid, pembagian dengan nol)

### 3. Prinsip OOP yang Harus Diterapkan
- **Encapsulation**: Gunakan access modifier dengan benar (private, public)
- **Abstraction**: Gunakan interface atau abstract class untuk mendefinisikan kontrak
- **Inheritance**: Class operasi mewarisi dari interface/abstract class
- **Polymorphism**: Gunakan polymorphism untuk memilih operasi yang tepat

## Struktur File
```
java-fundamental/
├── operasi/
│   ├── Operasi.java (interface/abstract class)
│   ├── Penjumlahan.java
│   ├── Pengurangan.java
│   ├── Perkalian.java
│   └── Pembagian.java
└── Kalkulator.java (main class)
```

## Contoh Output
```
=== Kalkulator OOP ===
Masukkan angka pertama: 15
Masukkan operator (+, -, *, /): *
Masukkan angka kedua: 3
Menggunakan operasi: Perkalian
Hasil: 15.0 * 3.0 = 45.0

=== Kalkulator OOP ===
Masukkan angka pertama: 20
Masukkan operator (+, -, *, /): /
Masukkan angka kedua: 4
Menggunakan operasi: Pembagian
Hasil: 20.0 / 4.0 = 5.0
```

## Contoh Implementasi Interface (Hint)

```java
// File: operasi/Operasi.java
public interface Operasi {
    double hitung(double angka1, double angka2);
    String getNamaOperasi();
}

// File: operasi/Penjumlahan.java
public class Penjumlahan implements Operasi {
    @Override
    public double hitung(double angka1, double angka2) {
        // TODO: Implementasikan penjumlahan
        return 0;
    }

    @Override
    public String getNamaOperasi() {
        return "Penjumlahan";
    }
}
```

## Tips
- Buat folder `operasi` untuk menyimpan semua class operasi
- Gunakan `package operasi;` di setiap class dalam folder operasi
- Import class operasi di `Kalkulator.java` dengan `import operasi.*;`
- Gunakan polymorphism: `Operasi op = new Penjumlahan();`
- Manfaatkan HashMap atau switch untuk mapping operator ke class yang sesuai

## Bonus (Opsional)
- Tambahkan class `RiwayatKalkulator` untuk menyimpan history operasi
- Implementasikan method `tampilkanRiwayat()` untuk menampilkan semua operasi yang pernah dilakukan
- Buat menu untuk user memilih: (1) Hitung, (2) Lihat Riwayat, (3) Keluar
- Tambahkan operasi matematika lanjutan: modulus, pangkat, akar kuadrat (buat class baru untuk masing-masing)
- Implementasikan error handling menggunakan custom exception (e.g., `PembagianDenganNolException`)
