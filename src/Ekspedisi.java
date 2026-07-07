package UAS_pbo1;

public class Ekspedisi extends Pesanan {
    private double beratBarang; // dalam Kg

    public Ekspedisi(String idPesanan, String namaPelanggan, double jarak, double beratBarang) {
        super(idPesanan, namaPelanggan, jarak);
        this.beratBarang = beratBarang;
    }

    // Polymorphism: Tarif berdasarkan Jarak + Bobot Barang
    @Override
    public double hitungTarif() {
        double tarifJarak = getJarak() * 3000;
        double tarifBerat = beratBarang * 2000;
        return tarifJarak + tarifBerat;
    }

    @Override
    public String keBaris() {
        return "EKSPEDISI;" + super.keBaris() + ";" + beratBarang;
    }

    @Override
    public String info() {
        return super.info() + " | Berat: " + beratBarang + " Kg | Total Tarif: Rp" + hitungTarif();
    }
}