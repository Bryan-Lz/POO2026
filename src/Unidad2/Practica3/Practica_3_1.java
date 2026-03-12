/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2.Practica3;

/**
 *
 * @author lpmmc
 */

public class Practica_3_1 {
    public static class temperatura {
        private double temp;

        public temperatura() {
            this.temp = temp;
        }

        public double getTemp() {
            return temp;
        }

        public void setTemp(double temp) {
            this.temp = temp;
        }
        public double getgCK(){
            return temp + 32;
        }
        public double getgCF(){
            return (temp * 9/5) +32;
        }
    }
}
