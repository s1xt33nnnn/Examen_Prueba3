public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda(10);

        Producto p1 = new Producto("Maquina", 12.99, 8);
        Producto p2 = new Producto("Teclado", 25.5, 10);
        Producto p3 = new Producto("Raton", 9.99, 0);
        Producto p4 = new Producto("Monitor", 120.0, 3);

        tienda.anadirProducto(p1);
        tienda.anadirProducto(p2);
        tienda.anadirProducto(p3);
        tienda.anadirProducto(p4);

        System.out.println(tienda);
    }
}