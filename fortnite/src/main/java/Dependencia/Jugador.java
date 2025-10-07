package Dependencia;
public class Jugador {
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void usarObjeto(ObjetoCuracion objeto) {
        System.out.println(nombre + " está usando el objeto de curación: " + objeto.getNombre());
    }
}

