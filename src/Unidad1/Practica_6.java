/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import javax.swing.JOptionPane;

/**
 *
 * Leer el texto
Quitar espacios extra de las orillas
Separar el texto en palabras
Crear una cadena resultado vacía
Recorrer las palabras:
Si es la primera palabra:
se deja igual
Si no:
se convierte a mayúsculas
Se va agregando a la cadena resultado
Imprimir la cadena resultado
 */
public class Practica_6 {
    public static void main(String[] args) {
        
        String org = JOptionPane.showInputDialog("Ingresa tu cadena de texto:");
        String[] out = org.split(" ");
        
        String ola = out[0]+" ";
        for (int i = 1; i < out.length; i++) {
            out[i] = out[i].toUpperCase();
            
            ola+= out[i]+" ";
        }
        
        JOptionPane.showMessageDialog(null,ola.trim());
    }
}
