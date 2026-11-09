/* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
//class nomor1 terletak di package Modul15
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard Fernando 265314027
public class nomor1 { //Awal dari class nomor1
    public static void main(String[] args) {
       int N = 0,r = 0;
       //deklarasi variabel bilangan bulat dengan inisialisasi nilai 0 untuk N dan r
       double rt = 0;
       //deklarasi variabel bilangan real dengan inisialisasi nilai 0 untuk rt(rangkaian total)
       boolean inputValid = false;
       //deklarasi ekspresi boolean bernilai false untuk variabel inputValid
       String rangkaian;
       //deklarasi variabel string untuk karakter unicode yang lebih dari 1
       Scanner input = new Scanner(System.in);
       //untuk membaca input dari pengguna
        do{
        //perulangan do-while untuk memvalidasi input, dijalankan minimal satu kali
        System.out.print("Masukkan jumlah buah tahanan (resistor) : ");
        //meminta pengguna memasukkan jumlah buah tahanan (resistor)
        N = input.nextInt();
        //jumlah yang dimasukkan akan disimpan di variabel N
        input.nextLine();
        //berfungsi untuk membersihkan sisa enter yang habis diketik, biar tidak memunculkan error
           if (N<=0)
               //jika N lebih kecil atau sama dengan 0 maka,
                System.out.println("Masukkan jumlah buah resistor dalam bilangan positif!");
                //perintah ini akan menampilkan Masukkan jumlah buah resistor dalam bilangan positif!
        }while (N <= 0);
        //perulangan diulang selama n kurang dari atau sama dengan 0, berhenti jika N lebih besar dari 0 
        while (!inputValid){
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
        System.out.print("Rangkaian seri/paralel? :");
        //meminta pengguna untuk memasukkan jenis rangkaian (seri/paralel)
        rangkaian = input.nextLine().toLowerCase();
        //jenis yang dimasukkan akan di ubah menjadi huruf kecil dan disimpan di variabel rangkaian
        switch (rangkaian){
        //Memulai pemeriksaan nilai dari variabel "rangkaian"
            case "seri" : for (int i = 1; i <= N; i++) {
                          do {
                          System.out.print("Masukkan resistor ke "+i+" : ");
                          r = input.nextInt();
                          if (r <= 0)
                               System.out.println("Nilai resistor harus lebih dari 0!");
                          }while (r<=0);
                          rt = rt + r; 
                         } 
                          System.out.println("hambatan total rangkaian seri adalah : "+rt);
                          inputValid = true;
                          break;
             /* jika nilai rangkaian adalah "seri" maka akan masuk ke kondisi nested loop dari for dan do-while
              * di peruluangan for yang dimana i dari 1 sampai N (jumlah resistor)             
              * melaksanakan loop do-while yang meminta pengguna memasukkan nilai resistor ke i(iterasi) dan 
              * akan disimpan ke variabel r, jika nilai yang dimasukkan bernilai lebih kecil atau sama dengan 0
              * maka program akan meminta pengguna untuk memasukkan kembali nilai hingga nilai lebih besar dari 0
              * setelah itu rt(rangkaian total) += r, dan setelah keluar dari perulangan for maka tampilkan
              * hambatan total rangkaian seri dan menampilkan variabel rt(rangkaian total)
              * dan ubah ekspresi boolean variable inputValid menjadi true, lalu hentikan switch
              */
            case "paralel" :for (int i = 1; i <= N; i++) {
                            do {
                            System.out.print("Masukkan resistor ke "+i+" : ");
                            r = input.nextInt();
                            if (r <= 0)
                               System.out.println("Nilai resistor harus lebih dari 0!");
                            }while (r<=0);
                            rt = rt + (1.0/r);
                          }
                            rt = 1.0/rt;
                           System.out.println("hambatan total rangkaian paralel adalah : "+rt); 
                           inputValid = true;
                           break;
             /* jika nilai rangkaian adalah "paralel" maka akan masuk ke kondisi nested loop dari for dan do-while
              * di peruluangan for yang dimana i dari 1 sampai N (jumlah resistor)             
              * melaksanakan loop do-while yang meminta pengguna memasukkan nilai resistor ke i(iterasi) dan 
              * akan disimpan ke variabel r, jika nilai yang dimasukkan bernilai lebih kecil atau sama dengan 0
              * maka program akan meminta pengguna untuk memasukkan kembali nilai hingga nilai lebih besar dari 0
              * setelah itu rt(rangkaian total) += (1/r), dan setelah keluar dari perulangan for, setelah itu menghitung rt = (1/rt)
              * dan tampilkan hambatan total rangkaian paralel dan menampilkan variabel rt(rangkaian total)
              * dan ubah ekspresi boolean variable inputValid menjadi true, lalu hentikan switch
              */
            default : System.out.println("input rangkaian dengan benar! (seri/paralel)");
                      break;
            // jika tidak ada nilai yang cocok,maka akan menampilkan "input rangkaian dengan benar! (seri/pararel" lalu hentikan switch
                }
        }
    }
}//Akhir dari class nomor1
