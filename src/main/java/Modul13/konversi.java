/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13; 
//class konversi terletak di package Modul13
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class konversi { //Awal dari class konversi
    public static void main(String[] args) {
        int minimum,maksimum, selisih;
        //deklarasi variabel bilangan bulat dari minimum,maksumum,dan selisih
        double celcius,fahrenheit, reamur;
        //deklarasi variabel bilangan rill dari celcius,fahrenheit,dan reamur
        
        System.out.println("Tabel konversi celcius ke reamur dan fahrenheit");
        //menampilkan tabel konversi dari celcius ke reamur dan fahrenheit
        System.out.println("");
        //memberikan jarak (whitespace)
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Masukkan nilai suhu minimum     : ");
        //meminta pengguna memasukkan nilai suhu minimum
        minimum = input.nextInt();
        //nilai yang dimasukkan disimpan kembali di variabel minimum
        System.out.print("Masukkan nilai suhu maksimum    : ");
        //meminta pengguna memasukkan nilai suhu makssimum
        maksimum = input.nextInt();
        //nilai yang dimasukkan disimpan kembali di variabel maksimum
        System.out.print("Masukkan selisih Kenaikan       : ");
        //meminta pengguna memasukkan  selisih kenaikan suhu
        selisih = input.nextInt();
        //selisih yang dimasukkan disimpan kembali di variabel selisih
        
        System.out.println("");
        //memberikan jarak (whitespace)
        System.out.println("Celcius Reamur fahrenheit");
        //tabel dari celcius reamur dan fahrenheit
        celcius = minimum;
        //nilai celcus sama dengan nilai minimum
        while (celcius <= maksimum){
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            reamur = 4.0/5.0 * celcius;
            //rumus konversi celcius ke reamur
            fahrenheit = 9.0/5.0 * celcius + 32;
            //rumus konversi celcius ke fahrenheit
            System.out.println(celcius+"\t"+reamur+"\t"+fahrenheit);
            /*menampilkan jumlah celsius reamur dan fahrenheit (\t(tab) digunakan untuk
             *spasi agar tabel terlihat rapi
             */
            celcius = celcius + selisih;
            //celcius ditambah dengan selisih hingga berhenti ketika sudah lebih dari nilai maksimum
        }   
    }
} //Akhir dari class konversi
