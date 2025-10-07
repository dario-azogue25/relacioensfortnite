package com.mycompany.fortnite;
import java.util.ArrayList;
import java.util.List;

public class Escuadron {
    private String nombre;
    private List<Jugador> jugadores;

    public Escuadron(String nombre) {
        this.nombre = nombre;
        this.jugadores = new ArrayList<>();
    }

    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
        jugador.setEscuadron(this);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public void mostrarEscuadron() {
        System.out.println("Escuadron: " + nombre);
        System.out.println("Jugadores:");
        for (Jugador j : jugadores) {
            System.out.println("- " + j.getNombre());
        }
    }
}

