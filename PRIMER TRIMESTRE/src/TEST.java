public class TEST {
    public static void main (String[] args){

        int numeroPrueba;
        int contador = 0;

        while (contador < 10){
            numeroPrueba = (int)(Math.random() * 5);
            System.out.println(numeroPrueba);
            contador++;
        }
    }
}