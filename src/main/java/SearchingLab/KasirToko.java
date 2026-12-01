/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SearchingLab;
import java.util.Scanner;

public class KasirToko {
    // Deklarasi Scanner sebagai static agar bisa dipakai di semua method
    static Scanner input = new Scanner(System.in);
    static int totalBelanja = 0;

    public static void main(String[] args) {
        int pilihan;

        // Perulangan do-while agar menu terus muncul sampai user memilih keluar
        do {
            System.out.println("\n=== KASIR TOKO TAS & SEPATU ===");
            System.out.println("1. Beli Tas");
            System.out.println("2. Beli Sepatu");
            System.out.println("3. Lihat Total & Bayar");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    menuTas(); // Pindah ke method menuTas
                    break;     // Setelah selesai, keluar dari switch lalu ulangi loop
                case 2:
                    menuSepatu();
                    break;
                case 3:
                    pembayaran();
                    break;
                case 0:
                    System.out.println("Terima kasih telah berbelanja!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        } while (pilihan != 0); // Program terus berulang selama pilihan bukan 0
    }

    static void menuTas() {
        System.out.println("\n--- Kategori Tas ---");
        System.out.println("1. Ransel (Rp 250.000)");
        System.out.println("2. Sling Bag (Rp 150.000)");
        System.out.print("Pilih tas (0 untuk batal): ");
        int pilihTas = input.nextInt();

        if (pilihTas == 1) {
            totalBelanja += 250000;
            System.out.println("Ransel ditambahkan ke keranjang.");
        } else if (pilihTas == 2) {
            totalBelanja += 150000;
            System.out.println("Sling Bag ditambahkan ke keranjang.");
        }
        // Tidak perlu panggil main(), method berakhir di sini dan otomatis kembali ke switch-case
    }

    static void menuSepatu() {
        System.out.println("\n--- Kategori Sepatu ---");
        System.out.println("1. Sneakers (Rp 400.000)");
        System.out.println("2. Pantofel (Rp 350.000)");
        System.out.print("Pilih sepatu (0 untuk batal): ");
        int pilihSepatu = input.nextInt();

        if (pilihSepatu == 1) {
            totalBelanja += 400000;
            System.out.println("Sneakers ditambahkan ke keranjang.");
        } else if (pilihSepatu == 2) {
            totalBelanja += 350000;
            System.out.println("Pantofel ditambahkan ke keranjang.");
        }
    }

    static void pembayaran() {
        System.out.println("\n--- Pembayaran ---");
        System.out.println("Total yang harus dibayar: Rp " + totalBelanja);
        System.out.print("Masukkan uang tunai: Rp ");
        int bayar = input.nextInt();

        if (bayar >= totalBelanja) {
            System.out.println("Kembalian: Rp " + (bayar - totalBelanja));
            totalBelanja = 0; // Reset keranjang setelah lunas
        } else {
            System.out.println("Uang tidak cukup!");
        }
    }
}