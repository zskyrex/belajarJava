/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
//class kualitasMangga terletak di package Modul14
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class kualitasMangga { //Awal dari class kualitasMangga
    public static void main(String[] args) {
        int N;
        //deklarasi variabel bilangan bulat untuk N;
        int i = 1,biasa = 0, bagus = 0, unggul = 0, mangga = 0;
        //deklarasi variabel bilangan bulat untuk i = 1 dan 
        //inisialisasi nilai 0 untuk biasa,bagus,unggul,mangga
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        while (true){
        //perulangan tak hingga untuk memvalidasi input N, berhenti lewat break jika N valid.
        System.out.print("Banyak mangga yang ingin diproses : ");
        //meminta pengguna memasukkan banyak mangga yang ingin diproses
        N = input.nextInt();
        //banyak mangga yang ingin di proses akan disimpan di variabel N
        if (N > 0) break;
        //jika N lebih besar dari 0,keluar dari perulangan
            System.out.println("Data yang anda masukkan harus lebih besar dari nol!");
            //perintah ini akan menampilkan pesan agar pengguna memasukkan angka yang valid
        }
        while (i <= N) {
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
        do{
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
            System.out.print("Masukkan berat mangga ke "+i+" : ");
            //meminta pengguna memasukkan berat mangga sebanyak N(banyaknya data)
            mangga = input.nextInt();
            //data yang dimasukkan akan disimpan di variabel mangga
        }while (mangga <= 0);
        //perulangan diulang selama mangga kurang dari atau sama dengan 0, berhenti jika mangga lebih besar dari 0
        
        if (mangga < 500){
        //jika mangga lebih kecil dari 500 maka,
                biasa++;
                //increment atau penambahan pada variabel biasa
            }else if (mangga >= 500 && mangga < 750) {
                 //jika mangga lebih besar atau sama dengan 500 DAN mangga lebih kecil dari 750 maka,
                bagus++;
                //increment atau penambahan pada variabel bagus
            } else {
                //jika mangga lebih besar atau sama dengan 750 maka,
                unggul++;
                //increment atau penambahan pada variabel unggul
            }
            i++;
            /*increment atau penambahan pada variabel i agar program
             *dapat berhenti ketika telah mencapai iterasi N(banyak data yang dimasukkan) 
             */
        }
        System.out.println("");
        //untuk menampilkan baris kosong sebagai pemisah 
        System.out.println("MANGGA BIASA BERAT KURANG DARI 500 GRAM");
        System.out.println("MANGGA BAGUS BERAT LEBIH BESAR ATAU SAMA DENGAN 500 GRAM TETAPI KURANG  DARI 750 GRAM");
        System.out.println("MANGGA UNGGUL BERAT LEBIH DARI ATAU SAMA DENGAN 750 GRAM");
        //perintah ini akan menampilakan ketentuan berat mangga biasa,bagus, dan unggul
        System.out.println("");
        //untuk menampilkan baris kosong sebagai pemisah 
        System.out.println("Jumlah mangga biasa : "+biasa);
        //perintah ini akan menampilkan jumlah mangga biasa dengan menampilkan nilai dari variabel biasa
        System.out.println("Jumlah mangga bagus : "+bagus);
        //perintah ini akan menampilkan jumlah mangga bagus dengan menampilkan nilai dari variabel bagus
        System.out.println("Jumlah mangga unggul: "+unggul);
        //perintah ini akan menampilkan jumlah mangga unggul dengan menampilkan nilai dari variabel unggul
    }
}//Akhir dari class kualitasMangga
