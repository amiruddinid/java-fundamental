# Soal 1: Kalkulator Sederhana (1 File)

## Deskripsi
Buatlah program kalkulator sederhana menggunakan Java dalam **satu file saja**. Program ini harus dapat melakukan operasi matematika dasar.

## Requirement
1. Program harus dibuat dalam satu file bernama `KalkulatorSederhana.java`
2. Program harus memiliki method `main` sebagai titik awal eksekusi
3. Program harus dapat melakukan operasi:
   - Penjumlahan (+)
   - Pengurangan (-)
   - Perkalian (*)
   - Pembagian (/)
4. Program harus menerima input dari user menggunakan `Scanner`:
   - Angka pertama
   - Operator (+, -, *, /)
   - Angka kedua
5. Program harus menampilkan hasil operasi
6. Program harus menangani error jika user memasukkan operator yang tidak valid
7. Program harus menangani pembagian dengan nol

## Contoh Output
```
=== Kalkulator Sederhana ===
Masukkan angka pertama: 10
Masukkan operator (+, -, *, /): +
Masukkan angka kedua: 5
Hasil: 10.0 + 5.0 = 15.0

=== Kalkulator Sederhana ===
Masukkan angka pertama: 10
Masukkan operator (+, -, *, /): /
Masukkan angka kedua: 0
Error: Tidak dapat membagi dengan nol!

=== Kalkulator Sederhana ===
Masukkan angka pertama: 8
Masukkan operator (+, -, *, /): %
Masukkan angka kedua: 2
Error: Operator tidak valid!
```

## Tips
- Gunakan `Scanner` untuk menerima input dari user
- Gunakan `switch` statement atau `if-else` untuk menangani berbagai operator
- Gunakan tipe data `double` untuk mendukung angka desimal
- Jangan lupa untuk menutup `Scanner` setelah selesai digunakan

## Bonus (Opsional)
- Tambahkan operasi modulus (%)
- Tambahkan operasi pangkat (^)
- Buat program dapat mengulang (loop) sampai user memilih untuk keluar
