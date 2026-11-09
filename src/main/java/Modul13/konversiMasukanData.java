/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13; 
//class konversiMasukanData terletak di package Modul13
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class konversiMasukanData { //Awal dari class konversiMasukanData
    public static void main(String[] args) {
        int n = 1;
        //deklarasi variabel bilangan bulat dari n = 1;
        double celcius, reamur, fahrenheit;
        //deklarasi variabel bilangan rill dari celcius,reamur,dan fahrenheit
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        while (n <= 10){
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            System.out.print("Masukkan suhu celcius ke-"+n+"  : ");
            //meminta pengguna memasukkan nilai suhu celcius ke-n(n untuk nilai per celcius)
            celcius = input.nextDouble();
            //nilai yang dimasukkan disimpan kembali ke variabel celcius
            reamur = 4.0/5.0 * celcius;
            //rumus konversi celcius ke reamur
            fahrenheit = 9.0/5.0 * celcius + 32;
            //rumus konversi celcius ke fahrenheit
            System.out.println("Hasil konversi Reamur       : "+reamur );
            //menampilkan hasil konversi dari celcius ke reamur
            System.out.println("Hasil konversi Fahrenheit   : "+fahrenheit);
            //menampilkan hasil konversi dari celcius ke fahrenheit
            System.out.println("");
            //memberikan jarak (whitespace)
            n++;
            /*increment atau penambahan pada variabel n agar program
             *dapat berhenti ketika telah mencapai bata iterasi 10
             */
        }
    }
} //Akhir dari class konversiMasukanData
