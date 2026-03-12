/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

/**
 *
 * @author lpmmc
 */
public class Practica6 {
    public static void main(String[] args) {
        
        String cad = "lorem ipsum dolor sit amet";
        String[] arr = {};
        
        arr = cad.split("m");
        
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            System.out.print(", ");
        }
        System.out.println("");
    }
}
