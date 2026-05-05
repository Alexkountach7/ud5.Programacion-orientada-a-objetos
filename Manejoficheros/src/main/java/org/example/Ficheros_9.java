package org.example;

import java.io.*;

public class Ficheros_9 {

    public static void capitalizarArchivo(File archivo) {
        File archivoTemp = new File("src/main/resources/texto_nuevo.txt");

        try (
                BufferedReader reader = new BufferedReader(new FileReader(archivo));
                BufferedWriter writer = new BufferedWriter(new FileWriter(archivoTemp))
        ) {
            String linea;


            while ((linea = reader.readLine()) != null) {

                String[] palabras = linea.split(" ");
                StringBuilder nuevaLinea = new StringBuilder();

                for (String palabra : palabras) {
                    if (!palabra.isEmpty()) {
                        String palabraModificada =
                                palabra.substring(0, 1).toUpperCase() +
                                        palabra.substring(1);

                        nuevaLinea.append(palabraModificada).append(" ");
                    }
                }

                writer.write(nuevaLinea.toString().trim());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error al procesar el archivo");
        }

        if (archivo.delete()) {
            archivoTemp.renameTo(archivo);
            System.out.println("Archivo modificado correctamente.");
        } else {
            System.out.println("No se ha podido reemplazar el archivo original.");
        }
    }

    public static void main(String[] args) {
        File archivo = new File("src/main/resources/texto.txt");
        capitalizarArchivo(archivo);
    }
}