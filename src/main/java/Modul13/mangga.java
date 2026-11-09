/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13; 
//class mangga terletak di package Modul13
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class mangga { //Awal dari class mangga
    public static void main(String[] args) {
        int n,berat;
        //deklarasi variabel bilangan bulat dari n dan berat
        int i=1,kecil = 0 , sedang = 0, besar = 0;
        //deklarasi variabel bilangan bulat dari i = 1, kecil = 0 , sedang = 0
        //dan besar = 0
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Banyak mangga yang diproses : ");
        //meminta pengguna memasukkan banyak mangga yang diproses
        n = input.nextInt();
        //banyak mangga akan disimpan di variabel n
        while (i <= n){
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            System.out.print("Berat mangga "+i+" : ");
            //meminta pengguna memasukan data sebanyak n(banyaknya data)
            berat = input.nextInt();
            //data yang dimasukkan disimpan kembali ke variabel berat
            if (berat < 200){
            //percabangan if yang dimana jika berat lebih kecil dari 200gr maka,
                kecil++;
            //increment atau penambahan pada variabel kecil
            }else if (200 <= berat && berat < 600){
            //percabangan else if yang dimana jika 200gr lebih kecil/sama dengan berat AND berat lebih kecil dari 600gr maka,
                sedang++;
            //increment atau penambahan pada variabel sedang
            }else if (berat >= 600){
            //percabangan else if yang dimana jika berat lebih besar/sama dengan 600gr maka,
                besar++;
            //increment atau penambahan pada variabel besar
            }
              i++;
            /*increment atau penambahan pada variabel i agar program
             *dapat berhenti ketika telah mencapai iterasi n(banyak data yang dimasukkan) 
             */
        }
            System.out.println("");
            ////memberikan jarak (whitespace)
            System.out.println("Dari "+n+" mangga yang ditimbang : ");
            //menampilkan dari banyaknya mangga yang ditimbang
            System.out.println("");
            //memberikan jarak (whitespace)
            System.out.println("Kecil   : "+kecil+" buah");
            //menampilkan jumlah buah mangga kecil
            System.out.println("Sedang  : "+sedang+" buah");
            //menampilkan jumlah buah mangga sedang
            System.out.println("Besar   : "+besar+" buah");
            //menampilkan jumlah buah mangga besar
    }
} //Akhir dari class mangga
