# Static vs Non-Static di Java

## 📋 Ringkasan Cepat

| Aspek | **Static** | **Non-Static (Instance)** |
|-------|-----------|---------------------------|
| **Milik** | Class | Object/Instance |
| **Shared?** | ✅ Ya (semua object) | ❌ Tidak (tiap object beda) |
| **Akses** | `NamaClass.member` | `object.member` |
| **Kapan dibuat** | Saat class di-load | Saat object dibuat |
| **Memory** | 1 copy di memory | 1 copy per object |
| **Dari static method** | ✅ Bisa akses | ❌ Tidak bisa akses |
| **Dari instance method** | ✅ Bisa akses | ✅ Bisa akses |
| **Keyword `this`** | ❌ Tidak ada | ✅ Ada |

---

## 🎯 Konsep Dasar

### **Static = Milik CLASS**
- Dibuat sekali dan **SHARED** oleh semua object
- Tidak perlu buat object untuk akses
- Memory efficient (hanya 1 copy)

### **Non-Static = Milik OBJECT**
- Setiap object punya **COPY SENDIRI**
- Harus buat object dulu untuk akses
- Tiap object bisa punya nilai berbeda

---

## 💡 Analogi Sederhana

### Analogi Sekolah:

```
Class = Blueprint Siswa

STATIC:
- Nama Sekolah: "SMA Negeri 1" (sama untuk semua siswa)
- Total Siswa: 500 (shared counter)
- Alamat Sekolah: "Jl. Merdeka" (sama untuk semua)

NON-STATIC:
- Nama Siswa: "Budi", "Ani", "Citra" (beda-beda)
- Nilai: 85, 90, 78 (beda-beda)
- Kelas: "X-A", "X-B", "XI-C" (beda-beda)
```

---

## 📝 Contoh Kode

### 1️⃣ Deklarasi Static vs Non-Static

```java
public class Mobil {
    // STATIC - milik class, shared semua object
    static String pabrik = "Toyota";
    static int totalMobil = 0;

    // NON-STATIC - milik object, tiap object beda
    String warna;
    String platNomor;
    int tahunProduksi;
}
```

### 2️⃣ Akses Static Members

```java
// Static: Akses pakai NAMA CLASS (tidak perlu object)
System.out.println(Mobil.pabrik);        // "Toyota"
System.out.println(Mobil.totalMobil);    // 0

// Atau bisa lewat object (tapi tidak recommended)
Mobil mobil1 = new Mobil();
System.out.println(mobil1.pabrik);       // "Toyota" (work, tapi bad practice)
```

### 3️⃣ Akses Non-Static Members

```java
// Non-Static: HARUS pakai object
Mobil mobil1 = new Mobil();
mobil1.warna = "Merah";
mobil1.platNomor = "B 1234 CD";

Mobil mobil2 = new Mobil();
mobil2.warna = "Hitam";          // Beda dengan mobil1
mobil2.platNomor = "B 5678 EF";  // Beda dengan mobil1

// ❌ ERROR - tidak bisa akses pakai nama class
// System.out.println(Mobil.warna); // COMPILE ERROR!
```

### 4️⃣ Static Method vs Non-Static Method

```java
public class Kalkulator {
    int angka = 10; // non-static variable

    // STATIC METHOD
    public static int tambah(int a, int b) {
        // ✅ Bisa: Operasi tanpa butuh instance variable
        return a + b;

        // ❌ ERROR: Tidak bisa akses non-static variable
        // return a + b + angka; // COMPILE ERROR!

        // ❌ ERROR: Tidak bisa pakai 'this'
        // return this.angka; // COMPILE ERROR!
    }

    // NON-STATIC METHOD
    public int tambahDenganAngka(int a) {
        // ✅ Bisa: Akses non-static variable
        return a + this.angka;

        // ✅ Bisa: Pakai 'this'
        // ✅ Bisa: Akses static method juga
        return tambah(a, this.angka);
    }
}

// Cara pakai:
Kalkulator.tambah(5, 3);              // ✅ Static: langsung pakai class

Kalkulator k = new Kalkulator();
k.tambahDenganAngka(5);               // ✅ Non-static: butuh object
```

---

## 🔍 Demonstrasi Output

