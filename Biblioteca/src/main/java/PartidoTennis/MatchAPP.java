package PartidoTennis;

public class MatchAPP {
    static void main() {


        Jugador jugador1 = new Jugador("alex", 2);
        Jugador jugador2 = new Jugador("pablo", 5);

        Partido partido1 = new Partido(jugador1, jugador2);

        partido1.insertarsets(5,2);
        partido1.insertarsets(5,6);

        System.out.println("partido creado entre "+jugador1.getNombre()+ " y "+jugador2.getNombre());
        System.out.println("set"+partido1.getListaset());
        System.out.println("set "+partido1.getListaset());
    }

}
