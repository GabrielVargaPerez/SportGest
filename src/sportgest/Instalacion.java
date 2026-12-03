package sportgest;

public class Instalacion {

    public static final double IVA = 0.21;
    public static int numeroInstalaciones = 0;

    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;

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