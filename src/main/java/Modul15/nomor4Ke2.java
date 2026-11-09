/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
//class nomor4Ke2 terletak di package Modul15
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class nomor4Ke2 {//Awal dari class nomor4Ke2
    public static void main(String[] args) {
        double a,b,c,D,y,x1,x2,batasBawah,batasAtas;
        //dekalarasi variabel bilangan real untuk a,b,c,D,y,x1,x2,batasBawah,batasAtas
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        do{
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan nilai a : ");
        //meminta pengguna memasukan nilai a
        a = input.nextDouble();
        //nilai yang dimasukkan akan disimpan di variabel a
        System.out.print("Masukkan nilai b : ");
        //meminta pengguna memasukan nilai b
        b = input.nextDouble();
        //nilai yang dimasukkan akan disimpan di variabel b
        System.out.print("Masukkan nilai c : ");
        //meminta pengguna memasukan nilai c
        c = input.nextDouble();
        //nilai yang dimasukkan akan disimpan di variabel c
        D = Math.pow(b,2) - (4*a*c);
        //rumus untuk mencari nilai diskriminan
        if (a == 0) {
        //jika nilai a sama dengan 0 maka,
                System.out.println("Nilai a tidak boleh 0!, masukkan nilai lain!");
                //perintah ini akan menampilkan nilai a tidak boleh 0!, masukkan nilai lain!
            } else if (D == 0) {
            //jika nilai D sama dengan 0 maka,
                System.out.println("Hanya memiliki satu akar, masukkan nilai lain!");
                //perintah ini akan menampilkan Hanya memiliki satu akar, masukkan nilai lain!
            } else if (D < 0) {
            //jika nilai D lebih kecil dari 0 maka,
                System.out.println("Tidak memiliki akar real, masukkan nilai lain!");
                //perintah ini akan menampilkan Tidak memiliki akar real, masukkan nilai lain!
            } 
        }while (a == 0 || D <= 0);
        //perulangan dilakukan selama a sama dengan 0 atau D lebih kecil sama dengan 0, 
        //dan akan berhenti jika a tidak sama dengan 0 dan D lebih besar dari 0
        
        x1 = (-b + Math.sqrt(D))/(2*a);
        //menghitung akar pertama
        x2 = (-b - Math.sqrt(D))/(2*a);
        //menghitung akar kedua
        batasBawah = Math.min(x1, x2);
        //untuk mencari nilai terkecil 
        batasAtas = Math.max(x1, x2);
        //untuk mencari nilai terbesar
        
        System.out.println("");
        //untuk menampilkan baris kosong sebagai pemisah 
        System.out.println("Dari persamaan y = "+a+"x^2 + "+b+"x + "+c );
        //perintah ini menampilkan Dari persamaan y = ax^2 + bx + c
        System.out.println("Akar-akarnya adalah "+batasBawah+" dan "+batasAtas);
        //perintah ini menampilkan Akar-akarnya adalah batasBawah dan batasAtas
        System.out.println("Nilai y untuk beberapa x antara akar pertama dan kedua adalah");
        //perintah ini menampilkan Nilai y untuk beberapa x antara akar pertama dan kedua
        System.out.println("--------------------------------------------------------------------------");
        //perintah ini menampilkan garis tabel
        System.out.println("          x                      y = "+a+"x^2 + "+b+"x + "+c+"             ");
        //perintah ini menampilkan tabel x dan y
        System.out.println("--------------------------------------------------------------------------");
        //perintah ini menampilkan garis tabel
        for (double x = batasBawah ; x <= batasAtas; x += 0.25) {
        //perulangan akan dilakukan selama x kurang dari atau sama dengan batasAtas, lalu menambah nilai x sebesar 0.25 pada setiap perulangan
            y =((a*Math.pow(x,2)) + (b * x) + c);
            //rumus untuk menghitung nilai y
        System.out.println("        "+x+"\t\t\t\t"+y+"                  ");  
        //perintah ini menampilkan isi dari tabel
        }
        System.out.println("---------------------------------------------------------------------------"); 
        //perintah ini menampilkan garis tabel
    }
    
}//Akhir dari class nomor4Ke2
