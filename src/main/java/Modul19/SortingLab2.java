/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;
//class SortingLab berada di package Modul19
import java.util.Arrays;
// @author Richard

public class SortingLab2 {
 static void bubbleSort(int[] data) {
        int n = data.length;
        System.out.println("Bubble Sort");
        System.out.println("Data awal : "+Arrays.toString(data));
        for (int i = 0; i < n-1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n-1-i; j++) {
                 if (data[j] > data[j+1]){
                     int temp = data[j];
                     data[j] = data[j+1];
                     data [j+1] = temp;
                     swapped = true;
                 }
            }
            printArray(i + 1,data);
            if (!swapped) break;
        } 
        System.out.println();
    }
    
    static void selectionSort(int[] data) {
        int n = data.length;
        System.out.println("Selection Sort");
        for (int i = 0; i < n-1; i++) {
            int minIndex = i;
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
            printArray(i + 1, data);
        }
        System.out.println();
    }  
    static void insertionSort(int[] data) {
        System.out.println("Insertion Sort");
        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;
            while (j >= 0 && data [j] > key){
                data[j+1] = data[j];
                j--;
            }
            data[j+1] = key;
           printArray(i + 1, data);
        }
        System.out.println();
    }
    static void printArray(int pass, int[] data) {
        System.out.println("Pass ke "+ pass +" : "+Arrays.toString(data));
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
