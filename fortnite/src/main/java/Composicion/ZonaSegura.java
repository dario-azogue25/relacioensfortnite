package Composicion;
public class ZonaSegura {
    private String nombre;
    private double radio;

    public ZonaSegura(String nombre, double radio) {
        this.nombre = nombre;
        this.radio = radio;
    }

    public void mostrarInfo() {
        System.out.println("Zona Segura: " + nombre + " | Radio: " + radio + "m");
    }
}

