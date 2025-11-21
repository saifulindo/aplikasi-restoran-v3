package aplikasirestoran;

public class Minuman extends MenuItem {
    private String jenisMinuman; // Cth: Dingin, Panas

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("MINUMAN: " + getNama() + " (" + jenisMinuman + ") - Rp " + getHarga());
    }
}