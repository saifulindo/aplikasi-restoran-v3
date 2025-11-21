package aplikasirestoran;

public class Diskon extends MenuItem {
    private double besarDiskon; // Cth: 10000 (Potongan harga langsung)

    public Diskon(String nama, double besarDiskon) {
        // Harga diskon diset 0 karena ini adalah pengurang, bukan harga jual
        super(nama, 0, "Diskon"); 
        this.besarDiskon = besarDiskon;
    }

    public double getBesarDiskon() {
        return besarDiskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("PROMO: " + getNama() + " - Potongan Rp " + besarDiskon);
    }
}