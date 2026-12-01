import java.util.Scanner;

public class SorteoCuponesNike {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);

        String[][] matrizCupones = new String[5][5];
        String semilla = "NIKE_BLACK_";
        int ncupones;

        generar_matriz(matrizCupones);

        System.out.print("\nCuántos cupones quieres generar?: ");
        ncupones = sc.nextInt();

        while (ncupones > 25){
            System.out.println("\nEl número de cupones que se pueden generar no puede ser superior a 25.");
            System.out.print("Introduce otro valor: ");
            ncupones = sc.nextInt();
        }

        generar_cupones(semilla,ncupones, matrizCupones);
    }

    public static void generar_matriz(String[][] matriz){
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz[i].length; j++){
                matriz[i][j] = "*";
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void generar_cupones(String semilla,int ncupones,String[][] matriz){

        int contador = 1;
        int fila = 0;
        int columna = 0;
        int posicionY = 0;
        boolean cuponesRellenados = false;

        for (int k = 1; k <= ncupones; k++){
            do{
                fila = (int)(Math.random() * 5);
                columna = (int)(Math.random() * 5);
                matriz[fila][columna] = semilla + k;

            }while (!matriz[fila][columna].equals("*"));
        }


        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz[i].length; j++){
                System.out.printf("%-15s" + matriz[i][j]);
            }
            System.out.println();
        }

//        for (int i = 0; i < matriz.length; i++){
//
//            if (!cuponesRellenados){
//                posicionY = (int)(Math.random() * 5);
//            }
//
//            for (int j = 0; j < matriz[i].length; j++){
//
//                if(contador < ncupones + 1 && j == posicionY){
//                    matriz[i][j] = semilla + contador;
//                    System.out.printf("%-15s", matriz[i][j]);
//                    contador++;
//
//                }else{
//                    matriz[i][j] = "*";
//                    System.out.printf("%-15s", matriz[i][j]);
//                }
//
//                if (i == matriz.length){
//                    cuponesRellenados = true;
//                }
//            }
//            System.out.println();
//        }
    }
}
