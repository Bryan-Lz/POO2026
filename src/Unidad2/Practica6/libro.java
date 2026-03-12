/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2.Practica6;

/**
 *
 * @author lpmmc
 */
public class libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int paginas;
    
    public libro( String isbn, String titulo, String autor, int paginas)
    {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
 
   public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    @Override
    public String toString() {
        return "El  libro con el ISBN: " + isbn + " creado por el autor " + autor + " tiene " + paginas + " paginas";
    }
    
    public class libreria{
    
    }
    
   
}
