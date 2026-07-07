// Nama : PERYANUR
// NPM  : 2410010282
package UAS_pbo1;

import java.io.*;
import java.util.ArrayList;

public class MainUAS {
    public static void main(String[] args) {
        // 1. Array Standar Berukuran Tetap (Zonasi Wilayah)
        String[] zonaLayanan = {"Banjarmasin Utara", "Banjarmasin Tengah", "Handil Bakti"};
        System.out.println("=== ZONA OPERASIONAL AKTIF ===");
        for (String zona : zonaLayanan) {
            System.out.println("- " + zona);
        }
        System.out.println("==============================\n");

        // 2. ArrayList untuk menampung Polimorfisme Objek
        ArrayList<Pesanan> daftarPesanan = new ArrayList<>();

        // Memasukkan minimal 5 data simulasi awal
        daftarPesanan.add(new Driver("REQ001", "Ahmad", 12.5, "Mobil"));
        daftarPesanan.add(new Driver("REQ002", "Siti", 4.2, "Motor"));
        daftarPesanan.add(new Ekspedisi("REQ003", "Toko Berkah", 25.0, 10.5));
        daftarPesanan.add(new Driver("REQ004", "Rian", 8.0, "Motor"));
        daftarPesanan.add(new Ekspedisi("REQ005", "Budi", 3.0, 50.0));

        // 3. IO Sederhana: Menyimpan ke berkas teks
        String namaFile = "riwayat_transaksi.txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            for (Pesanan p : daftarPesanan) {
                writer.println(p.keBaris());
            }
            System.out.println("[IO SUKSES] 5 Data awal berhasil dicadangkan ke " + namaFile + "\n");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan IO: " + e.getMessage());
        }

        // 4. Membuka Objek Pengelola Baru / Simulasi Muat Ulang Berkas ke Object Baru
        System.out.println("=== MEMUAT DATA DARI BERKAS KE OBJEK BARU ===");
        ArrayList<Pesanan> dataMuatanBaru = new ArrayList<>();
        
        // 5. Error Handling & File Reading Validation
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                String[] token = baris.split(";");
                // Seleksi Struktur Teks berkas
                if (token[0].equals("DRIVER")) {
                    dataMuatanBaru.add(new Driver(token[1], token[2], Double.parseDouble(token[3]), token[4]));
                } else if (token[0].equals("EKSPEDISI")) {
                    dataMuatanBaru.add(new Ekspedisi(token[1], token[2], Double.parseDouble(token[3]), Double.parseDouble(token[4])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error saat membaca berkas: " + e.getMessage());
        }

        // 6. Perulangan & Perhitungan Total Pendapatan Aplikasi
        double totalOmset = 0;
        for (Pesanan p : dataMuatanBaru) {
            System.out.println(p.info());
            totalOmset += p.hitungTarif();
        }
        
        System.out.println("\n=============================================");
        System.out.println("TOTAL PENDAPATAN DISPATCH SYSTEM: Rp" + totalOmset);
        System.out.println("=============================================");
    }
}