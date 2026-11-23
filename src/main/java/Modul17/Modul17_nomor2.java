package Modul17;
//class Modul17_nomor2 terletak di package Modul17
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class Modul17_nomor2 {//Awal dari class Modul17_nomor2
public static void main(String[] args) {
    long c,N;
    //deklarasi variabel bilangat bulat bertipe long untuk c dan N
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Masukkan banyak total objek : ");
        //meminta pengguna memasukkan banyak total objek
        N = input.nextLong();
        //banyak total objek akan disimpan di variabel N
        for (int i = 0; i <= N ; i++) {
        //perulangan akan dilakukan selama i kurang dari atau sama dengan N, lalu menambah nilai i pada setiap perulangan    
            for (int j = 0; j < N - i ; j++) {
            //perulangan akan dilakukan selama j kurang dari N - i, lalu menambah nilai j pada setiap perulangan
                System.out.print(" ");
                //perintah ini akan menampilkan whitespace
            }
             for (int r = 0; r <= i; r++) {
             //perulangan akan dilakukan selama r kurang dari atau sama dengan i, lalu menambah nilai r pada setiap perulangan
                 c = kombinasi(i,r);
                  /*Menghitung kombinasi dari i dan r dengan memanggil method kombinasi,
                   *kemudian hasil perhitungannya disimpan ke dalam variabel c
                   */
                 System.out.print(c+" ");
                 //perintah ini akan menampilkan variabel c yang diikuti spasi
        }System.out.println();
        //untuk membuat baris baru sebagai pemisah
     }
    }      
   static long faktorial(long f) {
   //deklarasi method faktorial dengan parameter f dan nilai kembalian bertipe long
        long hasFak = 1;
        //deklarasi variabel bilangat bulat bertipe long dengan inisialisasi nilai 1 untuk hasFak
        if (f==0){ 
        //jika f sama dengan 0 maka,
        return 1;
        //method akan mengembailkan nilai 1 (0! = 1)
        } else {
        //jika f tidak sama dengan 0 maka,
            for (int i = 1; i <= f; i++) {
            //perulangan akan dilakukan selama i kurang dari atau sama dengan f, lalu menambah nilai i pada setiap perulangan
                hasFak = hasFak * i;
                //Mengkalikan nilai hasFak sebelumnya dengan nilai i pada setiap iterasi
            }
        return hasFak;
        //method akan mengembalikan nilai akhir hasil perhitungan faktorial (hasFak) ke pemanggil method    
        }
    }
    static long kombinasi (long N, long r) {
    //deklarasi method faktorial dengan parameter n dan r dan nilai kembalian bertipe long
        long C = faktorial(N) /(faktorial(N-r) * faktorial(r));
        /* Menghitung kombinasi dari N dan r dan memanggil method faktorial,
         * kemudian hasil perhitungannya disimpan ke dalam variabel C
         */
        return C;
        //method akan mengembalikan nilai akhir hasil perhitungan kombinasi (C) ke pemanggil method
    }
}//Akhir dari class Modul17_nomor2
