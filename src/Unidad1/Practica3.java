/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;

/**
 *
 * @author lpmmc
 */
public class Practica3 {
    public static void main(String[] args) {
        
        char c;
        String o = "TABLA ASCII\n";
        for (int i = 0; i < 256; i++) {
            c = (char) i;
            o+= i+":"+c+" ";
            if(i%10==0){
                o+="\n";
            }
        }
        System.out.println(o);
    }
}
