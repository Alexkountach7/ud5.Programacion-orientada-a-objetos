package org.example;

public class BibliotecaApp {
    static void main() {


        Editorial editorial1 = new Editorial("altaya");
        Editorial editorial2 = new Editorial("edebe");
        Editorial editorial3 = new Editorial("anaya");
        Editorial editorial4 = new Editorial("sintaxis");

        Libro libro1 = new Libro("harry potter", "rowley",editorial1);
        Libro libro2 = new Libro("principito", "fran", editorial2);
        Libro libro3 = new Libro("alice in chains", "laine", editorial3);
        Libro libro4 = new Libro("nivana", "kurtis", editorial4);

        Estudiante estudiante1 = new Estudiante("alex", "545645", "2");
        Estudiante estudiante2 = new Estudiante("manu", "5454154", "2");
        Estudiante estudiante3 = new Estudiante("alfred", "54545454", "5");


        estudiante1.añadirlibro(libro1);
        estudiante1.añadirlibro(libro1);
        estudiante1.eliminarlibro(libro1);
        estudiante1.añadirlibro(libro2);
        estudiante1.añadirlibro(libro3);
        estudiante1.añadirlibro(libro4);
        estudiante1.mostrarlista();


    }
}