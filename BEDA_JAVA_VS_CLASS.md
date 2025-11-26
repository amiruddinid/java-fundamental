# Perbedaan File .java dan .class

## 📋 Ringkasan Singkat

| Aspek | `.java` | `.class` |
|-------|---------|----------|
| **Tipe** | Source Code (Kode Sumber) | Bytecode (Kode Compiled) |
| **Format** | Text, readable | Binary, not readable |
| **Dibuat oleh** | Programmer (manual) | Compiler `javac` (otomatis) |
| **Dapat diedit?** | ✅ Ya | ❌ Tidak |
| **Ukuran** | Lebih kecil | Lebih besar |
| **Digunakan untuk** | Development | Execution (runtime) |

---

## 🔄 Proses dari `.java` ke `.class`

### 1️⃣ **Menulis Kode (.java)**
```java
public class ContohKompilasi {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```
📝 File: `ContohKompilasi.java` (220 bytes)

### 2️⃣ **Kompilasi dengan javac**
```bash
javac ContohKompilasi.java
```
🔨 Compiler mengubah source code menjadi bytecode

### 3️⃣ **Hasil: Bytecode (.class)**
```
ContohKompilasi.class: compiled Java class data, version 65.0
```
🔢 File: `ContohKompilasi.class` (514 bytes) - file binary

### 4️⃣ **Eksekusi dengan JVM**
```bash
java ContohKompilasi
```
▶️ JVM membaca `.class` dan menjalankan program

---

## 💡 Demonstrasi Nyata

Dari contoh di atas:

```bash
# Lihat file yang ada
-rw-r--r--  220B  ContohKompilasi.java   ← Source code (text)
-rw-r--r--  514B  ContohKompilasi.class  ← Bytecode (binary)

# Isi .java (bisa dibaca):
public class ContohKompilasi {
    public static void main(String[] args) {
        System.out.println("File .java adalah source code");

# Isi .class (binary, tidak bisa dibaca):
compiled Java class data, version 65.0
```

**Output ketika dijalankan:**
```
File .java adalah source code
File .class adalah bytecode hasil kompilasi
```

---

## 🎯 Analogi Sederhana

| Konsep | Analogi |
|--------|---------|
| **`.java`** | 📄 Resep masakan (dalam bahasa Indonesia) |
| **`javac`** | 👨‍🍳 Chef yang menterjemahkan resep |
| **`.class`** | 🍳 Instruksi memasak (dalam bahasa mesin) |
| **`java/JVM`** | 🔥 Kompor yang menjalankan instruksi |

---

## ⚙️ Detail Teknis

### File `.java`:
- Ekstensi: `.java`
- Encoding: UTF-8 text
- Contoh: `Quickstart.java`, `Kalkulator.java`
- Bisa dibuka dengan: Text Editor, IDE (VS Code, IntelliJ, Eclipse)
- Versi control: ✅ Di-commit ke Git

### File `.class`:
- Ekstensi: `.class`
- Format: Java bytecode (binary)
- Magic number: `CA FE BA BE` (hex signature)
- Berisi: Compiled code, constant pool, metadata
- Tools untuk lihat: `javap` (Java disassembler)
- Versi control: ❌ Jangan di-commit ke Git (di `.gitignore`)

---

## 🛠️ Perintah Penting

```bash
# Compile .java menjadi .class
javac NamaFile.java

# Jalankan .class (tanpa ekstensi!)
java NamaFile

# Lihat isi .class (disassemble)
javap -c NamaFile

# Lihat detail .class
javap -verbose NamaFile

# Compile multiple files
javac *.java

# Compile dengan specify output directory
javac -d output/ NamaFile.java
```

---

## 🔍 Lihat Bytecode (Opsional)

Untuk melihat isi bytecode dari `.class`:

```bash
javap -c ContohKompilasi
```

Output (bytecode instructions):
```
Compiled from "ContohKompilasi.java"
public class ContohKompilasi {
  public ContohKompilasi();
    Code:
       0: aload_0
       1: invokespecial #1  // Method java/lang/Object."<init>"
       4: return

  public static void main(java.lang.String[]);
    Code:
       0: getstatic     #7  // Field java/lang/System.out
       3: ldc           #13 // String File .java adalah source code
       5: invokevirtual #15 // Method java/io/PrintStream.println
       8: return
}
```

---

## ❓ FAQ

**Q: Apakah .class bisa dijalankan tanpa .java?**
A: ✅ Ya! Anda hanya perlu `.class` untuk menjalankan program.

**Q: Bisakah saya membagikan program tanpa source code?**
A: ✅ Ya, cukup bagikan file `.class` (atau `.jar` yang berisi `.class`)

**Q: Apakah .class aman dari reverse engineering?**
A: ⚠️ Tidak sepenuhnya. Tools seperti `javap` atau decompiler bisa mengubah `.class` kembali (tapi tidak 100% sama)

**Q: Kenapa ukuran .class lebih besar?**
A: Karena berisi metadata tambahan, constant pool, debug info, dll.

**Q: Perlu .java dan .class di-commit ke Git?**
A: ✅ `.java` → commit, ❌ `.class` → jangan (tambahkan ke `.gitignore`)

---

## 🎓 Kesimpulan

- **`.java`** = Yang kita tulis (source code)
- **`.class`** = Yang komputer jalankan (bytecode)
- **`javac`** = Mengubah `.java` → `.class`
- **`java`** = Menjalankan `.class` dengan JVM

**Workflow normal:**
```
Edit .java → Save → javac → .class dibuat → java → Program berjalan
```
