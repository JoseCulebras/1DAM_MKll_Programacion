import java.util.Scanner;

public class SorteoCuponesNike {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);

        String[][] matrizCupones = new String[5][5];
        String semilla = "NIKE_BLACK_";
        int ncupones;
        int numero;
        String respuesta;
        int[][] descuentos = new int[5][5];

        try {
            do {
                System.out.println("\n*--------------------------*");
                System.out.println("|   SORTEO DE ZAPATILLAS   |");
                System.out.println("*--------------------------*");

                System.out.println("\nBienvenido al programa que realiza una prueba de sorteo para la empresa de zapatillas");
                System.out.println("-------------------------------------------------------------------------------------");

                generar_matriz(matrizCupones);

                System.out.print("\n* Introduce el número de cupones que quieres generar (1-25): ");
                ncupones = sc.nextInt();

                while (ncupones > 25 || ncupones < 1){
                    System.out.println("\nEl número de cupones que se pueden generar no puede ser superior a 25 ni inferior a 1.");
                    System.out.print("Introduce otro valor: ");
                    ncupones = sc.nextInt();
                }

                generar_cupones(semilla,ncupones, matrizCupones);

                System.out.print("\n\n* Selecciona una posición para probar suerte (0-24):");
                numero = sc.nextInt();

                while (numero > 24 || numero < 0){
                    System.out.println("\nERROR: La posición no puede ser superior a 24 ni inferior a 0.");
                    System.out.print("Introduce otra posición: ");
                    numero = sc.nextInt();
                }

                System.out.println(seleccionar_regalo(numero, matrizCupones));
                mostrar_porcentaje_descuento(matrizCupones, descuentos, numero);

                System.out.println("\n----------------------------------------");
                System.out.print("Quieres probar suerte de nuevo? (sí/no): ");
                respuesta = sc.next();

                if (respuesta.equalsIgnoreCase("si")){
                    respuesta = "sí";
                }

                while (!respuesta.equalsIgnoreCase("sí") && !respuesta.equalsIgnoreCase("no")){
                    System.out.println("\nSolo puedes introducir los valores de (sí/no)");
                    System.out.print("Inténtalo de nuevo: ");
                    respuesta = sc.next();

                    if (respuesta.equalsIgnoreCase("si")){
                        respuesta = "sí";
                    }
                }

            } while (respuesta.equalsIgnoreCase("sí"));

        } catch (Exception e) {
            System.out.println("\nERROR: Ese valor no es válido.");;
        }
    }

    public static void generar_matriz(String[][] matriz){
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz[i].length; j++){
                matriz[i][j] = "*";
            }
        }
    }

    public static void generar_cupones(String semilla,int ncupones,String[][] matriz){

        int fila;
        int columna;

        for (int k = 1; k <= ncupones; k++){
            do{
                fila = (int)(Math.random() * 5);
                columna = (int)(Math.random() * 5);

            }while (!matriz[fila][columna].equals("*"));

            matriz[fila][columna] = semilla + k;
        }

        System.out.println("\n\n*---------------------------------*");
        System.out.println("|   MATRIZ GENERADA CON CUPONES   |");
        System.out.println("*---------------------------------*\n");

        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz[i].length; j++){
                System.out.printf("%-15s", matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static String seleccionar_regalo(int numero, String[][] matriz){

        int contador = -1;

        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz[i].length; j++){

                contador++;

                if (contador == numero){
                    if (!matriz[i][j].equals("*")){
                        return "\nHas obtenido un premio!!\nPremio: " + matriz[i][j];

                    }else{
                        return "\nMala suerte.\nNo has obtenido un premio.";
                    }

                }
            }
        }
        return "";
    }

    public static void mostrar_porcentaje_descuento(String[][] codigos, int[][] descuentos, int numero){

        int descuentoAleatorio;
        int contador = -1;



        for (int i = 0; i < codigos.length; i++){
            for (int j = 0; j < codigos[i].length; j++){

                contador++;

                if (numero == contador){
                    if (!codigos[i][j].equals("*")){
                        descuentoAleatorio = (int) (Math.random() * 16) + 10;
                        descuentos[i][j] = descuentoAleatorio;
                        System.out.println("Descuento del " + descuentos[i][j] + "%");
                    }
                }
            }
        }
    }
}
