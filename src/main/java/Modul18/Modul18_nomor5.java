/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
//class Modul18_nomor5 terletak di package Modul18
// @author Richard Fernando 265314027
public class Modul18_nomor5 {//Awal dari class Modul18_nomor5
    public static void main(String[] args) {
        int[] Bil = {23,26,30,32,33,69,50,70,80,55,76,53,21};
        //deklarasi dan inisialisasi variabel array bilangan bulat Bil
        int n = Bil.length;
        //deklarasi variabel bilangan bulat n yang diisi dengan panjang array Bil
        int banGan = 0, banGen = 0;
        //deklarasi variabel bilang bulat untuk banGan dan banGen
        //dengan inisialisasi nilai 0
        for (int i = 0; i < n; i++) {
        //perulangan akan dilakukan selama i kurang dari n , lalu menambah nilai i pada setiap perulangan
            if (Bil[i] % 2 == 0){
            //jika nilai elemen array Bil pada indeks ke-i habis di bagi 2 maka,
                banGen++;
                //increment atau penambahan pada variabel banGen
            }else{
            //jika tidak maka,
                banGan++;
                //increment atau penambahan pada variabel banGan
            }
        }
        int[] ganjil = new int[banGan];
        //deklarasi dan pemesanan ruang array bilangan bulat ganjil dengan panjang sebesar nilai banGan
        int[] genap = new int[banGen];
        //deklarasi dan pemesanan ruang array bilangan bulat genap dengan panjang sebesar nilai banGen
        int gan = 0, gen = 0;
        //deklarasi variabel bilang bulat untuk gan dan gen
        //dengan inisialisasi nilai 0
        for (int i = 0; i < n; i++) {
        //perulangan akan dilakukan selama i kurang dari n , lalu menambah nilai i pada setiap perulangan
            if (Bil[i] % 2 == 0) {
             //jika nilai elemen array Bil pada indeks ke-i habis dibagi 2 maka,
                genap [gen++] = Bil[i];
                //menyalin nilai elemen array Bil pada indeks ke-i ke dalam array genap pada indeks ke-gen,
                //lalu menambah nilai gen sebesar 1
            }else {
             //jika tidak maka,
                ganjil [gan++] = Bil[i];
                //menyalin nilai elemen array Bil pada indeks ke-i ke dalam array ganjil pada indeks ke-gan,
                //lalu menambah nilai gan sebesar 1
            }     
        }
        System.out.print("Bilangan ganjil dalam array 'Bil' adalah : ");
        //perintah ini menampilkan bilangan ganjil dalam array Bil
        for (int i : ganjil){
        //perulangan akan dilakukan secara berurutan dari elemen pertama hingga terakhir
            System.out.print(i+" ");
            //perintah ini menampilkan variabel i diikuti spasi
        }
        System.out.println();
        //untuk membuat baris baru sebagai pemisah
        System.out.print("Bilangan genap dalam array 'Bil' adalah  : ");
        //perintah ini menampilkan bilangan genap dalam array Bil
        for (int i : genap){
        //perulangan akan dilakukan secara berurutan dari elemen pertama hingga terakhir
           System.out.print(i+" ");
           //perintah ini menampilkan variabel i diikuti spasi
        }
        System.out.println();
        //untuk membuat baris baru sebagai pemisah
    }
}//Akhir dari class Modul18_nomor5
