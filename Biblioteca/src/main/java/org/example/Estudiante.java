package org.example;

import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private String nia;
    private String curso;
    private ArrayList<Libro> listalibros;

    public Estudiante (String nombre, String nia, String curso) {
        this.nombre = nombre;
        this.nia = nia;
        this.curso = curso;
        this.listalibros = new ArrayList<>();
    }

    public void añadirlibro (Libro libro ) {
        if (!listalibros.contains(libro)) {
            listalibros.add(libro);
            System.out.println("libro añadido con exito a la lista del alumno ");
        }else {
            System.out.println("libro no se puede añadir otra vez");
        }
    }

    public void eliminarlibro(Libro libro) {
        if (listalibros.contains(libro)){
            listalibros.remove(libro);
            System.out.println("libro eliminado con exito");
        }else {
            System.out.println("el libro no se puede eliminar no esta en la lista");
        }
    }

    public void mostrarlista() {
        for (Libro libro : listalibros) {
            System.out.println(libro.getTitulo());
        }
        }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNia() {
        return nia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNia(String nia) {
        this.nia = nia;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public ArrayList<Libro> getListalibros() {
        return listalibros;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", nia='" + nia + '\'' +
                ", curso='" + curso + '\'' +
                ", listalibros=" + listalibros +
                '}';
    }
}
