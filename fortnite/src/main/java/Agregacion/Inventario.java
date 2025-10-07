package Agregacion;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Arma> armas;

    public Inventario() {
        this.armas = new ArrayList<>();
    }

    public void agregarArma(Arma arma) {
        armas.add(arma);
    }

    public void quitarArma(Arma arma) {
        armas.remove(arma);
    }

    public void mostrarInventario() {
        System.out.println("Inventario:");
        if (armas.isEmpty()) {
            System.out.println("- Vacio");
        } else {
            for (Arma arma : armas) {
                arma.mostrarInfo();
            }
        }
    }
}

