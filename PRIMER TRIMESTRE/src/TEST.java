public class TEST {
    public static void main (String[] args){

        int numeroAleatorio;
        int contador = 0;

        while (contador < 10){
            numeroAleatorio = (int)(Math.random() * 16) + 10;
            contador++;
            System.out.print(numeroAleatorio + " ");
        }

    }
}