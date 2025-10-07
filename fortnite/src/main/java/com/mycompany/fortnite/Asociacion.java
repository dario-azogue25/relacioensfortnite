package com.mycompany.fortnite;
public class Asociacion {
    public static void main(String[] args) {
        Jugador j1 = new Jugador("Dario");
        Jugador j2 = new Jugador("Ariel");

        Escuadron escuadron1 = new Escuadron("Dynamic");

        escuadron1.agregarJugador(j1);

        j1.mostrarInfo();
        j2.mostrarInfo();

        escuadron1.mostrarEscuadron();
    }
}


