/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2.Practica8;

/**
 *  La clase se llamo book para evitar la confusion con la clase libro de la practica 6
 */
public class Book {
    private String titulo;
    private String autor;
    private String genero;
    private int anio;

    public Book(String titulo, String autor, String genero, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.anio = anio;
    }
     public Book() {
        this.titulo = null;
        this.autor = null;
        this.genero = null;
        this.anio = 0;
    }
      public Book(String titulo) {
        this.titulo = titulo;
        this.autor = null;
        this.genero = null;
        this.anio = 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "Book{" + "titulo=" + titulo + ", autor=" + autor + ", genero=" + genero + ", anio=" + anio + '}';
    }
      
}
