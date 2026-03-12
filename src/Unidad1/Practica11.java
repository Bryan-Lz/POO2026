/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import javax.swing.JOptionPane;

/**
 * Realizar un programa en java que reciba una contraseña de tipo String, imprimir 
 * dos posibles valores: contraseña válida o contraseña inválida; 
 * para ser una contraseña válida debe cumplir con lo siguiente: 
 * menor o igual a 15 caracteres, contener la palabra ITSPA en mayúsculas y 
 * terminar con una x minúscula.
 * @author lpmmc
 */
public class Practica11 {
    public static void main(String[] args) {
        String pass, out;
        
        pass = JOptionPane.showInputDialog("Ingresa la contraseña");
        
        if( pass.length()<=15 && pass.contains("ITSPA") && pass.endsWith("x")){
            out = "valida.";
        }else{
            out = "invalida.";
        }
        
        JOptionPane.showMessageDialog(null,"La contraseña es " + out);
        
    }
}
