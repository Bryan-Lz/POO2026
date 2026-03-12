/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import java.util.Scanner;

/**
 *Realizar un programa en java que pida números o cantidades numéricas en formato
 * de String hasta que el usuario proporcione un número negativo, imprimir el número
 * mayor y el menor de toda esa lista de números que proporcionó el usuario.
 */
public class Practica15 {
    public static void main(String[] args) {
        int mayor = 0, menor = 0, actual = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa numeros, ingresa un numero negativo para terminar el programa");
        
        do {
            actual = Integer.parseInt(sc.nextLine());
            
            mayor = actual > mayor ? actual : mayor;
            menor = actual < menor  && actual > 0? actual : menor;
            
            if(menor == 0){
                menor = actual;
            }
            
        } while (actual>=0);
        
        System.out.println("Numero mayor: " + mayor + "\nNumero menor: "+ menor);
    }
}
