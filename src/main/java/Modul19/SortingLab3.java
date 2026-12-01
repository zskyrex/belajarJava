/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;
//class SortingLab3 berada di package Modul19
import java.util.Arrays;
//memanggil class Arrays
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard
public class SortingLab3 {
    static void bubbleSort(int[] data, int comparison, int swap) {
        //method bubbleSort dengan paramater array data
        int n = data.length;
        //deklarasi variabel bilangan bulat n yang diisi dengan panjang array data
        System.out.println("Bubble Sort");
        //menampilkan teks judul Bubble Sort
        System.out.println("Data awal : " + Arrays.toString(data));
        //menampilkan kondisi elemen awal pada array data
        for (int i = 0; i < n - 1; i++) {
            //perulangan akan dilakukan selama i kurang dari n - 1, lalu menambah nilai i pada setiap perulangan
            boolean swapped = false;
            //deklarasi dan inisialisasi variabel boolean swapped bernilai false
            System.out.println("Pass ke " + (i + 1) + " : ");
            //perintah ini menampilkan nomor tahap pass yang sedang berjalan yang dimulai dari 1
            for (int j = 0; j < n - 1 - i; j++) {
                //perulangan akan dilakukan selama j kurang dari n - 1 - i, lalu menambah nilai j pada setiap perulangan
                comparison += 1;
                //menambahkan variabel comparison sebesar 1 setiap evaluasi data
                if (data[j] > data[j + 1]) {
                    //jika nilai elemen array pada indeks ke-j lebih besar dari nilai elemen array pada data indeks ke-j+1 maka,
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    //proses swapping untuk menukar posisi elemen pada array data
                    swap += 1;
                    //menambahkan variabel swap sebesar 1 jika ada data yang mengalami pertukaran
                    swapped = true;
                    //mengubah nilai swapped menjadi true
                    //menandakan bahwa terjadi pertukaran data pada iterasi ini
                }
                System.out.print("[");
                for (int k = 0; k < n; k++) {
                    System.out.print(data[k]);
                    if (k < n - 1) {
                        //menambahkan koma pemisah selama bukan elemen terakhir
                        System.out.print(", ");
                    }
                }
                System.out.print("]");
                System.out.println();
            }//menampilkan kondisi elemen array data setelah satu pass selesai
            if (!swapped) {
                break;
            }
            //menghentikan perulangan lebih awal jika tidak ada pertukaran data
            System.out.println();
        }
        System.out.println("Comparison yang terjadi : " + comparison);
        System.out.println("Swap yang terjadi       : " + swap);
        //perintah ini menampilkan total perbandingan dan pertukaran yang terjadi
        System.out.println();
    }
    static void selectionSort(int[] data, int comparison, int swap) {
        //method selectionSort dengan paramater array data
        int n = data.length;
        //deklarasi variabel bilangan bulat n yang diisi dengan panjang array data
        System.out.println("Selection Sort");
        //menampilkan teks judul Selection Sort
        System.out.println("Data awal : " + Arrays.toString(data));
        //menampilkan kondisi elemen awal pada array data
        for (int i = 0; i < n - 1; i++) {
            //perulangan akan dilakukan selama i kurang dari n - 1, lalu menambah nilai i pada setiap perulangan
            int minIndex = i;
            //deklarasi dan inisialisasi variabel integer minIndex bernilai i
            System.out.print("Pass ke " + (i + 1) + " : ");
            //perintah ini menampilkan nomor tahap pass yang sedang berjalan yang dimulai dari 1
            for (int j = i + 1; j < n; j++) {
                 comparison += 1;
                //menambahkan variabel comparison sebesar 1 setiap evaluasi data
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                    //memperbarui nilai minIndex jika terdapat elemen nilai yang lebih kecil dari data indeks ke-minIndex
                }
            }//perulangan untuk mencari indeks dengan nilai paling kecil pada sisa array yang belum terurut
            if (minIndex != i) {
                int temp = data[i];
                data[i] = data[minIndex];
                data[minIndex] = temp;
                swap += 1;
                //menambahkan variabel swap sebesar 1 jika ada data yang mengalami pertukaran
            }//proses pertukaran pada indeks ke-i dengan elemen terkecil jika posisinya berbeda
            System.out.print("[");
            for (int j = 0; j < n; j++) {
                System.out.print(data[j]);
                if (j < n - 1) {
                    //menambahkan koma pemisah selama bukan elemen terakhir
                    System.out.print(", ");
                }
            }
            System.out.print("]");
            System.out.println();
        }//menampilkan kondisi elemen array data setelah satu pass selesai
        System.out.println("Comparison yang terjadi : " + comparison);
        System.out.println("Swap yang terjadi       : " + swap);
        //perintah ini menampilkan total perbandingan dan pertukaran yang terjadi

