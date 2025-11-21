package aplikasirestoran;

public class Makanan extends MenuItem {
    private String jenisMakanan; // Cth: Gorengan, Kuah, Bakaran

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        System.out.println("MAKANAN: " + getNama() + " (" + jenisMakanan + ") - Rp " + getHarga());
    }
}