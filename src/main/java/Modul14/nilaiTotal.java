 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
//class nilaiTotal terletak di package Modul14
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
 // @author  Richard Fernando 265314027
public class nilaiTotal {//Awal dari class nilaiTotal
    public static void main(String[] args) {
        int uts1, uts2, uas;
        //deklarasi variabel bilangan bulat untuk
        //uts1 ,uts2 ,dan uas
        double nilai;
        //deklarasi variabel bilangan rill untuk nilai
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        do {
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan nilai UTS pertama : ");
        //untuk meminta pengguna memasukkan nilai UTS pertama
        uts1 = input.nextInt();
        //menyimpan jawaban pengguna di variabel uts1
        if (uts1 < 0)
            //jika uts1 kurang dari 0 maka,
                System.out.println("Masukkan angka lebih atau sama dengan 0!");
                //perintah ini akan menampilkan pesan agar pengguna memasukkan angka yang valid
        } while (uts1 < 0);
        //perulangan diulang selama uts1 kurang dari 0, berhenti jika uts1 lebih besar sama dengan 0
        do {
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan nilai UTS kedua : ");
        //untuk meminta pengguna memasukkan nilai UTS kedua
        uts2 = input.nextInt();
        //menyimpan jawaban pengguna di variabel uts2
        if (uts2 < 0)
            //jika uts2 kurang dari 0 maka,
                System.out.println("Masukkan angka lebih atau sama dengan 0!");
                //perintah ini akan menampilkan pesan agar pengguna memasukkan angka yang valid
        } while (uts2 < 0);
        //perulangan diulang selama uts2 kurang dari 0, berhenti jika uts2 lebih besar sama dengan 0
        do {
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan nilai UAS : ");
        //untuk meminta pengguna memasukkan nilai UAS
        uas = input.nextInt();
        //menyimpan jawaban pengguna di variabel uas
        if (uas < 0)
            //jika uas kurang dari 0 maka,
                System.out.println("Masukkan angka lebih atau sama dengan 0!");
                //perintah ini akan menampilkan pesan agar pengguna memasukkan angka yang valid
        } while (uas < 0);
        //perulangan diulang selama uas kurang dari 0, berhenti jika uas lebih besar sama dengan 0
        
        nilai = (0.3 * uts1) + (0.3 * uts2) + (0.4 * uas);
        //rumus untuk mencari total nilai dari ketiga ujian
        //dengan memberi bobot 30% untuk uts1 dan uts2, dan 40% untuk uas
        //baru dijumlahkan 
        System.out.println("");
        //untuk menampilkan baris kosong sebagai pemisah 
        if (nilai >= 80){
            //percabangan if, jika nilai lebih besar sama dengan 80 maka,
            System.out.println("Nilai finalmu adalah A" );
            //perintah ini akan menampilkan Nilai finalnya adalah A
        } else if (65 <= nilai && nilai < 80){
            //percabangan else if, jika 65 lebih kecil sama dengan nilai DAN nilai lebih kecil dari 80 maka,
            System.out.println("Nilai finalmu adalah B");
            //perintah ini akan menampilkan Nilai finalnya adalah B
        } else if (55 <= nilai && nilai <65){
            //percabangan else if, jika 55 lebih kecil sama dengan nilai DAN nilai lebih kecil dari 65 maka,
            System.out.println("Nilai finalmu adalah C");
            //perintah ini akan menampilkan Nilai finalnya adalah C
        } else if (50 <= nilai && nilai < 55){
            //percabangan else if, jika 50 lebih kecil sama dengan nilai DAN nilai lebih kecil dari 55 maka,
            System.out.println("Nilai finalmu adalah D");
            //perintah ini akan menampilkan Nilai finalnya adalah D
        } else {
            //percabangan else, jika nilai lebih kecil dari 50 maka,
            System.out.println("Nilai finalmu adalah E");
            //perintah ini akan menampilkan Nilai finalnya adalah E
        }
    }
}//Akhir dari class nilaiTotal