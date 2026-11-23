/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
//class Modul18_nomor6 terletak di package Modul18
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
// @author Richard Fernando 265314027
public class Modul18_nomor6 { //Awal dari class Modul18_nomor6
    static int N;
    //deklarasi variabel global bilangan bulat N untuk menyimpan jumlah siswa
    static String[] nim, nama;
    //deklarasi variabel global array String untuk nim dan nama
    static double[] us1, us2, uas, totalNil;
    //deklarasi variabel global array bilangan real untuk nilai us1, us2, uas, dan totalNil
    static char[] finalNil;
    //deklarasi variabel global array karakter untuk finalNil
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        System.out.print("Masukkan jumlah mahasiswa siswa (minimal 10) :");
        //perintah ini menampilkan Masukkan jumlah siswa (minimal 10)
        N = input.nextInt();
        //jumlah data yang dimasukkan akan disimpan di variabel N
        
        nim = new String[N];
        //memesan ruang array nim bertipe String yang dapat memuat N data
        nama = new String[N];
        //memesan ruang array nama bertipe String yang dapat memuat N data
        us1 = new double[N];
        //memesan ruang array us1 bertipe bilangan real yang dapat memuat N data
        us2 = new double[N];
        //memesan ruang array us2 bertipe bilangan real yang dapat memuat N data
        uas = new double[N];
        //memesan ruang array uas bertipe bilangan real yang dapat memuat N data
        totalNil = new double[N];
        //memesan ruang array totalNil bertipe bilangan real yang dapat memuat N data
        finalNil = new char[N]; 
        //memesan ruang array finalNil bertipe karakter yang dapat memuat N data
        
