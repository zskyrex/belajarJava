/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
//class nomor3 terletak di package Modul16
//@author Richard Fernando 265314027
public class nomor3 { //Awal dari class nomor3
      public static void main(String[] args) {
        for (int jam = 1; jam <= 12; jam++) {
        //perulangan akan dilakukan selama jam kurang dari atau sama dengan 12, lalu menambah nilai jam pada setiap perulangan
            for (int menit = 1; menit <= 60; menit++) {
            //perulangan akan dilakukan selama menit kurang dari atau sama dengan 60, lalu menambah nilai menit pada setiap perulangan
                System.out.print("Detik : ");
                //perintah ini untuk menampilkan Detik
                for (int detik = 1; detik <= 60; detik++) {
                 //perulangan akan dilakukan selama detik kurang dari atau sama dengan 60, lalu menambah nilai detik pada setiap perulangan
                    System.out.print(detik +" ");
                    //perintah ini untuk menampilkan variabel detik yang diikuti spasi
                }
                System.out.println();
                //untuk menampilkan membuat baris baru sebagai pemisah
                System.out.println("Menit : " + menit);
                //perintah ini menampilkan Menit yang diikuti variabel menit
            }
            System.out.println("Jam : "+jam);
            //perintah ini menampilkan Jam yang diikuti variabel jam
        }
    }
} //Akhir dari class nomor3
