/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import java.util.Scanner;

/**
 *
 * @author lpmmc
 */
public class Practica16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String actual , out = "";
        int sum = 0, num;
        
        System.out.println("Ingresa las cifras, ingresa un numero negativo para terminar el programa");
        
        do {
            actual = sc.nextLine();
            num = Integer.parseInt(actual);
            
            if( num <= 0){
                break;
            }
            
            for (int i = 0; i < actual.length(); i++) {
                
               sum += Integer.parseInt(actual.substring(i,i+1));
               out += actual.substring(i,i+1) + " + ";
                
            }
            
            out = out.substring(0, out.length()-3);
            out+=" = "+  sum + "\n";
            sum = 0;
            
        } while (num>0);
        
        System.out.println(out);
    }
}
