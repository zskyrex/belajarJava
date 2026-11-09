/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
//class nomor4 terletak di package Modul15
import java.util.Scanner;
//Berfungsi untuk memanggil scanner agar user bisa menginput jawaban
/**
 *
 * @author Richard Fernando 265314027
 */
public class nomor4 {//Awal dari class nomor4
    public static void main(String[] args) {
        double a,b,c,D,y,x1,x2;
        Scanner input = new Scanner(System.in);

        do{
        System.out.print("Masukkan nilai a : ");
        a = input.nextDouble();
        System.out.print("Masukkan nilai b : ");
        b = input.nextDouble();
        System.out.print("Masukkan nilai c : ");
        c = input.nextDouble();
        D = Math.pow(b,2) - (4*a*c);
        }while (D < 0);
 
        System.out.print("Masukkan nilai x-1 : ");
        x1 = input.nextDouble();
        System.out.print("Masukkan nilai x-2 : ");
        x2 = input.nextDouble();
        
        System.out.println("");
        System.out.println("Dari persamaan y = "+a+"x² + "+b+"x + "+c );
        System.out.println("Akar-akarnya adalah "+x1+" dan "+x2);
        System.out.println("Nilai y untuk beberapa x antara akar pertama dan kedua adalah");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("          x                                  y = "+a+"x² + "+b+"x + "+c+"             ");
        System.out.println("--------------------------------------------------------------------------");
        for (double i = x1 ; i <= x2; i += 0.25) {
            y =((a*Math.pow(x1,2)) + (b * i) + c);
            
        System.out.println("        "+i+"\t\t\t\t\t\t"+y+"                  ");  
        }
        System.out.println("---------------------------------------------------------------------------");
 
        
    }
}//Akhir dari class nomor4