package sportgest;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {

    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;

    public Reserva(String codigo, String nombreCliente, Instalacion instalacion,
            LocalDate fecha, LocalTime horaInicio, int duracion) {

        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;

    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public Instalacion getInstalacion() {
        return instalacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public LocalTime getHoraFin() {
        return horaInicio.plusHours(duracion);
    }

    public double calcularPrecio() {
        return instalacion.calcularPrecio(duracion);
    }

    public void mostrarInformacion() {

        System.out.println("Código: " + codigo);
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Instalación: " + instalacion.getNombre() + " (" + instalacion.getTipo() + ")");
        System.out.println("Fecha: " + fecha);
        System.out.println("Horario: " + horaInicio + " - " + getHoraFin());
        System.out.println("Precio: " + calcularPrecio() + " €");
        System.out.println("---------------------------");

    }

    public boolean buscarCliente(String texto) {
        return nombreCliente.toLowerCase().contains(texto.toLowerCase());
    }

    public String getNombreClienteMayusculas() {
        return nombreCliente.toUpperCase();
    }

    public String generarDescripcion() {
        
        return "RESERVA " + codigo + "\n"
                + "Cliente: " + nombreCliente + "\n"
                + "Instalación: " + instalacion.getNombre() 
                + " (" + instalacion.getTipo() + ")\n"
                + "Fecha: " + fecha + "\n"
                + "Horario: " + horaInicio + " - " + getHoraFin() + "\n"
                + "Precio: " + String.format("%.2f", calcularPrecio()) + " €";
    
    }

}
