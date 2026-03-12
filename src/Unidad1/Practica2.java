/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad1;
/**
 *
 * @author lpmmc
 */
public class Practica2 {
    public static void main(String[] args) {
        
        String frase = "pablito clavo un clavito en la calva de un calvito, "
                    + "en la calva de un calvito pablito clavo un clavito.";
        
        //caracter a buscar: 'o'
        char q = 'o';
        String pos ="";
        int  cant = 0, n = 0;
        
        do {
            cant+= n!=0 ? 1 : 0;
            if(!"-1, ".equals(frase.indexOf(q, n)+", ")){
            pos +=   frase.indexOf(q, n)+", " ;
            }
            n = frase.indexOf(q, n)+1;
        } while (n!=0);
        
        System.out.println("La cantidad de veces que "+q+" aparece en la oracion es: "+cant);
        System.out.println("Las posiciones en las que "+q+" aparece son: "+pos);
        /*Encuentra la primera ocurrencia, guarda su posicion, despues vuelve a buscar despues de esa posicion. Suma despues de cada ocurrencia, muestra cuantas ocurrencias hay.*/
    }
}
