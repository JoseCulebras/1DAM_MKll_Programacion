public class CazandoAlimañas {
    public static void main (String[] args){
        String[][] matriz = new String[4][4];

        System.out.println(tipoAlimanya());

    }

    public static int tipoAlimanya(){

        int forma;

        forma = (int)(Math.random() * 4) + 1;

        return forma;
    }

    public static void generarAlimanya(int forma, char[][] tablero){

    }

//    enum formas{
//        EN_LINEA, EN_COLUMNA, EN_DIAGONAL_IZQ_DER, EN_DIAGONAL_DER_IZQ
//    }
}
