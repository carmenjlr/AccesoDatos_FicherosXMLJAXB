package org.example;

//esta clase va a ser el global, es decir, el elemento raíz
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement (name = "Libreria")

public class Libreria {

    private String nombre;
    private String lugar;
    private List<Libro> libros = new ArrayList<>();

    public Libreria(String nombre, String lugar) {
        this.nombre = nombre;
        this.lugar = lugar;
    }

    public Libreria() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    //para el listado de libros necesitaria getter y setter pero tiene que saber que viene de un xml y que tiene que tener ese formato
    //siempre los getter y setter crearlos después de escribir los @xml...
    @XmlElementWrapper (name = "Libros")
    @XmlElement(name = "Libro")

    //aquí se pondrían los getter y los setter para que estructure la lista de la manera indicada
    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }

    //si queremos podemos darle un toString para dar formato e INTENTAR HACER UN MAIN PARA QUE FUNCIONE // VERLO CON LOS APUNTES
    @Override
    public String toString(){
        return nombre +" (" + lugar +")";
    }
}
