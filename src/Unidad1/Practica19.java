/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import java.util.Scanner;

/**
 *
 * [65,90] mayusculas [97,122] minusculas
 */
public class Practica19 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch, m1, m2;
        String cad, out = "";
        do {
            cad = sc.nextLine();
            if("0".equals(cad)){
                break;
            }
            String mayusculas = "";

            for (int i = 0; i < cad.length(); i++) {
                ch = cad.charAt(i);
                if (ch >= 65 && ch <= 90) {
                    mayusculas += cad.charAt(i);
                }
            }

            for (int i = 0; i < mayusculas.length() - 1; i++) {

                m1 = mayusculas.charAt(i);
                m2 = mayusculas.charAt(i + 1);

                if (m1 > m2) {
                    out += mayusculas.charAt(i);
                }

            }
            out+="\n";
        } while (!"0".equals(cad));

        System.out.println(out);
    }
}
