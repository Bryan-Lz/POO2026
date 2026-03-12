/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2;

import Unidad2.Practica5.calculadora;

import Unidad2.Practica6.libro;
import Unidad2.Practica7.alumno;
import Unidad2.Practica8.Book;
import Unidad2.Practica8.Celular;
import Unidad2.Practica8.Vehiculo;

import javax.swing.JOptionPane;

/**
 *
 * @author lpmmc
 */
public class principal {

    public static void main(String[] args) {
        int opc = 0;
        String menu = "|-Menu-|" + "\n"
                + " 0 - salir" + "\n"
                + "1 - " + "\n"
                + "2 -" + "\n"
                + "3 -" + "\n"
                + "4 - " + "\n"
                + "5 - Calculadora" + "\n"
                + "6 - Libreria" + "\n"
                + "7 - Alumnos"+ "\n"
                + "8 - Celular/Vehiculo/libro";
        do {
            opc = Integer.parseInt(JOptionPane.showInputDialog(menu));
            switch (opc) {
                case 5: // calculadora
                    calculadora calc = new calculadora();
                    String msg = "0) salir" + "\n"
                            + "1) sumar" + "\n"
                            + "2) restar" + "\n"
                            + "3) multiplicar" + "\n"
                            + "4) dividir" + "\n";
                    int opCal = 0;
                    do {
                        int n1 = Integer.parseInt(gt("ingresa el valor de n1"));
                        int n2 = Integer.parseInt(gt("ingresa el valor de n2"));
                        
                        calc.setNum1(n1);
                        calc.setNum2(n2);
                        opCal = Integer.parseInt(gt(msg));
                        switch (opCal) {
                            case 1:
                               calc.sumar();
                               pr("Resultado de la suma: "+String.valueOf(calc.getRes()));
                                break;
                            case 2:
                               calc.restar();
                               pr("Resultado de la resta: "+String.valueOf(calc.getRes()));

                                break;
                            case 3:
                               calc.multiplicar();
                               pr("Resultado de la multiplicacion: "+String.valueOf(calc.getRes()));

                                break;
                            case 4:
                               calc.dividir();
                               pr("Resultado de la division: "+String.valueOf(calc.getRes()));

                                break;
                            default:
                                pr("esa opcion no existe");
                        }
                    } while (opCal != 0);

                    break;
                case 6: // Libreria
                    libro libro1 = new libro("978-8478887194", "El principito", "yves saint lauren", 123);
                    libro libro2 = new libro("978-6070731747", "Luna de Plutón", "Dross", 365);
                    pr(libro1.toString());
                    pr(libro2.toString());

                    if (libro1.getPaginas() > libro2.getPaginas()) {
                        pr("El libro " + libro1.getTitulo() + " tiene mas paginas que el libro " + libro2.getTitulo());
                    } else if (libro1.getPaginas() < libro2.getPaginas()) {
                        pr("El libro " + libro2.getTitulo() + " tiene mas paginas que el libro " + libro1.getTitulo());
                    } else {
                        pr("Ambos libros tienen la misma cantidad de paginas.");
                    }
                    break;
                case 7: // alumnos
                    alumno[] alumnos = new alumno[3];

                    for (int i = 0; i < 3; i++) {

                        alumnos[i] = new alumno();
                        alumnos[i].setMatricula(gt("(" + (i + 1) + ")" + " matricula: "));
                        alumnos[i].setNombre(gt("(" + (i + 1) + ")" + " nombre: "));
                        alumnos[i].setApellidoPaterno(gt("(" + (i + 1) + ")" + " Apellido Paterno:"));
                        alumnos[i].setApellidoMaterno(gt("(" + (i + 1) + ")" + " Apellido Materno:"));
                        alumnos[i].setEdad(Integer.parseInt(gt("(" + (i + 1) + ")" + " Edad:")));
                    }

                    alumnos[0].setNombre(alumnos[0].getNombre().toUpperCase());
                    alumnos[1].setEdad(alumnos[1].getEdad() + 5);
                    String salida = "";
                    for (int i = 0; i < 3; i++) {
                        salida += i + 1 + ")  " + alumnos[i].getNombre() + " "
                                + alumnos[i].getApellidoPaterno() + " "
                                + alumnos[i].getApellidoMaterno() + ", "
                                + alumnos[i].getEdad()
                                + " años \n";
                    }
                    pr(salida);
                    break;
                case 8:// Celular , vehiculo, libro
                    //String placas, String marca, String modelo, int precio
                    Vehiculo v1 = new Vehiculo("ABC1231","Toyota"," Supra",500000);
                    Vehiculo v2  = new Vehiculo("DEF0989","Chevrolet"," El camino",600000);

                    pr("Vehiculo 1: \n" + v1.toString());
                    pr("Vehiculo 2: \n" + v2.toString());
                    
                    v1.setPrecio(200000);
                    pr(v1.toString());
                    
                    Book l1 = new Book("Chupa el perro", "German Garmendia", "Comedia", 2016);
                    Book l2 = new Book("EL libro troll", "El rubius", "Comedia", 2015);

                    pr("Libro 1: "+l1.getTitulo());
                    pr("Libro 2: "+l2.getTitulo());

                    Celular cel = new Celular();
                    
                    cel.setMarca(gt("Ingresa la marca del celular: "));
                    cel.setnSerie(gt("Ingresa el numereo de serie: "));
                    cel.setPrecio(Integer.parseInt(gt("Ingresa el precio: ")));
                    
                    pr(cel.toString());
                    
                    cel.setPrecio(888);
                    
                    break;
                case 0: //salir
                    JOptionPane.showMessageDialog(null, "ata luego :P");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Esa no es una opcion");
            }
        } while (opc != 0);

    }

    public static void pr(String s) {
        JOptionPane.showMessageDialog(null, s);
    }

    public static String gt(String m) {
        return JOptionPane.showInputDialog(m);
    }
}
