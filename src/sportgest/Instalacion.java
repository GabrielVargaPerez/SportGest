package sportgest;

public class Instalacion {

    public static final double IVA = 0.21;

    public static int numeroInstalaciones = 0;

    public String nombre;
    public String tipo;
    public double precioHora;
    public boolean disponible;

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