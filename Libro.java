package org.example;

//decirle que me tiene que coger el tipo de XML y el orden en el que va a aperecer las etiquetas

import jakarta.xml.bind.annotation.XmlType;

@XmlType(propOrder = {"autor", "titulo", "editorial", "isbn", "anio"})//orden en el que aparecerá las etiquetas y hay que seguirlo después dentro de mi xml


public class Libro {

    private String autor;
    private String titulo;
    private String editorial;
    private String isbn;
    private int anio;

    public Libro(String autor, String titulo, String editorial, String isbn, int anio) {
        this.autor = autor;
        this.titulo = titulo;
        this.editorial = editorial;
        this.isbn = isbn;
        this.anio = anio;
    }

    public Libro() {}

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String toString(){
        return titulo +" (" + autor +")";
    }


}
