import java.util.Scanner;

public class CazandoAlimañas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int forma;
        char[][] tablero = new char[4][4];
        String opcion;
        int disparo;
        int contadorPartes;
        int contadorDisparo;

        System.out.println("\n*----------------------*");
        System.out.println("|   CAZANDO ALIMAÑAS   |");
        System.out.println("*----------------------*");

        System.out.println("\nDisponemos de un tablero de 4x4 en el cual hay ubicada una alimaña en 4 posiciones consecutivas.");
        System.out.println("Trata de eliminar esta con 8 disparos.\n");

        try {
            do{
                forma = tipoAlimanya();
                contadorPartes = 4;
                contadorDisparo = 0;

                generarAlimanya(forma, tablero);

                System.out.println("\n- Disparar (d)");
                System.out.println("- Nueva partida (n)");
                System.out.println("- Salir (s)");

                System.out.print("\nIntroduce una opción: ");
                opcion = sc.next();

                while (!opcion.equalsIgnoreCase("d") && !opcion.equalsIgnoreCase("n" ) && !opcion.equalsIgnoreCase("s")){
                    System.out.print("\nERROR: Introduce una opción válida: ");
                    opcion = sc.next();
                }

                if (opcion.equalsIgnoreCase("d")){

                    while (contadorDisparo <= 8){
                        contadorDisparo++;
                        System.out.print("\nIntroduce la posición para el disparo Nº" + contadorDisparo + ": ");
                        disparo = sc.nextInt();

                        while (disparo < 0 || disparo > 15){
                            System.out.print("\nERROR: Introduce una posición comprendida entre 0 y 15 (disparo Nº" + contadorDisparo + "): ");
                            disparo = sc.nextInt();
                        }

                        if (disparar(disparo, tablero)){
                            contadorPartes--;
                            System.out.println("\nTocada, te quedan " + contadorPartes + " partes.");
                        }

                        if (contadorPartes == 0){
                            System.out.println("\n* ¡Buen cazador! *");
                            System.out.println("La alimaña ha sido eliminada con " + contadorDisparo + " disparos.\n");
                            break;
                        }

                        if (contadorPartes > 0 && contadorDisparo == 8){
                            System.out.println("\n* Se te ha escapado la alimaña, te han faltado " + contadorPartes + " partes. *\n");
                            break;
                        }
                    }
                }

                if (opcion.equalsIgnoreCase("s")){
                    System.out.println("\nHasta la próxima!!");
                }

            }while (!opcion.equalsIgnoreCase("s"));

        } catch (Exception e) {
            System.out.println("\nERROR: Debes introducir un valor válido.");;
        }
    }

    public static int tipoAlimanya() {

        return (int) (Math.random() * 4) + 1;
    }

    public static void generarAlimanya(int forma, char[][] tablero) {

        int linea = (int) (Math.random() * 4);
        int columna = (int) (Math.random() * 4);
        int contador = 3;

        switch (forma) {
            case 1:
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero[i].length; j++) {

                        tablero[i][j] = '*';

                        if (i == linea) {
                            tablero[i][j] = '@';
                        }

                        System.out.print(tablero[i][j] + "\t");
                    }
                    System.out.println();
                }
                break;

            case 2:
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero[i].length; j++) {

                        tablero[i][j] = '*';

                        if (j == columna) {
                            tablero[i][j] = '@';
                        }

                        System.out.print(tablero[i][j] + "\t");
                    }
                    System.out.println();
                }
                break;

            case 3:
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero[i].length; j++) {

                        tablero[i][j] = '*';

                        if (i == j) {
                            tablero[i][j] = '@';
                        }

                        System.out.print(tablero[i][j] + "\t");
                    }
                    System.out.println();
                }
                break;

            case 4:
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero[i].length; j++) {

                        tablero[i][j] = '*';

                        if (j == contador) {
                            tablero[i][j] = '@';
                            contador--;
                        }

                        System.out.print(tablero[i][j] + "\t");
                    }
                    System.out.println();
                }
                break;
        }
    }

    public static boolean disparar(int disparo, char[][] tablero) {

        int contadorPosicionMatriz = -1;

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {

                contadorPosicionMatriz++;

                if (contadorPosicionMatriz == disparo){
                    if (tablero[i][j] == '@'){

                        tablero[i][j] = 'X';
                        return true;

                    }else if (tablero[i][j] == '*' || tablero[i][j] == 'X'){

                        System.out.println("\nDisparo fallido.");
                        return false;
                    }
                }
            }
        }
        return false;
    }
}
