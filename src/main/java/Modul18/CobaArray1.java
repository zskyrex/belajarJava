/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
import java.util.Scanner;
/**
 *
 * @author Richard
 */
public class CobaArray1 {
    public static void main(String[] args) {
        int[] hitung;
        hitung = new int [5];
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan 5 data bulat");
        for (int i = 0; i <= 4; i++) {
            System.out.print("Data ke "+ (i + 1) + " adalah : ");
            hitung[i] = input.nextInt();
        }
        System.out.println();
        for (int i = 0; i <= 4; i++) {
            System.out.println("Data ke "+(i+1)+" adalah "+hitung[4-i]);
        }
    }
}
