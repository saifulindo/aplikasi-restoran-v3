package aplikasirestoran;

import java.util.ArrayList;
import java.io.*;

public class Pesanan {
    private ArrayList<MenuItem> daftarPesanan;

    public Pesanan() {
        daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
    }

    public ArrayList<MenuItem> getDaftarPesanan() {
        return daftarPesanan;
    }

    // Method helper untuk menghitung subtotal item saja (tanpa pajak/service)
    public double hitungSubtotal() {
        double subtotal = 0;
        for (MenuItem item : daftarPesanan) {
            if (!(item instanceof Diskon)) {
                subtotal += item.getHarga();
            }
        }
        return subtotal;
    }
    
    // Method helper untuk menghitung total diskon
    public double hitungTotalDiskon() {
        double diskon = 0;
        for (MenuItem item : daftarPesanan) {
            if (item instanceof Diskon) {
                diskon += ((Diskon) item).getBesarDiskon();
            }
        }
        return diskon;
    }

    public double hitungTotal() {
        double subtotal = hitungSubtotal();
        double totalDiskon = hitungTotalDiskon();
        
        // Penerapan pajak dan service sesuai soal
        double pajak = subtotal * 0.10;
        double service = 20000;
        
        // Jika tidak ada pesanan makanan/minuman, service charge 0
        if(subtotal == 0) service = 0;

        return (subtotal + pajak + service) - totalDiskon;
    }

    public void cetakStruk() {
        StringBuilder struk = new StringBuilder();
        struk.append("\n=== STRUK PEMBAYARAN ===\n");
        
        // Tampilkan item
        for (MenuItem item : daftarPesanan) {
            if (item instanceof Diskon) {
                struk.append(item.getNama()).append(" : -Rp ").append(((Diskon) item).getBesarDiskon()).append("\n");
            } else {
                struk.append(item.getNama()).append(" : Rp ").append(item.getHarga()).append("\n");
            }
        }
        
        // Hitung komponen biaya untuk ditampilkan
        double subtotal = hitungSubtotal();
        double pajak = subtotal * 0.10;
        double service = (subtotal > 0) ? 20000 : 0;
        double totalDiskon = hitungTotalDiskon();
        double totalAkhir = hitungTotal();

        struk.append("------------------------\n");
        struk.append("Subtotal Item: \tRp ").append(subtotal).append("\n");
        struk.append("Pajak (10%): \tRp ").append(pajak).append("\n");
        struk.append("Biaya Layanan: \tRp ").append(service).append("\n");
        struk.append("Total Diskon: \t-Rp ").append(totalDiskon).append("\n");
        struk.append("------------------------\n");
        struk.append("TOTAL BAYAR: \tRp ").append(totalAkhir).append("\n");
        struk.append("========================\n");

        System.out.println(struk.toString());
        
        // Simpan struk ke file (I/O)
        try (PrintWriter writer = new PrintWriter(new FileWriter("struk_pembayaran.txt"))) {
            writer.println(struk.toString());
            System.out.println("(Struk telah disimpan ke struk_pembayaran.txt)");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk.");
        }
    }
}