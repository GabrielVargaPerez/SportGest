package sportgest;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaSocios extends Reserva {

    private String numeroSocio;

    public ReservaSocios(String codigo, String nombreCliente, Instalacion instalacion,
            LocalDate fecha, LocalTime horaInicio, int duracion,
            String numeroSocio) {
        super(codigo, nombreCliente, instalacion, fecha, horaInicio, duracion);
        this.numeroSocio = numeroSocio;
    }

    public String getNumeroSocio() {
        return numeroSocio;
    }

    public void setNumeroSocio(String numeroSocio) {
        this.numeroSocio = numeroSocio;
    }

    @Override

    public String generarDescripcion() {
        return super.generarDescripcion() + "\nNúmero de socio: " + numeroSocio;
    }
}