        bacaData();
        //memanggil method bacaData untuk meminta input seluruh data mahasiswa
        totalNil();
        //memanggil method totalNil untuk menghitung nilai akhir dan konversi nilai huruf
        tabelNilai();
        //memanggil method tabelNilai untuk mencetak daftar nilai sesuai urutan input
        bubbleSortNilai();
        //memanggil method bubbleSortNilai untuk mengurutkan data 
        tabelTerbaik();
        //memanggil method tabelTerbaik untuk mencetak daftar nilai urut dari nilai tertinggi ke terendah 
    }
    static void bacaData() {
        //deklarasi method void bacaData untuk membaca input data setiap mahasiswa
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna 
        for (int i = 0; i < nim.length; i++) {
        //perulangan akan dilakukan selama i kurang dari panjang array nim, lalu menambah nilai i pada setiap perulangan
            System.out.println("Data mahasiswa ke " + (i + 1));
            //menampilkan urutan data mahasiswa ke-(i+1) karena indeks array dimulai dari 0
            System.out.print("NIM               : ");
            //perintah ini menampilkan label input NIM
            nim[i] = input.nextLine();
            //membaca input teks NIM dan menyimpannya ke dalam array nim pada indeks ke-i
            System.out.print("Nama              : ");
            //meminta pengguna memasukan nama
            nama[i] = input.nextLine();
            //nama yang dimasukkan akan disimpan di dalam array nama pada indeks ke-i
            System.out.print("Nilai US1 (0-100) : ");
            //meminta pengguna memasukan nilai US1
            us1[i] = input.nextDouble();
            //nilai yang dimasukkan akan disimpan di dalam array us1 pada indeks ke-i
            System.out.print("Nilai US2 (0-100) : ");
            //meminta pengguna memasukan nilai US2
            us2[i] = input.nextDouble();
            //nilai yang dimasukkan akan disimpan di dalam array us2 pada indeks ke-i
            System.out.print("Nilai UAS (0-100) : ");
            //meminta pengguna memasukan nilai UAS
            uas[i] = input.nextDouble();
            //nilai yang dimasukkan akan disimpan di dalam array uas pada indeks ke-i
            System.out.println();
            //untuk membuat baris baru sebagai pemisah antar input mahasiswa
            input.nextLine();
            //membersihkan sisa karakter newline (enter) di buffer sebelum membaca nextLine() pada iterasi berikutnya
        }
    }
    static void totalNil() {
        //deklarasi method void totalNil untuk menghitung nilai total dan menentukan nilai huruf 
        for (int i = 0; i < totalNil.length; i++) {
            //perulangan akan dilakukan selama i kurang dari panjang array totalNil, lalu menambah nilai i pada setiap perulangan
            totalNil[i] = (0.3 * us1[i]) + (0.3 * us2[i]) + (0.4 * uas[i]);
            //menghitung nilai total dengan bobot 30% US1, 30% US2, dan 40% UAS lalu menyimpannya ke indeks ke-i
            if (80 <= totalNil[i] && 100 >= totalNil[i]) {
            //jika totalNil pada indeks ke-i berada di rentang 80 sampai 100 maka,
                finalNil[i] = 'A';
                //menyimpan karakter 'A' pada array finalNil indeks ke-i
            } else if (65 <= totalNil[i] && 80 > totalNil[i]) {
            //jika totalNil pada indeks ke-i berada di rentang 65 sampai kurang dari 80 maka,
                finalNil[i] = 'B';    
                //menyimpan karakter 'B' pada array finalNil indeks ke-i
            } else if (55 <= totalNil[i] && 65 > totalNil[i]) {
            //jika totalNil pada indeks ke-i berada di rentang 55 sampai kurang dari 65 maka,
                finalNil[i] = 'C';
                //menyimpan karakter 'C' pada array finalNil indeks ke-i
            } else if (45 <= totalNil[i] && 55 > totalNil[i]) {
            //jika totalNil pada indeks ke-i berada di rentang 45 sampai kurang dari 55 maka,
                finalNil[i] = 'D';
                //menyimpan karakter 'D' pada array finalNil indeks ke-i
            } else {
            //jika tidak memenuhi semua kondisi di atas (kurang dari 45) maka,
                finalNil[i] = 'E';
                //menyimpan karakter 'E' pada array finalNil indeks ke-i
            }   
        } 
    }
    static void tabelNilai() {
        //deklarasi method void tabelNilai untuk menampilkan tabel daftar nilai mahasiswa sesuai urutan input
        System.out.println("Daftar Nilai Mahasiswa TI USD");
        //perintah ini menampilkan judul tabel daftar nilai
        System.out.println("==========================================================================");
        //perintah ini menampilkan garis pemisah bagian atas tabel
        System.out.println("No.\tNIM\t\tNama\t\tUS1\tUS2\tUAS\tTotal\tFinal");
        //perintah ini menampilkan header kolom tabel menggunakan tab (\t) sebagai pemisah jarak
        System.out.println("--------------------------------------------------------------------------");
        //perintah ini menampilkan garis pemisah header dengan isi data tabel
        
        for (int i = 0; i < nim.length; i++) {
        //perulangan akan dilakukan selama i kurang dari panjang array nim, lalu menambah nilai i pada setiap perulangan
            System.out.println((i + 1) + ".\t" + nim[i] + "\t\t" + nama[i] + "\t\t" + us1[i] + "\t" + us2[i] + "\t" + uas[i] + "\t" + totalNil[i] + "\t" + finalNil[i]);
            //perintah ini menampilkan seluruh data mahasiswa pada indeks ke-i dalam satu baris tabel
        }
        System.out.println("==========================================================================");
        //perintah ini menampilkan garis penutup bagian bawah tabel
    }
    static void bubbleSortNilai() {
        //deklarasi method void bubbleSortNilai untuk mengurutkan seluruh data mahasiswa berdasarkan totalNil dari terkecil ke terbesar
        int n = totalNil.length;
        //deklarasi variabel bilangan bulat n yang diisi dengan panjang array totalNil
        for (int i = 0; i < n - 1; i++) {
        //perulangan luar sebanyak n-1 kali untuk tahapan pengurutan
            for (int j = 0; j < n - (i + 1); j++) {
            //perulangan dalam untuk membandingkan nilai elemen yang bersebelahan hingga batas elemen yang belum terurut
                if (totalNil[j] > totalNil[j + 1]) {
                //jika nilai elemen array totalNil pada indeks ke-j lebih besar dari indeks ke-(j+1) maka,
                    double tempNil = totalNil[j];
                    totalNil[j] = totalNil[j + 1];
                    totalNil[j + 1] = tempNil;
                    //proses swapping untuk menukar posisi elemen pada array totalNil
                    
                    String tempNim = nim[j];
                    nim[j] = nim[j + 1];
                    nim[j + 1] = tempNim;
                    //proses swapping untuk menukar posisi elemen pada array nim agar tetap sinkron dengan nilainya
                    
                    String tempNama = nama[j];
                    nama[j] = nama[j + 1];
                    nama[j + 1] = tempNama;
                    //proses swapping untuk menukar posisi elemen pada array nama agar tetap sinkron
                    
                    double tempUs1 = us1[j];
                    us1[j] = us1[j + 1];
                    us1[j + 1] = tempUs1;
                    //proses swapping untuk menukar posisi elemen pada array us1 agar tetap sinkron
                    
                    double tempUs2 = us2[j];
                    us2[j] = us2[j + 1];
                    us2[j + 1] = tempUs2;
                    //proses swapping untuk menukar posisi elemen pada array us2 agar tetap sinkron
                    
                    double tempUas = uas[j];
                    uas[j] = uas[j + 1];
                    uas[j + 1] = tempUas;
                    //proses swapping untuk menukar posisi elemen pada array uas agar tetap sinkron
                    
                    char tempFin = finalNil[j];
                    finalNil[j] = finalNil[j + 1];
                    finalNil[j + 1] = tempFin;
                    //proses swapping untuk menukar posisi elemen pada array finalNil agar tetap sinkron
                }
            }
        }
    }
    static void tabelTerbaik() {
        //deklarasi method void tabelTerbaik untuk menampilkan tabel daftar nilai yang diurutkan dari nilai tertinggi ke terendah
        System.out.println();
        //untuk membuat baris baru sebagai pemisah dari tabel sebelumnya
        System.out.println("Daftar Nilai Mahasiswa TI USD Urut Terbaik");
        //perintah ini menampilkan judul tabel daftar nilai terbaik
        System.out.println("==========================================================================");
        //perintah ini menampilkan garis pemisah bagian atas tabel
        System.out.println("No.\tNIM\t\tNama\t\tUS1\tUS2\tUAS\tTotal\tFinal");
        //perintah ini menampilkan header kolom tabel menggunakan tab (\t)
        System.out.println("--------------------------------------------------------------------------");
        //perintah ini menampilkan garis pemisah header dengan isi data tabel
        for (int i = 0; i < nim.length; i++) {
            //perulangan akan dilakukan selama i kurang dari panjang array nim, lalu menambah nilai i pada setiap perulangan
            System.out.println((i + 1) + ".\t" + nim[nim.length - 1 - i] + "\t\t" + nama[nim.length - 1 - i] + "\t\t" + us1[nim.length - 1 - i] + "\t" + us2[nim.length - 1 - i] + "\t" + uas[nim.length - 1 - i] + "\t" + totalNil[nim.length - 1 - i] + "\t" + finalNil[nim.length - 1 - i]);
            //menampilkan data mahasiswa dimulai dari indeks paling akhir (nim.length-1-i) agar tercetak dari nilai tertinggi ke terendah
        }
        System.out.println("==========================================================================");
        //perintah ini menampilkan garis penutup bagian bawah tabel
    }
}//Akhir dari class Modul18_nomor6
