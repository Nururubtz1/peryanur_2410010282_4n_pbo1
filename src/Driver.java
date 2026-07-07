package UAS_pbo1;

public class Driver extends Pesanan {
    private String jenisKendaraan; // Mobil atau Motor

    public Driver(String idPesanan, String namaPelanggan, double jarak, String jenisKendaraan) {
        super(idPesanan, namaPelanggan, jarak); // Memanggil constructor induk
        this.jenisKendaraan = jenisKendaraan;
    }

    // Polymorphism: Override kalkulasi tarif berdasarkan jenis kendaraan
    @Override
    public double hitungTarif() {
        double tarifPerKm = jenisKendaraan.equalsIgnoreCase("Mobil") ? 5000 : 2500;
        return getJarak() * tarifPerKm;
    }

    @Override
    public String keBaris() {
        return "DRIVER;" + super.keBaris() + ";" + jenisKendaraan;
    }

    @Override
    public String info() {
        return super.info() + " | Jenis: " + jenisKendaraan + " | Total Tarif: Rp" + hitungTarif();
    }
}