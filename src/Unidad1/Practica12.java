/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import javax.swing.JOptionPane;

/**
 *
 * Realizar un programa en Java que pida al usuario una cadena y su salida sea 
 * la misma cadena pero recorriendo solamente una letra de posición a la derecha 
 * hasta llegar a la cadena original
 */
public class Practica12 {
    public static void main(String[] args) {
        String cad = JOptionPane.showInputDialog("Ingresa tu cadena");
        String out = cad+"\n";
        
        for (int i = 0; i < cad.length(); i++) {
            cad = cad.charAt(cad.length()-1) + cad.substring(0, cad.length()-1);
            out+= cad+"\n";
        }
        JOptionPane.showMessageDialog(null,out);
    }
}
