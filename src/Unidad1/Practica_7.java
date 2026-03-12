/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

/**
 *
 * @author lpmmc
 */
public class Practica_7 {
    public static void main(String[] args) {
        /**
         * indexOf
         * substring(0," ")
         */
        String cad = "hola mundo feliz";
        String out = "";
        int x = cad.indexOf(" ");

        out+=cad.substring(0, x);
        out += cad.substring(x).toUpperCase();
        
        System.out.println(out);
    }
}
