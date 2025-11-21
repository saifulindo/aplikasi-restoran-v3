package aplikasirestoran;

import java.util.Scanner;
import java.util.InputMismatchException;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class RestoranMain {
    static Scanner scanner = new Scanner(System.in);
    static Menu menuRestoran = new Menu();
    static Pesanan pesananPelanggan = new Pesanan();
    
    public static void main(String[] args) {
        // 1. Muat data dari file saat aplikasi mulai
        menuRestoran.muatMenuDariFile("data_menu.txt");

        // Jika menu kosong (pertama kali run), isi default
        if (menuRestoran.getDaftarMenu().isEmpty()) {
            inisialisasiMenuDefault();
        }

        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\n=== SISTEM MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Menu (Makanan/Minuman/Diskon)");
            System.out.println("2. Tampilkan Daftar Menu");
            System.out.println("3. Buat Pesanan Pelanggan");
            System.out.println("4. Cetak Struk & Keluar");
            System.out.println("5. Simpan & Keluar Aplikasi");
            
            int pilihan = ambilInputAngka("Pilihan Anda: ", 1, 5);

            switch (pilihan) {
                case 1:
                    tambahItemMenu();
                    break;
                case 2:
                    tampilkanMenu();
                    break;
                case 3:
                    buatPesanan();
                    break;
                case 4:
                    pesananPelanggan.cetakStruk();
                    // Reset pesanan untuk pelanggan berikutnya
                    pesananPelanggan = new Pesanan(); 
                    break;
                case 5:
                    menuRestoran.simpanMenuKeFile("data_menu.txt");
                    lanjut = false;
                    System.out.println("Terima kasih.");
                    break;
            }
        }
    }

    public static void tampilkanMenu() {
        System.out.println("\n--- DAFTAR MENU ---");
        int i = 1;
        for (MenuItem item : menuRestoran.getDaftarMenu()) {
            System.out.print(i + ". ");
            // Polymorphism: metode tampilMenu() menyesuaikan tipe objeknya
            item.tampilMenu(); 
            i++;
        }
    }

    public static void tambahItemMenu() {
        System.out.println("\nPilih Tipe Item:");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon (Promo)");
        int tipe = ambilInputAngka("Pilihan: ", 1, 3);

        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();

        if (tipe == 1) {
            double harga = ambilInputDouble("Harga: ");
            System.out.print("Jenis Makanan (cth: Gorengan/Kuah): ");
            String jenis = scanner.nextLine();
            menuRestoran.tambahItem(new Makanan(nama, harga, jenis));
        } else if (tipe == 2) {
            double harga = ambilInputDouble("Harga: ");
            System.out.print("Jenis Minuman (cth: Dingin/Panas): ");
            String jenis = scanner.nextLine();
            menuRestoran.tambahItem(new Minuman(nama, harga, jenis));
        } else {
            double potongan = ambilInputDouble("Besar Potongan Harga: ");
            menuRestoran.tambahItem(new Diskon(nama, potongan));
        }
        System.out.println("Item berhasil ditambahkan!");
    }

    public static void buatPesanan() {
        tampilkanMenu();
        System.out.println("\n--- INPUT PESANAN ---");
        while (true) {
            int index = ambilInputAngka("Masukkan nomor menu (0 untuk selesai): ", 0, menuRestoran.getDaftarMenu().size());
            if (index == 0) break;

            // Exception Handling manual (logic check)
            try {
                MenuItem itemDipilih = menuRestoran.getDaftarMenu().get(index - 1);
                pesananPelanggan.tambahPesanan(itemDipilih);
                System.out.println(itemDipilih.getNama() + " ditambahkan ke pesanan.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Menu tidak ditemukan!");
            }
        }
    }

    public static void inisialisasiMenuDefault() {
        menuRestoran.tambahItem(new Makanan("Nasi Goreng", 25000, "Gorengan"));
        menuRestoran.tambahItem(new Minuman("Es Teh", 5000, "Dingin"));
        menuRestoran.tambahItem(new Diskon("Promo Merdeka", 2000));
    }

    public static int ambilInputAngka(String prompt, int min, int max) {
        int input;
        while (true) {
            System.out.print(prompt);
            try {
                input = Integer.parseInt(scanner.nextLine());
                if (input >= min && input <= max) return input;
                else System.out.println("Angka di luar jangkauan.");
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka.");
            }
        }
    }

    public static double ambilInputDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka desimal.");
            }
        }
    }
}
