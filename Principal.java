package org.example;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) throws JAXBException {

        Libreria lib = new Libreria("Las hojas", "Getafe");
        lib.getLibros().add(new Libro("Cervantes", "Quijote", "El barco de vapor", "1234", 1615));
        lib.getLibros().add(new Libro("Fernando de Rojas", "La Celestina", "Anaya", "8656", 1499));

        //crear el contexto JAXB
        JAXBContext contexto = JAXBContext.newInstance(Libreria.class); //porque es la libreria el contexto general ya que es la que contruirá todo

        //pasar los objetos java a XML (marshaling) - como guardarlos en el XML
        Marshaller m = contexto.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);//formato de salida
        System.out.println("Generando XML...");

        //creo el archivo donde guardar informacion y lo muestro
        m.marshal(lib, new File("libreria.xml"));
        m.marshal(lib, System.out); //lo pinta en el archivo


        //compruebo que el fichero exista
        File f = new File("libreria.xml");
        if (!f.exists()) {
            System.out.println("El archivo no existe");
            return;
        }

        //muestro solo los titulos
        System.out.println("-----------------------------------------");
        System.out.println(" ");
        System.out.println("** LISTADO LIBROS **");
        System.out.println("Los títulos de los libros resgistrados en la librería son: ");
        mostrarTitulosXML(f);
        System.out.println(" ");
        System.out.println("-----------------------------------------");

        //busco lo libros por autor
        System.out.println("** BUSQUEDA DE LIBROS POR AUTOR **");
        librosPorAutor(f);
        System.out.println(" ");
        System.out.println("-----------------------------------------");

        //añado un nuevo libro al XML y lo guardo
        System.out.println("** AÑADIR NUEVO LIBRO **");
        anadirLibro(f);
        System.out.println("-----------------------------------------");


    }


    public static void mostrarTitulosXML(File f) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(f);

            NodeList titulos = document.getElementsByTagName("Libro");
            for (int i = 0; i < titulos.getLength(); i++) {
                Node nodo = titulos.item(i); //por cada nodo voy a ir leyendo
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) nodo;
                    String titulo = element.getElementsByTagName("titulo").item(0).getTextContent(); //el nombre que sale entre comillas tiene que ser exactamente el mismo que el que tiene la etiqueta del xml.

                    System.out.println("Titulo: " + titulo);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void librosPorAutor (File f) {

        Scanner sc = new Scanner(System.in);

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(f);

            System.out.println("Escribe el nombre del autor");
            String nombreAutor = sc.nextLine();

            System.out.println("Los titulos registrados de " + nombreAutor + " en nuestra libería son: ");
            boolean encontrado = false;

            NodeList librosAutor = document.getElementsByTagName("Libro");
            for (int i = 0; i < librosAutor.getLength(); i++) {
                Node nodo = librosAutor.item(i); //por cada nodo voy a ir leyendo
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) nodo;
                    String autor = element.getElementsByTagName("autor").item(0).getTextContent(); //el nombre que sale entre comillas tiene que ser exactamente el mismo que el que tiene la etiqueta del xml.

                    if (nombreAutor.equalsIgnoreCase(autor)) {
                        String titulo = element.getElementsByTagName("titulo").item(0).getTextContent();
                        System.out.println(titulo);
                        encontrado = true;
                    }
                }
            }
            if (!encontrado) {
                encontrado = false;
                System.out.println("Lo sentimos, para ese autor no hay libros registrados en nuestra liberia");
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void anadirLibro(File f) throws JAXBException {

        //crear el contexto JAXB
        JAXBContext contexto = JAXBContext.newInstance(Libreria.class);

        //Unmarshalling XML a Objetos JAVA
        System.out.println("Leemos el XML...");
        Unmarshaller um = contexto.createUnmarshaller();
        Libreria libreriaGetafe = (Libreria) um.unmarshal(f);

        //creo un nuevo libro y lo guardo en la libreria
        System.out.println("Creando nuevo libro...");
        libreriaGetafe.getLibros().add(new Libro("Camilo José Cela", "La familia de Pascual Duarte", "Aldecoa", "9999", 1942));

        //guardo el libro
        Marshaller m = contexto.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);//formato de salida
        System.out.println("Guardando XML...");
        m.marshal(libreriaGetafe, f);
        m.marshal(libreriaGetafe, System.out); //lo pinta en el archivo

    }


}
