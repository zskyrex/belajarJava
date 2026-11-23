/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17;
//class Modul17_nomor3 terletak di package Modul17
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class Modul17_nomor3 {//Awal dari class Modul17_nomor3
    static int x1,y1,x2,y2,x3,y3;
    //deklarasi variabel global bilangan bulat untuk menyimpan 3 titik koordinat x dan y
    static double sisiA, sisiB, sisiC, keliling;
    //deklarasi variabel global bilangan real untuk menyimpan sisi A,B,C dan keliling
    
    public static void main(String[] args) {
        bacaTitik();
        //memanggil method bacaTitik untuk meminta input koordinat dari pengguna
        
        sisiA = hitungJarak(x1, y1, x2, y2);
        //menghitung panjang antara titik 1 dan titik 2 menggunakan method hitungJarak, lalu disimpan di variabel sisiA
        sisiB = hitungJarak(x2, y2, x3, y3);
        //menghitung panjang antara titik 2 dan titik 3 menggunakan method hitungJarak, lalu disimpan di variabel sisiB
        sisiC = hitungJarak(x3, y3, x1, y1);
        //menghitung panjang antara titik 3 dan titik 1 menggunakan method hitungJarak, lalu disimpan di variabel sisiC
        
        keliling = hitungKeliling(sisiA, sisiB, sisiC); 
        //menghitung keliling segitiga dengan memanggil method hitungKeliling, lalu disimpan di variabel keliling
        
        hitungLuas();
        //memanggil method hitungLuas untuk menghitung luas segitiga dan menampilkan seluruh hasil ke layar
    }
    static void bacaTitik() {
    //deklarasi method void bacaTitik untuk membaca input titik koordinat dari pengguna
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Masukkan nilai (x1 y1) : ");
        //meminta pengguna memasukkan titik koordinat pertama
        x1 = input.nextInt();
        //menyimpan input pertama ke variabel x1
        y1 = input.nextInt();
        //menyimpan input kedua ke variabel y1
        
        System.out.print("Masukkan nilai (x2 y2) : ");
        //meminta pengguna memasukkan titik koordinat kedua
        x2 = input.nextInt();
        //menyimpan input pertama ke variabel x2
        y2 = input.nextInt();
        //menyimpan input kedua ke variabel y2
        
        System.out.print("Masukkan nilai (x3 y3) : ");
        //meminta pengguna memasukkan titik koordinat ketiga
        x3 = input.nextInt();
        //menyimpan input pertama ke variabel x3
        y3 = input.nextInt();
        //menyimpan input kedua ke variabel y3
    }
    static double hitungJarak(double x1, double y1, double x2, double y2) {
    //deklarasi method hitungJarak dengan parameter x1,y1,x2,y2 dan nilai kembalian bertipe double
        double deltaX = x2 - x1;
        //menghitung selisih koordinat sumbu x (x2 - x1) dan menyimpannya ke variabel deltaX
        double deltaY = y2 - y1;
        //menghitung selisih koordinat sumbu y (y2 - y1) dan menyimpannya ke variabel deltaY
        return Math.sqrt(Math.pow(deltaX,2)+Math.pow(deltaY,2));
        //menghitung jarak segitiga dengan rumus akar dari deltaX kuadrat + deltaY kuadrat, dan mengembalikan hasilnya ke pemanggil method
    }
    static double hitungKeliling(double sisiA, double sisiB, double sisiC) {
    //deklarasi method hitungKeliling dengan parameter sisi A,sisi B. sisi C dan nilai kembalian bertipe double
        return sisiA + sisiB + sisiC;
        //menghitung keliling segitiga dengan rumus sisiA + sisiB + sisiC, dan mengembalikan hasilnya ke pemanggil method
    }
    static void hitungLuas() {
    //deklarasi method void hitungLuas untuk menghitung luas segitiga dan menampilkan seluruh hasil ke layar
        double s = keliling/2.0;
        //menghitung setengah keliling segitiga dan menyimpannya ke variabel s
        double luas = Math.sqrt(s*(s-sisiA)*(s-sisiB)*(s-sisiC));
        //menghitung luas segitiga dan menyimpannya ke variabel luas
        
        System.out.println("Panjang sisi A    : "+sisiA);
        //perintah ini menampilkan panjang sisi A dengan menampilkan variabel sisiA
        System.out.println("Panjang sisi B    : "+sisiB);
        //perintah ini menampilkan panjang sisi B dengan menampilkan variabel sisiB
        System.out.println("Panjang sisi C    : "+sisiC);
        //perintah ini menampilkan panjang sisi C dengan menampilkan variabel sisiC
        System.out.println("Keliling segitiga : "+keliling);
        //perintah ini menampilkan Keliling segitiga dengan menampilkan variabel keliling
        System.out.println("Luas segitiga     : "+luas);
        //perintah ini menampilkan Luas segitiga dengan menampilkan variabel luas
    }
}//Akhir dari class Modul17_nomor3
    