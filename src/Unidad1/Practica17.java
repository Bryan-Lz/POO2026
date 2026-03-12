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
public class Practica17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cad = sc.nextLine();
        
        for (int i = 0; i < cad.length(); i++) {
            System.out.print(cad.charAt(i)+" ");
        }
    }
}
