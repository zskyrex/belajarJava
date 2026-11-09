/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13; 
//class HargaPerLiter terletak di package Modul13

/**
 *
 * @author Richard Fernando 265314027
 */
public class HargaPerLiter { //Awal dari class HargaPerLiter
    public static void main(String[] args) { 
        System.out.println("---------Harga Per Liter 6500---------");
        //untuk menampilkan harga per liter
        System.out.println("Jumlah Liter                  Harga(Rp)");
        //untuk menampilkan yang kiri itu jumlah liter dan bagian kanan adalah harga per liternya
        //seperti tabel
        System.out.println("======================================");
        //menampilkan pembatas antara judul dan isinya
        int jumlahLiter = 1, harga = 0;
        //deklarasi variabel bilangan bulat dari jumlahLiter = 1 dan harga = 0
        while (jumlahLiter <= 20){
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            harga = harga + 6500;
            //harga akan terus bertambah 6500 hingga
            //ekspresi boolean bernilai false
        System.out.println(jumlahLiter+"\t\t\t\t"+harga);
        /*menampilkan jumlah liter dan harga (\t(tab) digunakan untuk
         *spasi agar tabel terlihat rapi, ketika hanya diberi white space
         *maka di bagian jumlah liter ke 10 - 20 bagian harga akan maju 
         *sehingga membuat tabel tidak terlihat rapi
         */
            jumlahLiter++;
        /*increment atau penambahan pada variabel jumlahLiter agar program
         *dapat berhenti ketika telah mencapai iterasi 21  
         */
        }
        System.out.println("======================================");
        //menampilkan garis ujung dari tabel
        
    }
} //Akhir dari class HargaPerLiter
