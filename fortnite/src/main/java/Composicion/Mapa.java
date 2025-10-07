package Composicion;
import java.util.ArrayList;
import java.util.List;

public class Mapa {
    private String nombre;
    private List<ZonaSegura> zonasSeguras;

    public Mapa(String nombre) {
        this.nombre = nombre;
        this.zonasSeguras = new ArrayList<>();
    }

    public void agregarZonaSegura(String nombreZona, double radio) {
        ZonaSegura zona = new ZonaSegura(nombreZona, radio);
        zonasSeguras.add(zona);
    }

    public void mostrarZonasSeguras() {
        System.out.println("Mapa: " + nombre);
        if (zonasSeguras.isEmpty()) {
            System.out.println("- No hay zonas seguras.");
        } else {
            for (ZonaSegura zona : zonasSeguras) {
                zona.mostrarInfo();
            }
        }
    }
}

