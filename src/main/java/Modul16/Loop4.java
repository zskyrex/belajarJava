/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;

/**
 *
 * @author Richard
 */
public class Loop4 {
    public static void main(String[] args) {
        for (int j = 1; j <= 10 ; j+=2) {
            for (int k = 8; k >= j; k-=2) {
                System.out.print(" ");      
            }
             for (int i = 1; i <= j; i++) {
                System.out.print("*");  
          }System.out.println(""); 
        } 
    }
}

