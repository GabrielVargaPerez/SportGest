package sportgest;

public class Main {

    public static void main(String[] args) {

        System.out.println("Número de instalaciones al inicio: "
                + Instalacion.getNumeroInstalaciones());
        System.out.println();

        Instalacion pista1 = new Instalacion();
        pista1.setNombre("Pista 1");
        pista1.setTipo("Pádel");
        pista1.setPrecioHora(12.0);
        pista1.setDisponible(true);
        Instalacion.numeroInstalaciones++;

        Instalacion pista2 = new Instalacion();
        pista2.setNombre("Pista 2");
        pista2.setTipo("Tenis");
        pista2.setPrecioHora(15.0);
        pista2.setDisponible(true);
        Instalacion.numeroInstalaciones++;

        Instalacion pista3 = new Instalacion();
        pista3.setNombre("Pista 3");
        pista3.setTipo("Fútbol");
        pista3.setPrecioHora(20.0);
        pista3.setDisponible(false);
        Instalacion.numeroInstalaciones++;

        System.out.println("=== Información de las instalaciones ===");
        pista1.mostrarInformacion();
        pista2.mostrarInformacion();
        pista3.mostrarInformacion();

        System.out.println("Precio de Pista 1 durante 2 horas (con IVA): "
                + pista1.calcularPrecio(2) + " €");
        System.out.println("Precio de Pista 2 durante 3 horas (con IVA): "
                + pista2.calcularPrecio(3) + " €");
        System.out.println();

        System.out.println("Intentamos poner un precio negativo a Pista 1");
        pista1.setPrecioHora(-15);
        System.out.println("Precio actual de Pista 1: " + pista1.getPrecioHora() + " €");
        System.out.println();

        System.out.println("Cambiamos la disponibilidad de Pista 3");
        pista3.cambiarDisponibilidad(true);
        pista3.mostrarInformacion();

        System.out.println("Número total de instalaciones creadas: "
                + Instalacion.getNumeroInstalaciones());
    }
}