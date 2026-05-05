package org.example;

import java.util.Scanner;

public class Cliente {
    private int id;
    private String nombre;
    private String apellidos;
     static Scanner sc = new Scanner(System.in);
    static int contador =0; // cuidado aqui que tiene que ser static ya que es de la clase no del objeto
    public Cliente(String nombre, String apellidos) {

        this.id=generarid();
        this.nombre = nombre;
        this.apellidos = apellidos;
        contador++;
    }

    public int generarid () {
        return contador;
    }

    public void guardarclientes(String nombre, String apellidos) {

        Cliente nuevo = new Cliente(nombre,apellidos);
    }

    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    public String getNombre() {

        return nombre;
    }

    public int getId() {

        return id;
    }

    public void setApellidos(String apellidos) {

        this.apellidos = apellidos;
    }

    public void setId(int id) {
    this.id = id;
    }

    public String getApellidos() {

    return apellidos;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                '}';
    }
}
