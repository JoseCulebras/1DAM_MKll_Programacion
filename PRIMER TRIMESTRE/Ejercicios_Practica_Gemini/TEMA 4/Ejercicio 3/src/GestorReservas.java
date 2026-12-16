public class GestorReservas {
    private String nombreEvento;
    private int plazasDisponibles;
    private int capacidadMaxima;

    public String getNombreEvento() {
        return nombreEvento;
    }

    public int getPlazasDisponibles() {
        return plazasDisponibles;
    }

    public GestorReservas(String nombreEvento, int capacidadMaxima) {
        this.nombreEvento = nombreEvento;

        if (capacidadMaxima < 1){
            this.capacidadMaxima = 1;

        }else{
            this.capacidadMaxima = capacidadMaxima;
        }

        this.plazasDisponibles = this.capacidadMaxima;
    }

    private boolean hayPlazasDisponibles(int cantidad){
        if (cantidad > 0 && cantidad <= plazasDisponibles){
            return true;

        }else{
            return false;
        }
    }

    public boolean reservar(){
        return reservar(1);
    }

    public boolean reservar(int cantidad){
        if (hayPlazasDisponibles(cantidad)){
            plazasDisponibles -= cantidad;
            return true;

        }else{
            return false;
        }
    }
}
