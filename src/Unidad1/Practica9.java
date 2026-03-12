/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import java.util.Scanner;

/**
 *
 * indexOf(), substring(), toUpperCase() y trim().
 */
public class Practica9 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String oracion = sc.nextLine();
        oracion = oracion.trim();
        
        int u = oracion.lastIndexOf(" ");
        
        String may = oracion.substring(u).toUpperCase();
        
        String out = oracion.substring(0,u)+ may;
        
        System.out.println(out);
    }
}
