package aplikasirestoran;

/**
 * Kelas Abstrak MenuItem
 * Ini adalah dasar (parent) untuk Makanan, Minuman, dan Diskon.
 * Menerapkan konsep Abstraksi dan Enkapsulasi.
 */
public abstract class MenuItem {
    // Enkapsulasi: atribut private
    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter dan Setter (Encapsulation)
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    // Metode abstrak yang harus diimplementasikan oleh child class
    public abstract void tampilMenu();
}