/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
//class nomor 4 terletak di package Modul16
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
// @author Richard Fernando 265314027
public class nomor4 { //Awal dari class nomor4
    public static void main(String[] args) {
        int menu;
        //deklarasi variabel bilangan bulat untuk menu
        int c1 = 0, c2 = 0, c3 = 0, c4 = 0, c5 = 0, usia = 0, N = 0;
        //deklarasi variabel bilangan bulat dengan inisialisai nilai 0 untuk
        //c1-c5,usia,dan N
        double rataRata, varians, deviasi;
        //deklarasi bilangan real untuk rataRata, varians, dan deviasi
        double jumlah = 0, jumlahKuadrat = 0;
        //deklarasi bilangan real dengan inisialiasi nilai 0 untu jumlah
        //dan jumlah kuadrat
        String diagram = "*";
        //deklarasi karakter uinicode lebih dari satu untuk diagram dengan inisialisasi *
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        do {
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
            System.out.println("1. Memasukkan data usia");
            System.out.println("2. Rata-rata");
            System.out.println("3. Deviasi Standar");
            System.out.println("4. Diagram batang");
            System.out.println("5. Keluar");
            //perintah di atas ini menampilkan daftar menu
            System.out.print("MENU  Ke : ");
            //meminta pengguna memasukkan menu dalam angka
            menu = input.nextInt();
            //angka yang dimasukkan akan disimpan di variabel menu
        switch (menu){
        //Memulai pemeriksaan nilai dari variabel "menu"
            case 1 : c1=0;c2=0;c3=0;c4=0;c5=0;usia=0;N=0;jumlah=0;jumlahKuadrat=0;
                    //ketika pengguna memasukkan kembali nomor 1, maka nilai yang dimasukkan sebelumnnya
                    //akan menjadi 0 kembali
                     do {
                     //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
                        System.out.print("Masukkan banyak data usia yang ingin di proses : ");
                        //meminta pengguna memasukkan banyak data usia yang ingin di proses
                        N = input.nextInt();
                        //banyak data yang dimasukkan akan disimpan di variabel N
                        if (N<=0)
                        //jika N lebih kecil dari atau sama dengan 0 maka,
                            System.out.println("Masukkan banyak data lebih dari 0!");
                            //perintah ini akan menampilkan Masukkan banyak data lebih dari 0!
                     }while (N <= 0);
                     //perulangan diulang selama n kurang dari atau sama dengan 0, berhenti jika N lebih besar dari 0 
                     do {
                     //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
                         for (int j = 1; j <= N; j++) {
                         //perulangan akan dilakukan selama j kurang dari atau sama dengan N, lalu menambah nilai j pada setiap perulangan
                             do{
                             //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
                             System.out.print("Masukkan data usia ke "+j+" (0-100) : ");
                             //meminta pengguna memasukkan data usia sebanyak N(banyaknya data yang ingin di proses)
                             usia = input.nextInt();
                             //data yang dimasukkan akan disimpan di variabel usia
                             if (usia < 0 || usia > 100)
                             //jika usia kurang dari 0 atau usia lebih besar dari 100 maka,
                                   System.out.println("Masukkan data usia dari 0-100!");
                                   //perintah ini akan menampilkan masukan data usia dari 0-100
                             }while (usia < 0 || usia > 100);
                             //perulangan diulang selama usia kurang dari 0 atau usia lebih dari 100, 
                             //berhenti jika usia lebih besar dari atau sama dengan 0 
                             //atau usia lebih kecil dari atau sama dengan 100
                             jumlah += usia;
                             //menghitung jumlah dengan jumlah ditambah usia yang dimasukkan
                             jumlahKuadrat += Math.pow(usia,2);
                             //menghitung jumlah kuadrat dengan jumlah kuadrat ditambah usia^2
                              if (usia >=0 && usia  <=20) {
                              //jika usia lebih besar atau sama dengan 0 dan usia lebih kecil atau sama dengan 20 maka,
                              c1++;
                              //increment atau penambahan pada variabel c1
                              }else if (usia >= 21&& usia <= 40){
                              //jika usia lebih besar atau sama dengan 21 dan usia lebih kecil atau sama dengan 40 maka,
                              c2++;
                              //increment atau penambahan pada variabel c2
                              }else if (usia >= 41 && usia <= 60){
                              //jika usia lebih besar atau sama dengan 41 dan usia lebih kecil atau sama dengan 60 maka,
                              c3++;
                              //increment atau penambahan pada variabel c3
                              }else if (usia >= 61 && usia <= 80){
                              //jika usia lebih besar atau sama dengan 61 dan usia lebih kecil atau sama dengan 80 maka,
                              c4++;
                              //increment atau penambahan pada variabel c4
                              }else if (usia >= 81 && usia <= 100){
                              //jika usia lebih besar atau sama dengan 81 dan usia lebih kecil atau sama dengan 100 maka,
                              c5++;
                              //increment atau penambahan pada variabel c5
                             }
                         }
                         if (N < 0)
                         //jika N kurang dari 0 maka,
                             System.out.println("Masukkan data lebih atau sama dengan 0!");
                             //perintah ini akan menampilkan Masukkan data lebih atau sama dengan 0!
                     }while (N < 0);
                     //perulangan diulang selama n kurang dari 0, berhenti jika N lebih besar dari atau sama dengan 0 
                     System.out.println("Data usia sudah dicatat");
                     //perintah ini menampilkan Data usia sudah dicatat
                     System.out.println();
                     //untuk menampilkan membuat baris baru sebagai pemisah
                     break;
                     //menghentikan switch
            case 2 : if (N == 0){
                     //jika N sama dengan 0 maka,
                      System.out.println("Data usia masih kosong. Silakan pilih menu 1 terlebih dahulu!");
                      //perintah ini menampilkan Data usia masih kosong. Silakan pilih menu 1 terlebih dahulu!
                    } else {
                      //jika tidak maka,
                      rataRata = jumlah/N;
                      //menghitung rata rata data dengan  membagi jumlah dan banyak data usia(N)
                      System.out.println("Rata-rata usia : "+rataRata);
                      //perintah ini menampilkan rata rata usia dan menampilkan variabel rataRata
                    }
                    System.out.println();
                    //untuk menampilkan membuat baris baru sebagai pemisah
                    break;
                    //menghentikan switch
            case 3 : if (N == 0){
                     //jika N sama dengan 0 maka,
                      System.out.println("Data usia masih kosong. Silakan pilih menu 1 terlebih dahulu!");
                      //perintah ini menampilkan Data usia masih kosong. Silakan pilih menu 1 terlebih dahulu!
                    } else {
                      //jika tidak maka,
                       rataRata = jumlah/N;
                       //menghitung rata rata data dengan  membagi jumlah dan banyak data usia(N)
                       varians = (jumlahKuadrat - (N * Math.pow(rataRata, 2))) / N;
                       //menghitung varians dengan (jumlahKuadrat - (banyak data usia (N) * rataRata²)) / banyak data usia (N)
                       if (varians < 0) {
                        //jika varians kurang dari 0 maka
                            varians = 0;
                            //mengubah nilai varians menjadi 0
                        }
                        deviasi = Math.sqrt(varians);
                        //menghitung standar deviasi dengan mengakarkan varians
                        System.out.println("Deviasi standar : "+ deviasi);
                        //perintah ini menampilkan Deviasi standar dengan menampilkan variabel deviasi
                    }
                    System.out.println();
                    //untuk menampilkan membuat baris baru sebagai pemisah
                    break; 
                    //menghentikan switch
            case 4 : if (N == 0){
                     //jika N sama dengan 0 maka,
                      System.out.println("Data usia masih kosong. Silakan pilih menu 1 terlebih dahulu!");
                      //perintah ini menampilkan Data usia masih kosong. Silakan pilih menu 1 terlebih dahulu!
                    } else {
                      //jika tidak maka,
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
                     //dan menampilkan variabel diagram yang ulang sebanyak nilai variabel c
                    }
                    System.out.println();
                    //untuk menampilkan membuat baris baru sebagai pemisah
                    break;    
                    //menghentikan switch
            case 5:
                    System.out.println("Keluar dari program");
                    //Perintah ini menampilkan Keluar dari program
                    break;
                    //menghentikan switch
            default:
                    System.out.println("Pilihan tidak valid!, Masukkan angka antara 1 sampai 5");
                    //perintah ini menampilkan Pilihan tidak valid!, Masukkan angka antara 1 sampai 5
                    System.out.println();
                    //untuk menampilkan membuat baris baru sebagai pemisah
                    break;
                    //menghentikan switch
        }
     }while (menu != 5);
    //perulangan dilakukan selama menu tidak sama denga 5, berhenti jika menu sama dengan 5
    }
} //Akhir dari class nomor 4
