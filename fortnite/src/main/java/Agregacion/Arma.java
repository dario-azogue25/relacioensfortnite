package Agregacion;
public class Arma {
    private String nombre;
    private int daño;

    public Arma(String nombre, int daño) {
        this.nombre = nombre;
        this.daño = daño;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDaño() {
        return daño;
    }

    public void mostrarInfo() {
        System.out.println("Arma: " + nombre + " | Daño: " + daño);
    }
}

