import java.util.Scanner;

public class CazandoAlimañas {
    public static void main(String[] args) {
        String[][] matriz = new String[4][4];

        int forma = tipoAlimanya();
        char[][] tablero = new char[4][4];

        System.out.println("\n*----------------------*");
        System.out.println("|   CAZANDO ALIMAÑAS   |");
        System.out.println("*----------------------*");

        System.out.println("\nDisponemos de un tablero de 4x4 en el cual hay ubicada una alimaña en 4 posiciones consecutivas.");
        System.out.println("Trata de eliminar esta con 8 disparos.\n");
        generarAlimanya(forma, tablero);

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

        System.out.println("\nForma: " + forma);
    }

    public static boolean disparar(int disparo, char[][] tablero) {
        Scanner sc = new Scanner(System.in);

        String opcion;
        int contadorDisparo = 1;
        int contadorPosicionMatriz = -1;
        int contadorPartes = 4;

        if (contadorPartes != 0){
            System.out.println("\n- Disparar (d)");
            System.out.println("- Nueva partida (n)");
            System.out.println("- Salir (s)");

            System.out.println("\nIntroduce una opción: ");
            opcion = sc.next();

            switch (opcion){
                case "d":
                    while (contadorDisparo != 8) {
                        System.out.println("\nIntroduce la posición para el disparo Nº" + contadorDisparo);
                        disparo = sc.nextInt();

                        contadorDisparo++;

                        for (int i = 0; i < tablero.length; i++) {
                            for (int j = 0; j < tablero[i].length; j++) {
                                contadorPosicionMatriz++;
                                if (contadorPosicionMatriz == disparo) {
                                    tablero[i][j] = 'X';
                                    return true;

                                }else if (tablero[i][j] == '*' || tablero[i][j] == 'X'){
                                    return false;
                                }

                            }
                        }

                        if (disparar(disparo, tablero) == true) {

                            contadorPartes = contadorPartes - 1;

                            System.out.println("\nTocada, te quedan " + contadorPartes + " partes.");
                        }
                    }
                    break;

                case "n":
            }

            if (opcion.equalsIgnoreCase("d")) {


            }
        }
    }
}
