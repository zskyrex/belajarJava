/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
//class persamaanKuadrat terletak di package Modul14
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class persamaanKuadrat { //Awal dari class persamaanKuadrat
    public static void main(String[] args) {
        double a,b,c,D,x1,x2;
        //deklarasi variabel bilangan rill untuk a,b,c,D,x1,x2
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        do {
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
            System.out.print("Masukkan angka a : ");
            //meminta pengguna memasukkan angka a
            a = input.nextDouble();
            //angka yang dimasukkan disimpan di variabel a
            if (a == 0)
                //jika a sama dengan 0 maka,
                System.out.println("a tidak boleh sama dengan 0");
                //perintah ini akan menampilkan pesan agar pengguna memasukkan angka selain 0
        }while (a == 0);
        //perulangan diulang selama a sama dengan 0, 
        //dan akan berhenti jika a tidak sama dengan 0
        
        System.out.print("Masukkan angka b : ");
        //meminta pengguna memasukkan angka b
        b = input.nextDouble();
        //angka yang dimasukkan disimpan di variabel b
        
        System.out.print("Masukkan angka c : ");
        //meminta pengguna memasukkan angka c
        c = input.nextDouble();
        //angka yang dimasukkan disimpan di variabel c
        
        D = b * b - (4*a*c);
        //rumus untuk mencari nilai diskriminan
        
        if (D < 0 || a == 0){
            //jika D kurang dari 0 atau a sama dengan 0 maka, 
            System.out.println("Tidak memiliki akar nyata/real");
            //perintah ini akan menampilkan tidak memiliki akar nyata/real
        } else if (D == 0){
            //jika akarnya sama maka,
            x1=-b/(2*a);
            //rumus mencari akar tunggal 
            System.out.println("Akarnya bilangan tunggal yakni : "+x1);
            //perintah ini akan menampilkan akar bilangan tunggal dan menampilkan variabel x1
        }else {
            //jika akarnya dua berbeda maka,
            x1 = (-b + Math.sqrt(D))/(2*a);
            //rumus mencari akar pertama
            x2 = (-b - Math.sqrt(D))/(2*a);
            //rumus mencari akar kedua
            System.out.println("Akar pertama    : "+x1);
            //perintah ini akan menampilkan Akar pertama dan menampilkan variabel x1
            System.out.println("Akar kedua      : "+x2);
            //perintah ini akan menampilkan Akar kedua dan menampilkan variabel x2
        }
    }
} //Akhir dari class persamaanKuadrat
