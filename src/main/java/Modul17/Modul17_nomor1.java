 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17;
//class Modul17_nomor1 terletak di package Modul17
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class Modul17_nomor1 {//Awal dari class Modul17_nomor1
    public static void main(String[] args) {
    long C, N;
    //deklarasi variabel bilangat bulat bertipe long untuk C dan N
    long r = 1;
    //deklarasi variabel bilangat bulat bertipe long dengan inisialisasi nilai 1 untuk r
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Masukkan banyak total objek : ");
        //meminta pengguna memasukkan banyak total objek
        N = input.nextLong();
        //banyak total objek akan disimpan di variabel N
        do {
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
            System.out.print("Masukkan jumlah objekl yang dipilih : ");
            //meminta pengguna memasukkan jumlah objek yang dipilih
            r = input.nextLong();
            //jumlah objek akan disimpan di variabel r
            if (r >= N)
            //jika r lebih besar dari atau sama dengan N maka,
                System.out.println("jumlah r harus kurang dari N");
                //perintah ini akan menampilkan jumlah r harus kurang dari N
        }while(r >= N);
        //perulangan diulang selama r lebih besar dari atau sama dengan n, berhenti jika r kurang dari n 
        C = faktorial(N) /(faktorial(N-r) * faktorial(r));
        /* Menghitung kombinasi dari N dan r yang dimasukkan dengan memanggil method faktorial,
         * kemudian hasil perhitungannya disimpan ke dalam variabel C
         */
        System.out.println("Jumlah faktorial dari banyak objek "+N+", elemen yang diambil dari "+r+" elemen adalah "+C);
        /*perintah ini akan menampilkan Jumlah faktorial dari banyak objek (menampilkan variabel N), 
         *elemen yang di ambil (menampilkan variabel r) dari elemen adalah (menampilkan variabel C)
        */
    }
   
    static long faktorial(long f) {
    //deklarasi method faktorial dengan parameter f dan nilai kembalian bertipe long
        long hasFak = 1;
        //deklarasi variabel bilangat bulat bertipe long dengan inisialisasi nilai 1 untuk hasFak
        if (f==0){ 
        //jika f sama dengan 0 maka,
        return 1;
        //method akan mengembailkan nilai 1 (0! = 1)
        } else {
        //jika f tidak sama dengan 0 maka,
            for (int i = 1; i <= f; i++) {
            //perulangan akan dilakukan selama i kurang dari atau sama dengan f, lalu menambah nilai i pada setiap perulangan
                hasFak = hasFak * i;
                //Mengkalikan nilai hasFak sebelumnya dengan nilai i pada setiap iterasi
            }
        return hasFak;
        //method akan mengembalikan nilai akhir hasil perhitungan faktorial (hasFak) ke pemanggil method
        }
    }
}//Akhir dari class Modul17_nomor1
