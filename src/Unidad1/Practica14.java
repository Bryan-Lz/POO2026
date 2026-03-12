/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Unidad1;

import java.util.Scanner;

/**
 *
 * @author Lab3
 */
public class Practica14 {
    /**
     * encontrar las letras b r o k e n
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t;
        int b = 0, r = 0, o = 0, k = 0, e = 0, n = 0;
        
        System.out.println("Ingresa la cantidad de casos de prueba:");
        t = sc.nextInt();
        String[] pass = new String[t];
        System.out.println("Input");
        for (int i = 0; i < t; i++) {
            pass[i] = sc.nextLine().toUpperCase();
            if(pass[0].isBlank()){
                i = -1;
            }
        }
        
        for (int i = 0; i < t; i++) {
            for (int j = 0; j < pass[i].length(); j++) {
                if(pass[i].charAt(j) == 'B'){
                    b+=1;
                }
                if(pass[i].charAt(j) == 'R'){
                    r+=1;
                }if(pass[i].charAt(j) == 'O'){
                    o+=1;
                }if(pass[i].charAt(j) == 'K'){
                    k+=1;
                }if(pass[i].charAt(j) == 'E'){
                    e+=1;
                }if(pass[i].charAt(j) == 'N'){
                    n+=1;
                }
            }
            if(b == r && r == o && o == k && k == e && e == n){
                System.out.println("no secure");
            }else{  
                System.out.println("secure");
            }
            b = 0;
            r = 0;
            o = 0;
            k = 0;
            e = 0;
            n = 0;
        }
    }
}


