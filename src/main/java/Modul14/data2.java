/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;
/**
 *
 * @author Richard
 */
public class data2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan data :");
        int N = input.nextInt();
        while (N <= 0){
            System.out.print("Masukkan data yang lebih dari 0 :");
            N = input.nextInt();
    }
    }
}
