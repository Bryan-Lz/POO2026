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
public class Practica18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String cad = sc.nextLine();
        int max = Integer.parseInt(sc.nextLine());
        
        String out = "";
        if(cad.length()<max){
            
            for (int i = 0; i < (max-cad.length()); i++) {
                out+="#";
            }
            out+=cad;
            System.out.println(out);

        }else{
            
            System.out.println(cad);
        }
        
    }
}
