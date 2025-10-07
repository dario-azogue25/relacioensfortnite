package Dependencia;
public class Dependencia {
    public static void main(String[] args) {
        Jugador jugador = new Jugador("Dario23");
        ObjetoCuracion botiquin = new ObjetoCuracion("Botiquin");
        ObjetoCuracion miniShield = new ObjetoCuracion("Mini Escudo");

        jugador.usarObjeto(botiquin);
        jugador.usarObjeto(miniShield);
    }
}
