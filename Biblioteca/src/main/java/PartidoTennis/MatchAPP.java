package PartidoTennis;

public class MatchAPP {
    static void main() {


        Jugador jugador1 = new Jugador("alex", 2);
        Jugador jugador2 = new Jugador("pablo", 5);
        jugador2.setRival(jugador1);
        jugador1.setRival(jugador2);

        Partido partido1 = new Partido(jugador1, jugador2);
        partido1.insertarsets(5,2);
        partido1.insertarsets(4,6);

        System.out.println("partido creado entre "+jugador1.getNombre()+ " y "+jugador2.getNombre());

        

    }

}
