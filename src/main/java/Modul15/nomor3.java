/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
//class nomor3 terletak di package Modul15
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class nomor3 {//Awal dari class nomor3
    public static void main(String[] args) {
       int N,hasil;
       //deklarasi variabel bilangan bulat untuk N dan hasil
       int N1 = 1,N2 = 1;
       //deklarasi variabel bilangan bulat dengan inisialisasi nilai 1 untuk N1 dan N2
       Scanner input = new Scanner(System.in);
       //untuk membaca input dari pengguna
       do {
       //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
           System.out.print("Masukkan jumlah suku fibonacci : " );
           //meminta pengguna memasukkan jumlah suku fibonacci
           N = input.nextInt();
           //jumlah yang dimasukkan akan disimpan ke variabel N
           if (N <= 0)
            //jika N lebih kecil atau sama dengan 0 maka,
               System.out.println("Masukkan suku lebih dari 0!");
               //perintah ini akan menampilkan masukkan suku lebih dari 0!
       }while (N <= 0);
       //perulangan dilakukan selama n kurang dari atau sama dengan 0, berhenti jika N lebih besar dari 0
       
        for (int i = 1; i <= N; i++) {
        //perulangan akan dilakukan selama i kurang dari atau sama dengan N, lalu menambah nilai i pada setiap perulangan
            System.out.print(N1+", ");
            //perintah ini akan menampilkan deret fibbonacci dengan menampilkan variabel N1 diikuti tanda koma dan spasi (", ")sebagai pemisah
            hasil = N1 + N2;
            //mencari angka Fibonacci berikutnya dengan cara menjumlahkan dua angka sebelumnya (N1 dan N2), lalu hasilnya disimpan ke dalam variabel hasil
            N1 = N2;
            N2 = hasil;
            //proses pergeseran nilai, yang dimana nilai N2 dipindahkan ke N1, dan 
            //nilai hasil yang baru saja dihitung dipindah ke N2, agar pada perulangan selanjutnya penjumlahannya bergeser ke angka yang baru. 
        }  
    }
    
}//Akhir dari class nomor3
