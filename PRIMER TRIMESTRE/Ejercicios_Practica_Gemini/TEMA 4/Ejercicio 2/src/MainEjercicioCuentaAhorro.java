public class MainEjercicioCuentaAhorro {
    public static void main (String[] args){
        CuentaAhorro cuenta1 = new CuentaAhorro("Jose", 1000);
        CuentaAhorro cuenta2 = new CuentaAhorro("Carlos");

        System.out.println("\nTitular: " + cuenta1.getTitular());
        System.out.println("Saldo: " + cuenta1.getSaldo());

        cuenta1.ingresar(500);

        System.out.println("\nNuevo saldo: " + cuenta1.getSaldo());

        cuenta1.retirar(1000);

        System.out.println("\nNuevo saldo: " + cuenta1.getSaldo());

        System.out.println("\nTitular: " + cuenta2.getTitular());
        System.out.println("Saldo: " + cuenta2.getSaldo());

        cuenta2.retirar(500);

        System.out.println("\nNuevo saldo: " + cuenta2.getSaldo());

        cuenta2.ingresar(50);

        System.out.println("\nNuevo saldo: " + cuenta2.getSaldo());
    }
}
