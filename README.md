# UAS_PBO1

# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi pengolahan data layanan logistik dan driver perjalanan (berbasis sistem *dispatch* ala *ride-sharing*) menggunakan bahasa pemrograman Java, yang dibuat sebagai Ujian Akhir Semester (UAS) mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini dirancang untuk mengelola data pesanan perjalanan (Driver) dan ekspedisi pengiriman barang (Ekspedisi) menggunakan struktur data dinamis berupa `ArrayList`. Program ini juga mengimplementasikan teknik Input/Output (IO) sederhana untuk mencadangkan dan memuat kembali seluruh data transaksi ke dalam berkas teks luar (`riwayat_transaksi.txt`).

Program ini mengimplementasikan seluruh 14 konsep esensial dalam pemrograman berorientasi objek (OOP) secara lengkap.

---

## Struktur & Penjelasan Kode

Berikut adalah implementasi kode program yang sesuai dengan 14 kriteria penilaian materi Pemrograman Berbasis Objek 1:

### 1. Class

`Class` adalah cetak biru atau *blueprint* dari objek. Pada proyek ini, terdapat 4 *class* utama yaitu `Pesanan`, `Driver`, `Ekspedisi`, dan `MainUAS`.

```java
public class Pesanan { ... }
public class Driver extends Pesanan { ... }
public class Ekspedisi extends Pesanan { ... }
public class MainUAS { ... }
```

### 2. Object

Object adalah instansiasi nyata dari sebuah class.

```java
daftarPesanan.add(new Driver("REQ001", "Ahmad", 12.5, "Mobil"));
```

### 3. Atribut

Atribut adalah variabel global yang melekat di dalam sebuah class.

```java
private String idPesanan;
private String namaPelanggan;
private double jarak;
```

### 4. Constructor

Constructor adalah method khusus yang dijalankan pertama kali saat objek dibuat untuk menginisialisasi atribut.

```java
public Pesanan(String idPesanan, String namaPelanggan, double jarak) {
    this.idPesanan = idPesanan;
    this.namaPelanggan = namaPelanggan;
    this.jarak = jarak;
}
```

### 5. Mutator (Setter)

Digunakan untuk mengubah atau memperbarui nilai dari suatu atribut.

```java
public void setNamaPelanggan(String namaPelanggan) {
    this.namaPelanggan = namaPelanggan;
}
```

### 6. Accessor (Getter)

Digunakan untuk membaca atau mengambil nilai dari suatu atribut.

```java
public String getIdPesanan() {
    return idPesanan;
}
```

### 7. Encapsulation

Konsep pembungkusan data dengan menyembunyikan atribut menggunakan hak akses `private`, sehingga hanya bisa diubah/diakses melalui getter dan setter.

```java
private String idPesanan;
private String namaPelanggan;
private double jarak;
```

### 8. Inheritance (Pewarisan)

Konsep di mana sebuah subclass (anak) mewarisi properti dan method dari superclass (induk) menggunakan kata kunci `extends`.

```java
public class Driver extends Pesanan {
    ...
}
```

### 9. Polymorphism (Overriding)

Kemampuan method dengan nama yang sama untuk mengeksekusi perilaku berbeda melalui mekanisme *Method Overriding* di class anak.

```java
@Override
public double hitungTarif() {
    double tarifPerKm = jenisKendaraan.equalsIgnoreCase("Mobil") ? 5000 : 2500;
    return getJarak() * tarifPerKm;
}
```

### 10. Seleksi

Pernyataan kontrol keputusan berbasis kondisi, seperti penggunaan `if-else` untuk memilah jenis data dari berkas teks.

```java
if (token[0].equals("DRIVER")) {
    dataMuatanBaru.add(new Driver(token[1], token[2], Double.parseDouble(token[3]), token[4]));
} else if (token[0].equals("EKSPEDISI")) {
    dataMuatanBaru.add(new Ekspedisi(token[1], token[2], Double.parseDouble(token[3]), Double.parseDouble(token[4])));
}
```

### 11. Perulangan

Pernyataan kontrol eksekusi blok kode secara berulang, contohnya menggunakan `for-loop` untuk menampilkan zona operasional.

```java
for (String zona : zonaLayanan) {
    System.out.println("- " + zona);
}
```

### 12. Input Output (IO) Sederhana

Mekanisme membaca dan menulis data ke dalam media luar (berkas teks `riwayat_transaksi.txt`) memakai `PrintWriter` dan `BufferedReader`.

```java
try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
    for (Pesanan p : daftarPesanan) {
        writer.println(p.keBaris());
    }
}
```

### 13. Array & ArrayList

Struktur data untuk menampung sekumpulan data/objek, baik array ukuran tetap maupun dinamis (`ArrayList`).

```java
String[] zonaLayanan = {"Banjarmasin Utara", "Banjarmasin Tengah", "Handil Bakti"};
ArrayList<Pesanan> daftarPesanan = new ArrayList<>();
```

### 14. Error Handling

Mekanisme pengamanan eksekusi program untuk mencegah *crash/runtime error* memakai blok `try-catch`.

```java
} catch (IOException | NumberFormatException e) {
    System.out.println("Error saat membaca berkas: " + e.getMessage());
}
```

## Usulan Nilai

| No | Materi | Bobot Nilai | Skor Saya |
|----|--------|-------------|------------|
| 1 | Class   | 5           | 4          |
| 2 | Object  | 5           | 4          |
| 3 | Atribut | 5           | 4          |
| 4 | Constructor | 5       | 4          |
| 5 | Mutator | 5           | 4          |
| 6 | Accessor | 5          | 4          |
| 7 | Encapsulation | 5     | 4          |
| 8 | Inheritance | 5       | 4          |
| 9 | Polymorphism | 10     | 8         |
| 10 | Seleksi | 5          | 4          |
| 11 | Perulangan | 5       | 4          |
| 12 | IO Sederhana | 10    | 8         |
| 13 | Array | 15           | 11         |
| 14 | Error Handling | 15  | 11         |
| **TOTAL** | | **100**     | **78**    |

## Pembuat

**Nama:** Peryanur

**NPM:** 2410010282

**Kelas:** 4N

**Mata Kuliah:** Pemrograman Berbasis Objek 1
