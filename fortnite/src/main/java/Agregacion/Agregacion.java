package Agregacion;
public class Agregacion {
    public static void main(String[] args) {
        Arma pistola = new Arma("Pistola", 25);
        Arma escopeta = new Arma("Escopeta", 80);
        Arma rifle = new Arma("Rifle", 45);
        Arma ella = new Arma("Ella", 999);

        Inventario inventario = new Inventario();
        inventario.agregarArma(pistola);
        inventario.agregarArma(escopeta);
        inventario.agregarArma(rifle);
        inventario.agregarArma(ella);

        inventario.mostrarInventario();


        inventario.quitarArma(pistola);

        System.out.println("\nDespues de quitar la pistola:");
        inventario.mostrarInventario();

        System.out.println("\nLa pistola aun existe:");
        pistola.mostrarInfo();
    }
}


