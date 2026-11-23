/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;
//class SortingLab berada di package Modul19
import java.util.Arrays; 
//
//@author Richard
public class SortingLab {//Awal dari clss SortingLab
    static void bubbleSort(int[] data) {
    //method bubbleSort dengan paramater array data
        int n = data.length;
        //deklarasi variabel bilangan bulat n yang diisi dengan panjang array data
        System.out.println("Bubble Sort");
        //menampilkan teks Bubble Sort
        System.out.println("Data awal : "+Arrays.toString(data));
        //Menampilkan kondisi elemen awal pada array data
        for (int i = 0; i < n - 1; i++) {
        //perulangan akan dilakukan selama i kurang dari n - 1, lalu menambah nilai i pada setiap perulangan
            boolean swapped = false;
            //
            System.out.println("Pass ke "+(i+1)+" : ");
            for (int j = 0; j < n-1-i; j++) {
                 if (data[j] > data[j+1]){
                     int temp = data[j];
                     data[j] = data[j+1];
                     data [j+1] = temp;
                     swapped = true;
                 }
            System.out.print("[");
            for (int k = 0; k < n; k++) {
                System.out.print(data[k]);
                if (k < n-1){
                    System.out.print(", ");
                }
              }System.out.print("]");
            System.out.println(); 
            }
            if (!swapped) break;
            System.out.println();
        }
        System.out.println();
    }
    
    static void selectionSort(int[] data) {
        int n = data.length;
        System.out.println("Selection Sort");
        System.out.println("Data awal : "+Arrays.toString(data));
        for (int i = 0; i < n-1; i++) {
            int minIndex = i;
            System.out.print("Pass ke "+(i+1)+" : ");
            for (int j = i+1; j < n; j++) {
                if (data[j] < data[minIndex]){
                    minIndex = j;
                }
            }
            if (minIndex !=i){
                int temp = data[i];
                data[i] = data [minIndex];
                data[minIndex] = temp;
            }
            System.out.print("[");
            for (int j = 0; j < n; j++) {
                System.out.print(data[j]);
                if (j < n-1){
                    System.out.print(", ");
                }
            }System.out.print("]");
        System.out.println(); 
        }
     System.out.println();
    }  
    static void insertionSort(int[] data) {
        System.out.println("Insertion Sort");
        System.out.println("Data awal : "+Arrays.toString(data));
        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;
            System.out.print("Pass ke "+i+" : ");
            while (j >= 0 && data [j] > key){
                data[j+1] = data[j];
                j--;
            }
            data[j+1] = key;
            System.out.print("{");
            for (int k = 0; k < data.length; k++) {
                System.out.print(data[k]);   
                if (k < data.length-1){
                    System.out.print(", ");
                }
            }System.out.print("]");
         System.out.println();
        }
        System.out.println();
    }
    
    static void printArray(int[] a, int[] b,int[] c) {
        System.out.println("Bubble      : "+Arrays.toString(a));
        System.out.println("Selection   : "+Arrays.toString(b));
        System.out.println("Inseertion  : "+Arrays.toString(c));
    }
    
    public static void main(String[] args) {
        int[] data = {5, 1, 4, 2, 8};
        int[] a = data.clone();
        int[] b = data.clone();
        int[] c = data.clone();
        bubbleSort(a);
        selectionSort(b);
        insertionSort(c);
        printArray(a,b,c);
    }
}
