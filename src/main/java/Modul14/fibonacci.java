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
public class fibonacci {
    public static void main(String[] args) {
        int N, N1= 0, N2=1, i = 0, hasil;
        Scanner input = new Scanner(System.in);
        do {
            System.out.print("Masukkan angka N :");
            N = input.nextInt();
            if (N < 0 )
                System.out.println("Masukkan angka lebih dari 0!");
        } while (N < 0);
        
        do {
            System.out.print(N1 +",");
            hasil = N1 + N2;
            N1 =  N2;
            N2 = hasil;
            i++;
        } while (i < N);
        
    }
}
