package org.example;

import java.io.*;
import java.util.LinkedList;
import java.util.Queue;

public class Ejercicio10 {

    public static void actividad10() {

        File archivo1 = new File("src/main/resources/archivo1.txt");
        File archivo2 = new File("src/main/resources/archivo2.txt");
        File resultado = new File("src/main/resources/resultado.txt");

        Queue<String> cola1 = new LinkedList<>();
        Queue<String> cola2 = new LinkedList<>();

        // LEER ARCHIVO 1
        try (BufferedReader reader1 = new BufferedReader(new FileReader(archivo1))) {
            String linea;
            while ((linea = reader1.readLine()) != null) {
                String[] palabras = linea.split(" ");
                for (String palabra : palabras) {
                    if (!palabra.isEmpty()) {
                        cola1.offer(palabra);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error de lectura archivo1");
        }

        // LEER ARCHIVO 2
        try (BufferedReader reader2 = new BufferedReader(new FileReader(archivo2))) {
            String linea;
            while ((linea = reader2.readLine()) != null) {
                String[] palabras = linea.split(" ");
                for (String palabra : palabras) {
                    if (!palabra.isEmpty()) {
                        cola2.offer(palabra);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error por lectura de archivo dos");
        }

        // aqui escribo el resultado
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(resultado))) {

            while (!cola1.isEmpty() || !cola2.isEmpty()) {

                if (!cola1.isEmpty()) {
                    writer.write(cola1.poll() + " ");
                }

                if (!cola2.isEmpty()) {
                    writer.write(cola2.poll() + " ");
                }
            }

        } catch (IOException e) {
            System.out.println("Error escribiendo resultado");
        }

        System.out.println("Archivos combinados correctamente.");
    }


    public static void main(String[] args) {
        actividad10();
    }
}