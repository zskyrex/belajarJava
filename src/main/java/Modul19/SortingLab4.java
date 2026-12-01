/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;
//class SortingLab4 berada di package Modul19
import java.util.Arrays;
//memanggil class Arrays
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
//@author Richard
public class SortingLab4 {
     static void bubbleSort(String[] data) {
        //method bubbleSort dengan paramater array data
        int n = data.length;
        //deklarasi variabel bilangan bulat n yang diisi dengan panjang array data
        System.out.println("Bubble Sort");
        //menampilkan teks judul Bubble Sort
        System.out.println("Data awal : " + Arrays.toString(data));
        //menampilkan kondisi elemen awal pada array data
        for (int i = 0; i < n-1; i++) {
            //perulangan akan dilakukan selama i kurang dari n - 1, lalu menambah nilai i pada setiap perulangan
            boolean swapped = false;
            //deklarasi dan inisialisasi variabel boolean swapped bernilai false
            System.out.println("Pass ke " + (i + 1) + " : ");
            //perintah ini menampilkan nomor tahap pass yang sedang berjalan yang dimulai dari 1
            for (int j = 0; j < n-1-i; j++) {
                //perulangan akan dilakukan selama j kurang dari n - 1 - i, lalu menambah nilai j pada setiap perulangan
                if (data[j].compareTo(data[j+1]) > 0){
                    //jika nilai elemen array pada indeks ke-j lebih besar dari nilai elemen array pada data indeks ke-j+1 maka,
                    //menambahkan variabel comparison sebesar 1 jika ada data yang dibandingkan
                    String temp = data[j];
                    data[j] = data[j+1];
                    data[j+1] = temp;
                    //proses swapping untuk menukar posisi elemen pada array data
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
            }//menghentikan perulangan lebih awal jika tidak ada pertukaran data
            System.out.println();
        }
        System.out.println();
    }
    static void selectionSort(String[] data) {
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
                if (data[j].compareToIgnoreCase(data[minIndex]) < 0) {
                    //menambahkan variabel comparison sebesar 1 jika ada data yang dibandingkan
                    minIndex = j;
                    //memperbarui nilai minIndex jika terdapat elemen nilai yang lebih kecil dari data indeks ke-minIndex
                }
            }//perulangan untuk mencari indeks dengan nilai paling kecil pada sisa array yang belum terurut
                String temp = data[i];
                data[i] = data[minIndex];
                data[minIndex] = temp;
            //proses pertukaran 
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
        System.out.println();
    }
    static void insertionSort(String[] data) {
        //method insertionSort dengan paramater array data
        System.out.println("Insertion Sort");
        //menampilkan teks judul Insertion Sort
        System.out.println("Data awal : " + Arrays.toString(data));
        //menampilkan kondisi elemen awal pada array data
        for (int i = 1; i < data.length; i++) {
            //perulangan akan dilakukan selama i kurang dari panjang array data, lalu menambah nilai i pada setiap perulangan
            String key = data[i];
            //deklarasi dan inisialisasi variabel string key bernilai elemen array data indeks ke-i
            int j = i - 1;
            //deklarasi dan inisialisasi variabel integer j bernilai i-1
            System.out.print("Pass ke " + i + " : ");
            //perintah ini menampilkan nomor tahap pass yang sedang berjalan
            while (j >= 0 && data[j].compareTo(key)> 0) {
                data[j + 1] = data[j];
                j--;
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
        System.out.println();
    }
    static void printArray(String[] a, String[] b, String[] c) {
        //method printArray dengan paramater array a,b,c
        System.out.println("Bubble      : " + Arrays.toString(a));
        //menampilkan hasil pengurutan array menggunakan algoritma Bubble sort
        System.out.println("Selection   : " + Arrays.toString(b));
        //menampilkan hasil pengurutan array menggunakan algoritma Selection sort
        System.out.println("Insertion   : " + Arrays.toString(c));
        //menampilkan hasil pengurutan array menggunakan algoritma Insertion sort
    }
    public static void main(String[] args) {
        String[] data = new String[5];
        //deklarasi dan memesan ruang array data sepanjang 5(0-4)
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < data.length; i++) {
            System.out.print("Masukkan elemen array ke "+(i+1)+" : ");
            data[i] = input.nextLine().toLowerCase();
        }//meminta pengguna mengisi elemen pada array data
        String[] a = data.clone();
        String[] b = data.clone();
        String[] c = data.clone();
        //menduplikasi array data ke array a, b, dan c agar masing-masing metode mendapat data awal yang sama
        bubbleSort(a);
        selectionSort(b);
        insertionSort(c);
        //memanggil method pengurutan untuk masing-masing algoritma
        printArray(a, b, c);
        //menampilkan hasil akhir pengurutan dari ketiga algoritma.
    }
}
