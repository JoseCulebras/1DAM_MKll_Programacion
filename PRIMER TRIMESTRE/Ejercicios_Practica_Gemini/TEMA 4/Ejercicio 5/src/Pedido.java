public class Pedido {
    private String codigo;
    private Cliente cliente;
    private double importeBase;
    private boolean urgente = false;

    public Pedido(String codigo, Cliente cliente, double importeBase) {
        this.codigo = codigo;
        this.cliente = cliente;

        if (importeBase < 0){
            this.importeBase = 0;

        }else{
            this.importeBase = importeBase;
        }
    }

    public Pedido(String codigo, Cliente cliente, double importeBase, boolean urgente) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.importeBase = importeBase;
        this.urgente = urgente;

        if (urgente == true){
            this.importeBase = importeBase + 5.0;
        }
    }

    public void calcularTotal(){
        System.out.println("\nImporte final: " + importeBase);
    }

    public void mostrarResumen(){
        System.out.println("\nCódigo: " + codigo);
        System.out.println("Datos del cliente: " + cliente.getNombre() + " | " + cliente.getEmail());
        System.out.println("Estado de urgencia: " + urgente);
        System.out.println("Importe total: " + importeBase);
    }
}
