/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;
//class SortingLab2 berada di package Modul19
import java.util.Arrays;
//memanggil class Arrays
// @author Richard

public class SortingLab2 {

    static void bubbleSort(int[] data) {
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
            for (int j = 0; j < n - 1 - i; j++) {
                //perulangan akan dilakukan selama j kurang dari n - 1 - i, lalu menambah nilai j pada setiap perulangan
                if (data[j] > data[j + 1]) {
                    //jika nilai elemen array pada indeks ke-j lebih besar dari nilai elemen array pada data indeks ke-j+1 maka,
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    //proses swapping untuk menukar posisi elemen pada array data
                    swapped = true;
                    //mengubah nilai swapped menjadi true
                    //menandakan bahwa terjadi pertukaran data pada iterasi ini
                }
                printArray(i + 1, data);
                //memanggil method untuk menampilkan kondisi elemen array data setelah satu pass selesai
            }
            if (!swapped) {
                break;
            }
            //menghentikan perulangan lebih awal jika tidak ada pertukaran data
            System.out.println();
        }
        System.out.println();
    }

    static void selectionSort(int[] data) {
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
            for (int j = i + 1; j < n; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                    //memperbarui nilai minIndex jika terdapat elemen nilai yang lebih kecil dari data indeks ke-minIndex
                }
            }//perulangan untuk mencari indeks dengan nilai paling kecil pada sisa array yang belum terurut
            if (minIndex != i) {
                int temp = data[i];
                data[i] = data[minIndex];
                data[minIndex] = temp;
            }
            printArray(i + 1, data);
            //memanggil method untuk menampilkan kondisi elemen array data setelah satu pass selesai
        }
        System.out.println();
    }

    static void insertionSort(int[] data) {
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
            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }//perulangan yang dilakukan untuk menyisipkan nilai yang lebih kecil ke kiri dan geser nilai kirinya ke kanan
            data[j + 1] = key;
            //menjadikan indeks j selanjutnya menjadi key
            printArray(i, data);
            //memanggil method untuk menampilkan kondisi elemen array data setelah satu pass selesai
        }
        System.out.println();
    }

    static void printArray(int pass, int[] data) {
        //method printArray dengan paramater pass, array data
        System.out.println("Pass ke " + pass + " : " + Arrays.toString(data));
        //menampilkan nomor tahap pass yang sedang berjalan 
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
        int[] data = {5, 1, 4, 2, 8};
        //deklarasi dan inisialisasi array data yang akan diurutkan
        int[] a = data.clone();
        int[] b = data.clone();
        int[] c = data.clone();
        //menduplikasi array data ke array a, b, dan c agar masing-masing metode mendapat data awal yang sama
        bubbleSort(a);
        selectionSort(b);
        insertionSort(c);
        //memanggil method pengurutan untuk masing-masing algoritma
        printArray(a, b, c);
        //menampilkan hasil akhir pengurutan dari ketiga algoritma.
    }
}
