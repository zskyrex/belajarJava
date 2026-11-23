/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
import java.util.Scanner;
/**
 *
 * @author Richard
 */
public class perkalian {
    public static void main(String[] args) {
        int N;
        
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai N : ");
        N = input.nextInt();
        
        for (int i = 1 ; i <= N ; i++) {
            for (int j = 1; j <= N; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println( );
        }
    }
}
