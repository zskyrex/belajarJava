/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
//class statProb terletak di package Modul14
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
// @author Richard Fernando 265314027
public class statProb { //Awal dari class statProb
     public static void main(String[] args) {
        int i = 1, n;
        //deklarasi variabel bilangan bulat dari i = 1 dan n;
        double data,rataRata, varians, deviasi ,rentang;
        //deklarasi variabel bilangan rill dari data, rataRata, varians, deviasi, dan rentang
        double jumlah = 0,jumlahKuadrat = 0, max = 0, min = 0;
        //deklarasi variabel bilangan rill dengan inisialisasi nilai 0 
        //dari jumlah, jumlahKuadrat, max, dan min
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Banyak data yang akan diproses = ");
        //meminta pengguna untuk memasukkan banyak data yang akan diproses
        n = input.nextInt();
        //banyak data akan disimpan di variabel n
        while (i <= n) {
        /*memakai perulangan while yang dimana pernyataan akan terus dikerjakan selama ekspresi 
         *boolean yang mengikuti perintah while bernilai ‘true’, tetapi jika ekspresi boolean ini bernilai 
         *‘false’ maka compiler langsung menuju ke perintah setelah blok pernyataan tersebut. 
         */
            System.out.print("Data ke "+i+ " : ");
            //meminta pengguna memasukkan data sebanyak n(banyaknya data)
            data = input.nextDouble();
            //data yang dimasukkan akan disimpan di variabel data
            jumlah = jumlah + data;
            //menghitung jumlah dengan jumlah ditambah data yang dimasukkan
            jumlahKuadrat = jumlahKuadrat + (data * data);
            //menghitung jumlah kuadrat dengan jumlah kuadrat ditambah data kuadrat 
            if  (i == 1){
                //jika nilai i sama dengan 1
                max = data;
                //data pertama langsung dijadikan nilai awal max
            } else if ( data > max){
                //jika bukan data pertama dan data lebih besar dari max
                max = data;
                //nilai max diperbarui dengan data yang baru
            }
            if  (i == 1){
                //jika nilai i sama dengan 1
                min = data;
                //data pertama langsung dijadikan nilai awal min
            } else if ( data < min){
                //jika bukan data pertama dan data lebih kecil dari min
                min = data;
                //nilai min diperbarui dengan data yang baru
            }
            i++;
            /*increment atau penambahan pada variabel i agar program
             *dapat berhenti ketika telah mencapai iterasi n(banyak data yang dimasukkan) 
             */
        }
     rataRata = jumlah/n;
     //menghitung rata rata data dengan  membagi jumlah dan banyak data(n)
     rentang = (max - min);
     //menghitung rentang dengan data terbesar dikurangi data terkecil
     varians = (jumlahKuadrat - (n * (rataRata*rataRata))) / n;
     //menghitung varians dengan (jumlahKuadrat - (banyak data (n) * rataRata²)) / banyak data (n)
     deviasi = Math.sqrt(varians);
     //menghitung standar deviasi dengan mengakarkan varians
     System.out.println("");
     //untuk menampilkan baris kosong sebagai pemisah 
     System.out.println("Rata - rata data adalah : "+rataRata);
     //perintah ini akan menampilkan rata rata data dengan menampilkan nilai dari variabel rataRata
     System.out.println("Rentang data adalah     : "+rentang);
     //perintah ini akan menampilkan rentang data dengan menampilkan nilai dari variabel rentang
     System.out.println("Data terkecil adalah    : "+min);
     //perintah ini akan menampilkan data terkecil dengan menampilkan nilai dari variabel min
     System.out.println("Data terbesar adalah    : "+max);
     //perintah ini akan menampilkan data terbesar dengan menampilkan nilai dari variabel max
     System.out.println("Varians                 : "+varians);
     //perintah ini akan menampilkan Varians dengan  menampilkan nilai dari variabel varians
     System.out.println("Deviasi standar         : "+deviasi);
     //perintah ini akan menampilkan standar deviasi dengan menampilkan nilai dari variabel deviasi
    }
}//Akhir dari class statProb
