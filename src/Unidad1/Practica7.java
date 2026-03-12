/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

/**
 *
 * @author lpmmc
 */
public class Practica7 {
    public static void main(String[] args) {
        String cad = "lorem ipsum dolor sit amet";
        String[] may = cad.split(" ");
        for (int i = 0; i < may.length; i++) {
            
            may[i] = may[i].substring(0, 1).toUpperCase()+may[i].substring(1);
            
            System.out.print(may[i]+" ");
        }
    }
    //gg papa
}
