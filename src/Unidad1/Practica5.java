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

public class Practica5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String co, ca = "";
        
        int t;
        System.out.println("Ingresa tu cadena");
        co = sc.nextLine();
        t = co.length();
        for (int i = 0; i < t; i++) {
            ca += (int)co.charAt(i) + " ";
        }
        System.out.println("Cadena dividida en codigo ASCII: \n"+ca);
    }
}
