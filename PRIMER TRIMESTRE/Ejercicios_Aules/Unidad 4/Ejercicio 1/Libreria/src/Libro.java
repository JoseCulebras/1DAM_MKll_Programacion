public class Libro {
    private String codigo;
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private Genero genero;

    enum Genero{
        novela, poesia, teatro, ensayo, cienciaFiccion, fantasia
    }

    public Libro(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = "No name";
        this.genero = Genero.novela;
    }

    public Libro(String codigo, String titulo, String autor, Genero genero) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
    }

    public Libro(String codigo, String titulo, String autor, int numeroPaginas, Genero genero) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        if (numeroPaginas < 0){
            this.numeroPaginas = 0;

        }else{
            this.numeroPaginas = numeroPaginas;
        }
        this.genero = genero;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        if (numeroPaginas < 0){
            this.numeroPaginas = 0;

        }else{
            this.numeroPaginas = numeroPaginas;
        }
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString(){
        return "\n" + titulo + "\nAutor: " + autor + "\nCódigo: " + codigo + "\nGénero: " + genero;
    }
}
