package PartidoTennis;

public class Set {
    private int puntosj1;
    private int puntosj2;
public Set(int puntosj1, int puntosj2) {
    setPuntosj1(puntosj1);
    setPuntosj2(puntosj2);
}


    public int getPuntosj1() {
        return puntosj1;
    }

    public int getPuntosj2() {
        return puntosj2;
    }

    public void setPuntosj1(int puntosj1) {
    if (puntosj1<0){
        System.out.println("lo siento la puntuacion debe ser mayor que cero ");
    }else {
        this.puntosj1 = puntosj1;
    }

    }

    public void setPuntosj2(int puntosj2) {
    if (puntosj2<0){
        System.out.println("valor incorrecto debe de ser mayor que cero");
    }else {
        this.puntosj2 = puntosj2;
    }

    }

    @Override
    public String toString() {
        return "Set{" +
                "puntosj1=" + puntosj1 +
                ", puntosj2=" + puntosj2 +
                '}';
    }
}