File: [`ContohStaticVsNonStatic.java`](file:///Users/amier/Developer/java-training/java-fundamental/ContohStaticVsNonStatic.java)

### Output Program:

```
=== DEMONSTRASI STATIC VS NON-STATIC ===

1. Memanggil STATIC method (tanpa object):
Pabrik: Toyota
Total mobil diproduksi: 0

3. Membuat 3 object mobil:

4. Info masing-masing mobil (NON-STATIC):
--- Mobil 1 ---
Warna: Merah          ← Beda untuk tiap object
Plat Nomor: B 1234 CD ← Beda untuk tiap object

--- Mobil 2 ---
Warna: Hitam          ← Beda dari mobil1
Plat Nomor: B 5678 EF ← Beda dari mobil1

5. Static variable (SHARED):
Total mobil diproduksi: 3  ← SAMA untuk semua object

6. Mengubah NON-STATIC variable (hanya mobil1):
Mobil 1 warna sekarang: Biru
Mobil 2 warna tetap: Hitam  ← Tidak terpengaruh

7. Mengubah STATIC variable (affect semua):
--- Semua mobil sekarang pabriknya Honda ---
Dibuat oleh: Honda  ← Berubah untuk SEMUA object
Dibuat oleh: Honda  ← Berubah untuk SEMUA object
```

---

## 📊 Diagram Memory

### Static Variable:

```
┌─────────────────────────────┐
│    CLASS: Mobil             │
│                             │
│  Static Variables (SHARED): │
│  ┌─────────────────────┐   │
│  │ pabrik = "Toyota"   │◄──┼── Semua object pakai ini
│  │ totalMobil = 3      │   │
│  └─────────────────────┘   │
└─────────────────────────────┘
        ▲         ▲         ▲
        │         │         │
     mobil1    mobil2    mobil3
```

### Non-Static Variable:

```
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│   mobil1     │  │   mobil2     │  │   mobil3     │
├──────────────┤  ├──────────────┤  ├──────────────┤
│ warna: Merah │  │ warna: Hitam │  │ warna: Putih │
│ plat: B1234  │  │ plat: B5678  │  │ plat: B9012  │
│ tahun: 2020  │  │ tahun: 2021  │  │ tahun: 2022  │
└──────────────┘  └──────────────┘  └──────────────┘
  ▲ Beda            ▲ Beda            ▲ Beda
```

---

## 🎓 Kapan Pakai Static?

### ✅ Gunakan STATIC untuk:

1. **Utility Methods** - Method yang tidak butuh instance data
   ```java
   Math.max(5, 10)
   String.valueOf(100)
   Collections.sort(list)
   ```

2. **Constants** - Nilai yang tidak berubah
   ```java
   static final double PI = 3.14159;
   static final String APP_NAME = "MyApp";
   ```

3. **Counter/Shared Data** - Data yang dibagi semua instance
   ```java
   static int totalUser = 0;
   static int idCounter = 0;
   ```

4. **Factory Methods**
   ```java
   public static Mobil createMobil(String warna) {
       return new Mobil(warna);
   }
   ```

### ❌ JANGAN pakai Static untuk:

1. **Data yang berbeda per object** - Pakai instance variable
2. **Method yang butuh access ke instance variable**
3. **Override method** - Static tidak bisa di-override

---

## ⚙️ Aturan Penting

### 1. Static Method Rules:
```java
public static void methodStatic() {
    // ✅ BISA:
    // - Akses static variable
    // - Panggil static method lain
    // - Buat object baru

    // ❌ TIDAK BISA:
    // - Akses instance variable
    // - Panggil instance method
    // - Pakai keyword 'this'
    // - Pakai keyword 'super'
}
```

### 2. Instance Method Rules:
```java
public void methodInstance() {
    // ✅ BISA:
    // - Akses instance variable
    // - Akses static variable
    // - Panggil instance method
    // - Panggil static method
    // - Pakai 'this'
    // - Pakai 'super'
}
```

---

## 💻 Contoh Nyata dari Java Standard Library

```java
// STATIC:
Math.max(10, 20)              // Tidak butuh object
Math.sqrt(16)
Integer.parseInt("123")
Arrays.sort(array)
Collections.shuffle(list)

// NON-STATIC:
String text = "Hello";
text.toUpperCase()            // Butuh object 'text'
text.length()
list.add("item")
scanner.nextInt()
```

---

## 🔥 Common Mistakes

### ❌ Mistake 1: Akses non-static dari static
```java
public class Test {
    int angka = 10;

    public static void main(String[] args) {
        System.out.println(angka); // ERROR!

        // ✅ FIX: Buat object dulu
        Test t = new Test();
        System.out.println(t.angka); // OK
    }
}
```

### ❌ Mistake 2: Pakai 'this' di static method
```java
public class Test {
    static int angka = 10;

    public static void cetak() {
        System.out.println(this.angka); // ERROR!

        // ✅ FIX: Langsung akses
        System.out.println(angka); // OK
        // atau
        System.out.println(Test.angka); // OK
    }
}
```

---

## 📚 Kesimpulan

| | Static | Non-Static |
|---|--------|------------|
| **Keyword** | `static` | (no keyword) |
| **Belong to** | Class | Object |
| **Created when** | Class loaded | Object created |
| **Instances** | 1 (shared) | Many (per object) |
| **Access via** | `ClassName.member` | `object.member` |
| **Use for** | Utilities, constants, shared data | Object-specific data |

**Ingat:**
- 🏢 **Static** = Kantor pusat (satu untuk semua)
- 👤 **Non-Static** = Karyawan (beda-beda)
