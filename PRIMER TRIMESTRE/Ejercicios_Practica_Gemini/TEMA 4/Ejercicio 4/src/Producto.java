public class Producto {
    private String codigo;
    private String nombre;
    private double precio;

    private static int contadorProductos = 0;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;

        if (precio < 0){
            this.precio = 0;
            contadorProductos++;

        }else{
            this.precio = precio;
            contadorProductos++;
        }
    }

    public Producto(Producto copia) {
        this.codigo = copia.codigo;
        this.nombre = copia.nombre;
        this.precio = copia.precio;
        contadorProductos++;
    }

    public static int getContadorProductos(){
        return contadorProductos;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
