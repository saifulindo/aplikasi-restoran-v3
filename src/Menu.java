package aplikasirestoran;

import java.util.ArrayList;
import java.io.*; // Untuk operasi File I/O

public class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    // Operasi File I/O: Menyimpan Menu ke file teks
    public void simpanMenuKeFile(String namaFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                if (item instanceof Makanan) {
                    writer.println("Makanan;" + item.getNama() + ";" + item.getHarga() + ";" + ((Makanan) item).getJenisMakanan());
                } else if (item instanceof Minuman) {
                    writer.println("Minuman;" + item.getNama() + ";" + item.getHarga() + ";" + ((Minuman) item).getJenisMinuman());
                } else if (item instanceof Diskon) {
                    writer.println("Diskon;" + item.getNama() + ";" + ((Diskon) item).getBesarDiskon() + ";Promo");
                }
            }
            System.out.println("Data menu berhasil disimpan ke " + namaFile);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    // Operasi File I/O: Memuat Menu dari file teks
    public void muatMenuDariFile(String namaFile) {
        File file = new File(namaFile);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            daftarMenu.clear(); // Bersihkan menu lama
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data[0].equals("Makanan")) {
                    daftarMenu.add(new Makanan(data[1], Double.parseDouble(data[2]), data[3]));
                } else if (data[0].equals("Minuman")) {
                    daftarMenu.add(new Minuman(data[1], Double.parseDouble(data[2]), data[3]));
                } else if (data[0].equals("Diskon")) {
                    daftarMenu.add(new Diskon(data[1], Double.parseDouble(data[2])));
                }
            }
            System.out.println("Data menu berhasil dimuat dari " + namaFile);
        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }
}