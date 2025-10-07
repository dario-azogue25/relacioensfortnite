package Composicion;
public class Composicion {
    public static void main(String[] args) {
        Mapa mapa = new Mapa("Isla de la Batalla");

        mapa.agregarZonaSegura("Zona 1", 500);
        mapa.agregarZonaSegura("Zona 2", 300);
        mapa.agregarZonaSegura("Zona Final", 100);

        mapa.mostrarZonasSeguras();

    }
}

