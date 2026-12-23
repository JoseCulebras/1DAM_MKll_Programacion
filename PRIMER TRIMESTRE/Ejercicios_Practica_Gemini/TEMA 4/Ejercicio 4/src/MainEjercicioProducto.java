public class MainEjercicioProducto {
    public static void main (String[] args){
        Producto p1 = new Producto("Nº150", "Calculadora", 20);
        Producto p2 = new Producto(p1);

        p2.setPrecio(-5);

        System.out.println("\nPrecio producto 1: " + p1.getPrecio());
        System.out.println("Precio producto 2: " + p2.getPrecio());

        System.out.println("\nContador de productos: " + Producto.getContadorProductos());
    }
}
