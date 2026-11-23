/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
//class Modul18_nomor3 terletak di package Modul18
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
// @author Richard Fernando 265314027
public class Modul18_nomor3 {//Awal dari class Modul18_nomor3
    public static void main(String[] args) {
        double[] hitung;
        //deklarasi variabel array bilangan real dengan hitung sebagai objek array
        double jumlah = 0;
        //deklarasi variabel bilangan real dengan inisialisasi nilai 0 untuk jumlah
        double rataRata;
        //deklarasi variabel bilangan real untuk rataRata
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Masukkan jumlah data yang akan diproses :");
        //meminta pengguna memasukan jumlah data yang akan diproses
        int N = input.nextInt();
        //jumlah data yang dimasukkan akan disimpan di variabel bilangan bulat N
        hitung = new double[N];
        //memesan array hitung yang dapat memuat N(jumlah data) bilangan real
        for (int i = 0; i < hitung.length; i++) {
        //perulangan akan dilakukan selama i kurang dari panjang array hitung , lalu menambah nilai i pada setiap perulangan
            System.out.print("Data ke "+ (i + 1) + " adalah : ");
            //perintah ini menampilkan data ke i+1 adalah
            //kenapa i+1?, karena array dimulai dari index 0
            //sehingga agar mencetak data mulai dari 1 hingga N maka i ditambah 1 (0+1)
            hitung[i] = input.nextInt();
            //data yang dimasukkan akan disimpan di index array hitung
            jumlah += hitung[i];
            //menghitung jumlah dengan jumlah ditambah data yang dimasukkan
        }
        double besar = hitung[0], kecil = hitung[0];
        //deklarasi variabel besar dan kecil dengan nilai awal berupa elemen pertama (indeks 0) dari array hitung
        System.out.println();
        //untuk membuat baris baru sebagai pemisah
        for (int i = 0; i < hitung.length; i++) {
        //perulangan akan dilakukan selama i kurang dari panjang array hitung , lalu menambah nilai i pada setiap perulangan
            System.out.println("Data ke "+(i+1)+" dalam  elemen array 'hitung' adalah "+hitung[hitung.length-1-i]);
             //perintah ini akan menampilkan data dalam index array hitung yang dimulai dari index paling akhir
        }System.out.println();//untuk membuat baris baru sebagai pemisah
        rataRata = jumlah/hitung.length;
        //menghitung rata rata data dengan  membagi jumlah dan panjang array hitung 
        
        for (int i =0; i < hitung.length ; i++) {
        //perulangan akan dilakukan selama i kurang dari panjang array hitung , lalu menambah nilai i pada setiap perulangan
             if (hitung[i] > besar){
            //jika nilai elemen array hitung pada indeks ke-i lebih besar dari variabel besar maka,
                besar = hitung[i];
                //nilai terbesar dari array hitung akan disimpan di variabel besar
            } 
            if (hitung[i] < kecil) {
            //jika nilai elemen array hitung pada indeks ke-i lebih kecil dari variabel kecil maka,
                kecil = hitung[i];
                //nilai terkecil dari array hitung akan disimpan di variabel kecil
            }          
         }
        System.out.println("Jumlah elemen array 'hitung' adalah                : "+hitung.length);
        //perintah ini menampilkan panjang array hitung
        System.out.println("Rata rata dalam elemen array tersebut adalah       : "+rataRata);
        //perintah ini menampilkan Rata rata dalam elemen array dan diikuti nilai dari variabel rataRata
        System.out.println("Nilai maksimum dalam elemen array tersebut adalah  : "+besar);
        //perintah ini menampilkan Nilai maksimum dalam elemen array dan diikuti nilai dari variabel besar
        System.out.println("Nilai minimum dalam elemen array tersebut adalah   : "+kecil);
        //perintah ini menampilkan Nilai minimum dalam elemen array dan diikuti nilai dari variabel kecil
    }
}//Akhir dari class Modul18_nomor3
