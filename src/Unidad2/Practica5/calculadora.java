/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2.Practica5;

import javax.swing.JOptionPane;

/**
 *
 * @author lpmmc
 */
public class calculadora {
    
    private double num1;
    private double num2;
    private double res;

    public calculadora(double num1, double num2, double res) {
        this.num1 = num1;
        this.num2 = num2;
        this.res = res;
    }

    public calculadora(){
        this.num1 = 0;
        this.num2 = 0;
        this.res = 0;
    }
    public double getNum1() {
        return num1;
    }

    public double getNum2() {
        return num2;
    }

    public double getRes() {
        return res;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    
    public void sumar(){
        this.res = this.num1 + this.num2;
    }
    
    public void restar(){
        this.res = this.num1 - this.num2;
    }
    
    public void multiplicar(){
        this.res = this.num1 * this.num2;
    }
    
    public void dividir(){
        if(this.num2!=0){
            
        this.res = this.num1 / this.num2;
        }else{
            JOptionPane.showMessageDialog(null,"No se puede dividir entre 0");
        }
    }
}
