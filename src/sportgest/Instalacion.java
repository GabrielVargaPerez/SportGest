package sportgest;

/** 
 * Representa toda la instalación deportiva del centro con nombre,
 * tipo, precio por hora y disponibilidad. 
 */

public class Instalacion {

    public static final double IVA = 0.21;
    private static int numeroInstalaciones = 0;

    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;

    public Instalacion(String nombre, String tipo, double precioHora) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.disponible = true;
        numeroInstalaciones++;
    }

    public Instalacion(String nombre, String tipo, double precioHora, boolean disponible) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.disponible = disponible;
        numeroInstalaciones++;
    }

    public Instalacion(Instalacion otra) {
        this.nombre = otra.nombre;
        this.tipo = otra.tipo;
        this.precioHora = otra.precioHora;
        this.disponible = otra.disponible;
        numeroInstalaciones++;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecioHora(double precioHora) {
        if (precioHora >= 0) {
            this.precioHora = precioHora;
        }
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Precio por hora: " + precioHora + " €");
        System.out.println("Disponible: " + disponible);
        System.out.println("---------------------------");
    }

    public double calcularPrecio(int horas) {
        double precioBase = precioHora * horas;
        double precioConIva = precioBase * (1 + IVA);
        return precioConIva;
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

}