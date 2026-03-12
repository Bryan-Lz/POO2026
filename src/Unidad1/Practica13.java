/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

import javax.swing.JOptionPane;

/**
 *
 *• Longitud entre 8 y 12 dígitos 
• debe ser mayor el primer digito que el último de la contraseña 
• el digito del centro de la cadena es mayor que uno anterior a él.
 */
public class Practica13 {
    public static void main(String[] args) {
        String pass = JOptionPane.showInputDialog("Ingresa la contraseña:");
        String p, u, m, a;
        
        p = pass.substring(0, 1);
        u = pass.substring(pass.length()-1);
        if(pass.length()%2==0){
            m = pass.substring((pass.length()/2)+1,(pass.length()/2)+2);
            a = pass.substring((pass.length()/2),(pass.length()/2)+1);
        }else{
            m = pass.substring((pass.length()/2),(pass.length()/2)+1);
            a = pass.substring((pass.length()/2)-1,(pass.length()/2));
        }
        
        if(pass.length()>=8 && pass.length()<=12 && Integer.parseInt(p) > Integer.parseInt(u) && Integer.parseInt(m) > Integer.parseInt(a)){
            JOptionPane.showMessageDialog(null, "La contraseña "+pass+" es segura");
        }else{
            JOptionPane.showMessageDialog(null, "La contraseña "+pass+" no es segura");
        }
        
    }
}
