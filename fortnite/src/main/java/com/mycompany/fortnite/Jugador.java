package com.mycompany.fortnite;
public class Jugador {
    private String nombre;
    private Escuadron escuadron; 

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void setEscuadron(Escuadron escuadron) {
        this.escuadron = escuadron;
    }

    public Escuadron getEscuadron() {
        return escuadron;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrarInfo() {
        System.out.println("Jugador: " + nombre);
        if (escuadron != null) {
            System.out.println("Pertenece al escuadron: " + escuadron.getNombre());
        } else {
            System.out.println("No pertenece a ningun escuadron.");
        }
    }
}

