/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
//class nomor1 terletak di package Modul16
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class nomor1 { //Awal dari class nomor1
    public static void main(String[] args) {
        int N;
        //deklarasi variabel bilangan bulat untuk N
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        do{
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan nilai N : ");
        //meminta pengguna memasukkan nilai N
        N = input.nextInt();
        //nilai yang dimasukkan akan disimpan kembali ke variabel N
            if (N<=0)
            //jika N lebih kecil dari atau sama dengan 0 maka,
                System.out.println("Masukkan nilai N lebih dari 0!");
                //perintah ini akan menampilkan Masukkan nilai N lebih dari 0!
        }while (N <=0 );
        //perulangan diulang selama n kurang dari atau sama dengan 0, berhenti jika N lebih besar dari 0 
        System.out.println("Matriks identitasnya adalah :");
        //perintah ini akan menampilkan Matriks identitasnya adalah
        for (int i = 1; i <= N; i++) {
        //perulangan akan dilakukan selama i kurang dari atau sama dengan N, lalu menambah nilai i pada setiap perulangan
            for (int j = 1; j <= N ; j++) {
               //perulangan akan dilakukan selama j kurang dari atau sama dengan N, lalu menambah nilai j pada setiap perulangan
               if (i == j){
               //jika i sama dengan j maka,
                System.out.print("1 \t");
                //perintah ini akan menampilkan angka 1 dan kemudian di tab
            } else {
              //jika tidak maka,
                System.out.print("0 \t");
                //perintah ini akan menampilkan angka 0 dan kemudian di tab
               }
            }
            System.out.println( );   
            //untuk menampilkan membuat baris baru sebagai pemisah
        }
    }
} //Akhir dari class nomor1
