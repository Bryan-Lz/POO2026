/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import java.util.Scanner;

/**
 *
 * indexOf(), substring(), toUpperCase() y ciclos.
 */
public class Practica10 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String oracion = sc.nextLine();
        oracion = oracion.trim();
        
        int pos = oracion.indexOf(" ");
        int last = pos;
        int aux = 0;
        do {
            pos = oracion.indexOf(" ",last);
            last = pos+1;
            aux = pos!=-1 ? pos : aux;
        } while (pos!=-1);
        
        String may = oracion.substring(aux).toUpperCase();
        System.out.println(oracion.substring(0, aux) + may);
    }
}
