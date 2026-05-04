package PartidoTennis;

import java.util.ArrayList;

public class Partido {
    private Jugador jugador1;
    private Jugador jugador2;
    private ArrayList<Set> listaset;

    public Partido(Jugador jugador1, Jugador jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.listaset = new ArrayList<>();
    }

    public void insertarsets (int puntosj1, int puntosj2) {
        int contador=0;
        Set set2 = new Set(puntosj1,puntosj2);
        listaset.add(set2);
        contador++;
    }


    public Jugador getJugador1() {
        return jugador1;
    }

    public Jugador getJugador2() {
        return jugador2;
    }

    public ArrayList<Set> getListaset() {
        return listaset;
    }

    public void setJugador1(Jugador jugador1) {
        this.jugador1 = jugador1;
    }

    public void setJugador2(Jugador jugador2) {
        this.jugador2 = jugador2;
    }

    public void setListaset(ArrayList<Set> listaset) {
        this.listaset = listaset;
    }

    @Override
    public String toString() {
        return "Partido{" +
                "jugador1=" + jugador1 +
                ", jugador2=" + jugador2 +
                ", listaset=" + listaset +
                '}';
    }
}
