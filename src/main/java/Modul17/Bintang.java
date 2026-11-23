/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17;

/**
 *
 * @author Richard
 */
public class Bintang {
    public static void main(String[] args) {
        bintang (5);
        bintang (7);
        bintang (10);
    }
    static void bintang(int n) {
        System.out.println(n+" Bintang");
        for (int i = 1; i < n; i++) {
            System.out.print("*");
        }System.out.println("");
    }
}
