public class MainLibro {
    public static void main (String[] args){
        Libro libro1 = new Libro("9895654", "It", "Stephen King", Libro.Genero.novela);
        Libro libro2 = new Libro("2595451", "Juego de tronos");
        Libro libro3 = new Libro("1564852", "Harry Potter y la piedra filosofal", "J. K. Rowling",250, Libro.Genero.fantasia);
        Libro libro4 = new Libro("3685452", "El señor de los anillos");

        System.out.println(libro1);
        System.out.println(libro2);
        System.out.println(libro3);
        System.out.println(libro4);
    }
}