        System.out.println();
    }
    static void insertionSort(int[] data, int shift, int comparison) {
        //method insertionSort dengan paramater array data
        System.out.println("Insertion Sort");
        //menampilkan teks judul Insertion Sort
        System.out.println("Data awal : " + Arrays.toString(data));
        //menampilkan kondisi elemen awal pada array data
        for (int i = 1; i < data.length; i++) {
            //perulangan akan dilakukan selama i kurang dari panjang array data, lalu menambah nilai i pada setiap perulangan
            int key = data[i];
            //deklarasi dan inisialisasi variabel integer key bernilai elemen array data indeks ke-i
            int j = i - 1;
            //deklarasi dan inisialisasi variabel integer j bernilai i-1
            System.out.print("Pass ke " + i + " : ");
            //perintah ini menampilkan nomor tahap pass yang sedang berjalan
            while (j >= 0) {
                comparison += 1;
                //menambahkan variabel comparison sebesar 1 setiap evaluasi data
                if (data[j] > key) {
                    data[j + 1] = data[j];
                    shift += 1;
                //menambahkan variabel shift sebesar 1 jika ada data yang mengalami pergeseram   
                    j--;
                }else {
                    break;
                }//menghentikan pencarian karena elemen kiri sudah tidak lebih besar dari key
            }//perulangan yang dilakukan untuk menyisipkan nilai yang lebih kecil ke kiri dan geser nilai kirinya ke kanan
            data[j + 1] = key;
            //menjadikan indeks j selanjutnya menjadi key
            System.out.print("[");
            for (int k = 0; k < data.length; k++) {
                System.out.print(data[k]);
                if (k < data.length - 1) {
                    //menambahkan koma pemisah selama bukan elemen terakhir
                    System.out.print(", ");
                }
            }
            System.out.print("]");
            System.out.println();
        }//menampilkan kondisi elemen array data setelah satu pass selesai
        System.out.println("Comparison yang terjadi : " + comparison);
        System.out.println("Shift yang terjadi      : " + shift);
        //perintah ini menampilkan total perbandingan dan pergeseran yang terjadi
        System.out.println();
    }
    static void printArray(int[] a, int[] b, int[] c) {
        //method printArray dengan paramater array a,b,c
        System.out.println("Bubble      : " + Arrays.toString(a));
        //menampilkan hasil pengurutan array menggunakan algoritma Bubble sort
        System.out.println("Selection   : " + Arrays.toString(b));
        //menampilkan hasil pengurutan array menggunakan algoritma Selection sort
        System.out.println("Insertion   : " + Arrays.toString(c));
        //menampilkan hasil pengurutan array menggunakan algoritma Insertion sort
    }
    public static void main(String[] args) {
        int n;
        //deklarasi variabel integer n
        int[] data;
        //deklarasi integer array data
        Scanner input = new Scanner(System.in);
        //untuk membaca input dari pengguna
        do {
            System.out.print("Masukkan panjang array : ");
            n = input.nextInt();
        }while (n <= 0);
        //meminta pengguna memasukkan panjang array data
        //dan jika panjang yang dimasukkan lebih kecil atau sama dengan 0
        data = new int[n];
        //memesan ruang array data sebanyak n
        for (int i = 0; i < data.length; i++) {
            System.out.print("Masukkan elemen array ke "+(i+1)+" : ");
            data[i] = input.nextInt();
        }//meminta pengguna mengisi elemen pada array data\
        int[] a = data.clone();
        int[] b = data.clone();
        int[] c = data.clone();
        //menduplikasi array data ke array a, b, dan c agar masing-masing metode mendapat data awal yang sama
        int comparison = 0;
        int swap = 0;
        int shift = 0;
        //deklarasi dan inisialisasi variabel integer comparison, swap, dan shift bernilai 0
        bubbleSort(a, swap, comparison);
        selectionSort(b, swap, comparison);
        insertionSort(c, shift, comparison);
        //memanggil method pengurutan untuk masing-masing algoritma
        printArray(a, b, c);
        //menampilkan hasil akhir pengurutan dari ketiga algoritma.
    }
}
