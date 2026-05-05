package org.example;

public class Cuenta {
    private String iban;
    private Cliente titular;
    private double saldo;
    static int contador =0;
    public Cuenta(Cliente titular, double saldo) {
        this.iban = autogenerado();
        this.titular = null;
        this.saldo = 0;
        contador++;
    }

    public String autogenerado () {
        String valor="ESXX";
     return valor+contador;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    public static int getContador() {
        return contador;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "iban='" + iban + '\'' +
                ", titular=" + titular +
                ", saldo=" + saldo +
                '}';
    }
}
