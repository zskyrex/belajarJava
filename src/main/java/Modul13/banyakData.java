/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13; 
//class banyakData terletak di package Modul13
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class banyakData { //Awal dari class banyakData
    public static void main(String[] args) {
        int n,i=1;
        //deklarasi variabel bilangan bulat dari n dan i = 1;
        double jumlah = 0,data,rataRata;
        //deklarasi variabel bilangan rill dari jumlah = 0, data, dan rataRata
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Banyak data yang akan diproses = ");
        //meminta pengguna untuk memasukkan banyak data yang akan diproses
        n = input.nextInt();
        //banyak data akan disimpan kembali di variabel n
        
        while (i <= n) {
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            System.out.print("Data ke "+i+ " : ");
            //meminta pengguna memasukan data sebanyak n(banyaknya data)
            data = input.nextDouble();
            //data yang dimasukkan akan disimpan kembali ke variabel data
            jumlah = jumlah + data;
            //menghitung jumlah dengan jumlah di tambah data yang dimasukkan
            i++;
            /*increment atau penambahan pada variabel i agar program
             *dapat berhenti ketika telah mencapai iterasi n(banyak data yang dimasukkan) 
             */
        }
     rataRata = jumlah/n;
     //menghitung rata rata data dengan  membagi jumlah dan banyak data(n)
     System.out.println("Rata - rata data adalah : "+rataRata);
     //menampilkan rata rata data dengan  memanggil variabel rataRata
    }
} //Akhir dari class banyakData
