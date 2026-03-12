/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import java.util.Scanner;

/**
 *
 * Convertir a Mayúsculas la última palabra de una oración que el usuario ingresa por teclado. 
 * Usar trim, split, for, if, length, toUpperCase, concatenación(+).
 */
public class Practica8 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String oracion = sc.nextLine();
        oracion = oracion.trim();
        
        String[] arr = oracion.split(" ");
        
        arr[arr.length-1] = arr[arr.length-1].toUpperCase();
        String out="";
        
        for (int i = 0; i < arr.length; i++) {
            out+=arr[i]+" ";
        }
        System.out.println(out.trim());
        
    }
}
