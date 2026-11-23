/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
//class nomor2 terletak di package Modul16
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class nomor2 { //Awal dari class nomor2
    public static void main(String[] args) {
        int N ,data;
        //deklarasi variabel bilangan bulat untuk N dan data
        int c1 = 0,c2 = 0,c3 = 0,c4 = 0,c5 = 0;
        //deklarasi variabel bilangan bulat dengan inisialisasi nilai 0 untuk c1 hingga c5
        String diagram = "*";
        //deklarasi karakter unicode lebih dari satu untuk diagram dengan inisialisasi *
              
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        do{
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan jumlah data penduduk :");
        //meminta pengguna memasukkan jumlah data penduduk
        N = input.nextInt();
        //jumlah yang dimasukkan akan disimpan di variabel N
            if (N <= 0)
            //jika N kurang dari atau sama dengan 0 maka,
                System.out.println("Masukkan data lebih dari 0");
                //perintah ini akan menampilkan masukkan suku lebih dari 0!
        }while (N <= 0);
        //perulangan dilakukan selama N kurang dari atau sama dengan 0, berhenti jika N lebih besar dari 0
        for (int j = 1; j <= N; j++) {
        //perulangan akan dilakukan selama j kurang dari atau sama dengan N, lalu menambah nilai j pada setiap perulangan
           do{
           //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
           System.out.print("Masukkan data usia ke "+j+" (0-100) : ");
           //meminta pengguna memasukkan data usia sebanyak N(banyaknya data yang ingin di proses)
           data = input.nextInt();
           //data yang dimasukkan akan disimpan di variabel usia
                if (data < 0 || data > 100)
                //jika usia kurang dari 0 atau usia lebih besar dari 100 maka,
                    System.out.println("Masukkan data usia dari 0-100!");
                    //perintah ini akan menampilkan masukan data usia dari 0-100
            }while (data < 0 || data > 100);
            //perulangan diulang selama usia kurang dari 0 atau usia lebih dari 100, 
            //berhenti jika usia lebih besar dari atau sama dengan 0 
            //atau usia lebih kecil dari atau sama dengan 100
            if (data >=0 && data <=20) {
            //jika data lebih besar atau sama dengan 0 dan data lebih kecil atau sama dengan 20 maka,
                c1++;
                //increment atau penambahan pada variabel c1
            }else if (data >= 21&& data <= 40){
            //jika data lebih besar atau sama dengan 21 dan data lebih kecil atau sama dengan 40 maka,
                c2++;
                //increment atau penambahan pada variabel c2
            }else if (data >= 41 && data <= 60){
            //jika data lebih besar atau sama dengan 41 dan data lebih kecil atau sama dengan 60 maka,
                c3++;
                //increment atau penambahan pada variabel c3
            }else if (data >= 61 && data <= 80){
            //jika data lebih besar atau sama dengan 61 dan data lebih kecil atau sama dengan 80 maka,
                c4++;
                //increment atau penambahan pada variabel c4
            }else if (data >= 81 && data <= 100){
            //jika data lebih besar atau sama dengan 81 dan data lebih kecil atau sama dengan 100 maka,
                c5++;
                //increment atau penambahan pada variabel c5
            }
        }
        System.out.println();
        //untuk menampilkan membuat baris baru sebagai pemisah
        System.out.println("0-20    : "+(diagram.repeat(c1)));
        //perintah ini untuk menampilkan diagram dari umur 0 hingga 20,
        //dan menampilkan variabel diagram yang ulang sebanyak nilai variabel c1
        System.out.println("21-40   : "+(diagram.repeat(c2)));
        //perintah ini untuk menampilkan diagram dari umur 21 hingga 40,
        //dan menampilkan variabel diagram yang ulang sebanyak nilai variabel c2
        System.out.println("41-60   : "+(diagram.repeat(c3)));
        //perintah ini untuk menampilkan diagram dari umur 41 hingga 60,
        //dan menampilkan variabel diagram yang ulang sebanyak nilai variabel c3
        System.out.println("61-80   : "+(diagram.repeat(c4)));
        //perintah ini untuk menampilkan diagram dari umur 61 hingga 80,
        //dan menampilkan variabel diagram yang ulang sebanyak nilai variabel c4
        System.out.println("81-100  : "+(diagram.repeat(c5)));
        //perintah ini untuk menampilkan diagram dari umur 81 hingga 100,
        //dan menampilkan variabel diagram yang ulang sebanyak nilai variabel c5
    }
} //Akhir dari class nomor2