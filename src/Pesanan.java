package UAS_pbo1;

public class Pesanan {
    // Encapsulation: Atribut diset private
    private String idPesanan;
    private String namaPelanggan;
    private double jarak; // dalam KM

    // Constructor
    public Pesanan(String idPesanan, String namaPelanggan, double jarak) {
        this.idPesanan = idPesanan;
        this.namaPelanggan = namaPelanggan;
        this.jarak = jarak;
    }

    // Accessor (Getter) & Mutator (Setter)
    public String getIdPesanan() { return idPesanan; }
    public void setIdPesanan(String idPesanan) { this.idPesanan = idPesanan; }

    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }

    public double getJarak() { return jarak; }
    public void setJarak(double jarak) { this.jarak = jarak; }

    // Method yang akan di-override (Polymorphism)
    public double hitungTarif() {
        return 0.0;
    }

    public String keBaris() {
        return idPesanan + ";" + namaPelanggan + ";" + jarak;
    }

    public String info() {
        return "ID: " + idPesanan + " | Pelanggan: " + namaPelanggan + " | Jarak: " + jarak + " KM";
    }
}