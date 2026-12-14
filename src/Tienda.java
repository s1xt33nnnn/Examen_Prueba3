public class Tienda {
    private Producto[] productos;
    private int numProductos;

    public Tienda(int numProductos) {
        this.numProductos = numProductos;
        productos = new Producto[numProductos];
    }

    public boolean anadirProducto(Producto producto) {
        int contadorLimite = 0;
        for (int i = 0; i < productos.length; i++) {
            contadorLimite++;
            if (contadorLimite < numProductos) {
                return true;
            }
        }
        return false;
    }

    public Producto buscar(String nombre) {
        for (int i = 0; i < numProductos; i++) {
            if (productos[i].getNombre().equals(nombre)) {
                return productos[i];
            }
        }
        return null;
    }

    public boolean vender(String nombre, int cantidad) {
        for (int i = 0; i < numProductos; i++) {
            if (productos[i].getNombre().equals(nombre) && productos[i].getStock() >= cantidad ) {
                productos[i].setStock(productos[i].getStock() - cantidad);
                return true;
            }

        }
        return false;
    }

    @Override
    public String toString() {
        for (int i = 0; i < productos.length; i++) {
            return productos[i] + "";
        }return null;
    }
}