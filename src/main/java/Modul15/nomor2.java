/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
//class nomor2 terletak di package Modul15
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class nomor2 {//Awal dari class nomor2
    public static void main(String[] args) {
    int N;
    //deklarasi variabel bilangan bulat untuk N (jumlah data/banyak data)
    double x;
    //deklarasi variabel bilangan real untuk x(data)
    double kuadrat = 0, akar=0, kebalikan = 0;
    //deklarasi variabel bilangan real dengan inisialisasi nilai 0 untuk kuadrat,akar,dan kebalikan
    
    Scanner input = new Scanner(System.in);
    //untuk membaca input dari pengguna
        do{
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan jumlah data yang ingin di proses : ");
        //memeinta pengguna memasukkan jumlah data yang ingin di proses
        N = input.nextInt();
        //jumlah data yang dimasukkan akan disimpan di variabel N
        if (N <= 0)
            //jika N lebih kecil atau sama dengan 0 maka,
                  System.out.println("Masukkan jumlah data lebih dari 0!");
                  //perintah ini akan menampilkan Masukkan jumlah data lebih dari 0!
        }while (N <= 0); 
        //perulangan diulang selama n kurang dari atau sama dengan 0, berhenti jika N lebih besar dari 0
        
        for (int i = 1; i <= N; i++) {
        //perulangan akan dilakukan selama i kurang dari atau sama dengan n, lalu menambah nilai i pada setiap perulangan
          do{
          //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali 
            System.out.print("Masukkan data ke "+i+" : ");
            x = input.nextDouble();
            if (x < 0)
                  System.out.println("Masukkan nilai data lebih dari atau sama dengan 0!");
        }while (x < 0);  
        //perulangan diulang selama x kurang dari 0, berhenti jika x lebih besar atau sama dengan 0
          kuadrat += Math.pow(x,2);
        //menghitung total dari jumlah kuadrat dari data yang dimasukkan pengguna
          akar += Math.sqrt(x);
        //menghitung total dari jumlah akar dari data yang dimasukkan pengguna
          if (x != 0)
        //jika x tidak sama dengan 0 maka,
            kebalikan += (1.0/x);
        //menghitung total jumlah kebalikan dari data yang dimasukkan pengguna
       }
     System.out.println("total jumlah kuadrat dari data yang dimasukkan adalah                    : "+kuadrat);
     //perintah ini akan menampilkan total jumlah kuadrat dari data yang dimasukkan dan menampilkan variabel kuadrat
     System.out.println("total jumlah akar dari data yang dimasukkan  adalah                      : "+akar);
     //perintah ini akan menampilkan total jumlah akar dari data yang dimasukkan dan menampilkan variabel akar
     System.out.println("total jumlah 1/data (data tidak nol) dari data yang dimasukkan  adalah   : "+kebalikan);
     //perintah ini akan menampilkan total jumlah 1/data (data tidak nol) dari data yang dimasukkan dan menampilkan variabel kebalikan
    }
}//Akhir dari class nomor2
