/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
//class Modul18_nomor1 terletak di package Modul18
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class Modul18_nomor1 {//Awal dari class Modul18_nomor1
    public static void main(String[] args) {
        int[] hitung, cadangan;
        //deklarasi variabel array bilangan bulat dengan hitung dan cadangan sebagai objek array
        hitung = new int [5];
        //memesan array hitung yang dapat memuat 5 bilangan bulat
        cadangan = hitung;
        //variabel cadangan mereferensikan objek array yang sama dengan hitung
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.println("Masukkan 5 data bulat");
        //perintah ini menampilkan Masukkan 5 data bulat
        for (int i = 0; i <= 4; i++) {
        //perulangan akan dilakukan selama i kurang dari atau sama dengan 4, lalu menambah nilai i pada setiap perulangan
            System.out.print("Data ke "+ (i + 1) + " adalah : ");
            //perintah ini menampilkan data ke i+1 adalah
            //kenapa i+1?, karena array dimulai dari index 0
            //sehingga agar mencetak data 1-5 maka i ditambah 1 (0+1)
            hitung[i] = input.nextInt();
            //data yang dimasukkan akan disimpan di index array hitung
        }
        System.out.println();
        //untuk membuat baris baru sebagai pemisah
        for (int i = 0; i <= 4; i++) {
            //perulangan akan dilakukan selama i kurang dari atau sama dengan 4, lalu menambah nilai i pada setiap perulangan
            System.out.println("Data ke "+(i+1)+" dalam  elemen array 'hitung' adalah "+hitung[4-i]);
            //perintah ini akan menampilkan data dalam index array hitung yang dimulai dari index 4
        }
        System.out.println();
        //untuk membuat baris baru sebagai pemisah
        for (int i = 0; i <= 4; i++) {
            //perulangan akan dilakukan selama i kurang dari atau sama dengan 4, lalu menambah nilai i pada setiap perulangan
            System.out.println("Data ke "+(i+1)+" dalam  elemen array 'cadangan' adalah "+cadangan[4-i]);
            //perintah ini akan menampilkan data dalam index array cadangan yang dimulai dari index 4
        }
    }
}//Akhir dari class Modul18_nomor1
