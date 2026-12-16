public class MainEjercicioGestorReservas {
    public static void main (String[] args){

        GestorReservas gestor1 = new GestorReservas("", 10);
        GestorReservas gestor2 = new GestorReservas("", 10);

        System.out.println(gestor1.reservar(15));
        System.out.println(gestor1.reservar());

        System.out.println(gestor2.reservar(5));
        System.out.println(gestor2.reservar());
    }
}
