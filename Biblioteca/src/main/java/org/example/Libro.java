package org.example;

public class Libro {
    private String titulo;
    private String autor;
    private boolean disponible;
    private Estudiante estudianteprestado;
    private Editorial editorial;


    public Libro(String titulo, String autor, Editorial editorial) {
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.disponible = true;
        this.estudianteprestado = null;

        editorial.añadirlibro(this);

    }

    public void prestar (Estudiante estudiante) {
        if (!disponible) {
            System.out.println("lo siento el libro no esta disponible");
            return;
        }
        if (estudiante.getListalibros().contains(this)) {
            System.out.println("los siento el libro ya lo tienes reservado");
            return;
        }
        disponible = false;
        estudianteprestado.añadirlibro(this);
        estudiante.añadirlibro(this);
        System.out.println("libro prestado con exito");
    }

    public void devolver () {
        if (disponible) {
            System.out.println("el libro no se puede devolver");
            return;
        }

        this.disponible = true;
        estudianteprestado.eliminarlibro(this);
        System.out.println("libro eliminado con exito");
    }

    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }


    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", disponible=" + disponible +
                ", estudianteprestado=" + estudianteprestado +
                ", editorial=" + editorial +
                '}';
    }
}
