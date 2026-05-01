package org.example;

import java.util.ArrayList;

public class Editorial {
    private String nombre;
    private ArrayList<Libro> listalibrosed;

    public Editorial(String nombre) {
        this.nombre = nombre;
        this.listalibrosed = new ArrayList<>();
    }

    public void añadirlibro (Libro libro) {
        if (!listalibrosed.contains(libro)) {
            listalibrosed.add(libro);
            System.out.println("libro añadido a la editorial con exito");
        }else {
            System.out.println("el libro no se puede volver a añadir");
        }
    }

    public void eliminarlibro(Libro libro) {
        if (listalibrosed.contains(libro)) {
            listalibrosed.remove(libro);
            System.out.println("libro eliminado con exito");
        }else {
            System.out.println("el libro no se puede eliminar ya que no esta en la editorial ");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Libro> getListalibrosed() {
        return listalibrosed;
    }

    @Override
    public String toString() {
        return "Editorial{" +
                "nombre='" + nombre + '\'' +
                ", listalibrosed=" + listalibrosed +
                '}';
    }
}
