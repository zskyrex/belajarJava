/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
//class Modul18_nomor4 terletak di package Modul18
// @author Richard Fernando 265314027
public class Modul18_nomor4 {//Awal dari class Modul18_nomor4
    public static void main(String[] args) {
        int[] usia1 = {18,39,45,50,65,70,90};
        //deklarasi dan inisialisasi variabel array bilangan bulat usia1
        int[] usia2 = {20,32,54,66,75,80,85,89,90,95,96};
        //deklarasi dan inisialisasi variabel array bilangan bulat usia2
        int[] usiaGabung = new int [usia1.length + usia2.length];
        //deklarasi variabel bilangan bulat usiaGabung 
        //dengan panjang gabungan dari usia1 dan usia2
        int j = 0, k = 0 , T = 0;
        //deklarasi variabel bilangan bulat dengan inisialisasi nilai 0 untuk j,k,T
        while (j < usia1.length && k < usia2.length) {
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            if (usia1[j] < usia2[k]){
            //jika nilai elemen array usia1 pada indeks ke-j lebih kecil dari nilai elemen array usia1 pada indeks ke-k
                usiaGabung[T++] = usia1[j++];
                //menyalin nilai elemen array usiaGabung pada indeks ke-T ke dalam array usia1 pada indeks ke-j,
                //lalu menambah nilai T dan j sebesar 1
            } else {
                //jika tidak maka,
                usiaGabung[T++] = usia2[k++];
                //menyalin nilai elemen array usiaGabung pada indeks ke-T ke dalam array usia2 pada indeks ke-k,
                //lalu menambah nilai T dan k sebesar 1
            }
        }
        //jika memiliki sisa elemen di dalam array usia1
        while (j < usia1.length){
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            usiaGabung[T++]= usia1[j++];
            //menyalin nilai elemen array usiaGabung pada indeks ke-T ke dalam array usia1 pada indeks ke-j,
            //lalu menambah nilai T dan j sebesar 1
        }
        //jika memiliki sisa elemen di dalam array usia2
        while (k < usia2.length){
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            usiaGabung[T++]= usia2[k++];
            //menyalin nilai elemen array usiaGabung pada indeks ke-T ke dalam array usia2 pada indeks ke-k,
            //lalu menambah nilai T dan k sebesar 1
        }
        System.out.print("Urutan terkecil hingga terbesar dari penggabungan array 'usia1' dan 'usia2' di array 'usiaGabung' :");
        //perintah ini menampilkan teks keterangan sebelum mencetak isi array usiaGabung
        for (int i : usiaGabung){
        //perulangan akan dilakukan secara berurutan dari elemen pertama hingga terakhir
            System.out.print(i+" ");
            //perintah ini menampilkan variabel i diikuti spasi
        }
    }
}//Akhir dari class Modul18_nomor4