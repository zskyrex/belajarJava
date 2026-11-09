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
public class tebakAngka {
    public static void main(String[] args) {
    int bilUser, kalah = 0, nyawa = 10;
    int bilKom =(int) (100* Math.random()+1);
    
    Scanner input = new Scanner(System.in);
    
    do {
        System.out.println("Kesempatan tersisa : "+nyawa+"/10");
        System.out.print("Tebak angka 1 - 100 : ");
        bilUser = input.nextInt();
        
        if (bilUser > bilKom){
            System.out.println("Terlalu besar!");
            nyawa--;
        } else if (bilUser < bilKom) {
            System.out.println("Terlalu kecil!");
            nyawa--;
        } else if (bilUser == bilKom){
            System.out.println("");
            System.out.println("Anda menang!, angka nya adalah " + bilKom);
            break;
        }  
    }while (kalah < nyawa);
        System.out.println("");
       if  (nyawa == 0)
            System.out.println("Anda kalah!");
    }
}
