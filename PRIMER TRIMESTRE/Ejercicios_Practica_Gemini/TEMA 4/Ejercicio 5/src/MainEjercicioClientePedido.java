import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MainEjercicioClientePedido {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Laura Gómez", "laura@example.com");

        Pedido pedidoNormal = new Pedido("PED-01", cliente, 40.0);
        Pedido pedidoUrgente = new Pedido("PED-02", cliente, 40.0, true);

        pedidoNormal.mostrarResumen();
        pedidoUrgente.mostrarResumen();

        cargarPedidos("pedidos.txt");
    }

    private static void cargarPedidos(String rutaFichero) {
        try (Scanner sc = new Scanner(new File(rutaFichero))) {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("\nNo se ha encontrado el fichero: " + rutaFichero);
        }
    }
}