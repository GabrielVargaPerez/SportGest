package sportgest;

public class Main {

    public static void main(String[] args) {
        
        System.out.println("=== SportGest ===");

        System.out.println("Número de instalaciones al inicio: "
                + Instalacion.getNumeroInstalaciones());
        System.out.println();

        Instalacion pista1 = new Instalacion();
        pista1.nombre = "Pista 1";
        pista1.tipo = "Pádel";
        pista1.precioHora = 12.0;
        pista1.disponible = true;
        Instalacion.numeroInstalaciones++;

        Instalacion pista2 = new Instalacion();
        pista2.nombre = "Pista Central";
        pista2.tipo = "Tenis";
        pista2.precioHora = 15.0;
        pista2.disponible = true;
        Instalacion.numeroInstalaciones++;

        Instalacion sala1 = new Instalacion();
        sala1.nombre = "Sala Polivalente A";
        sala1.tipo = "Sala polivalente";
        sala1.precioHora = 20.0;
        sala1.disponible = false;
        Instalacion.numeroInstalaciones++;

        System.out.println("=== Información de las instalaciones ===");
        pista1.mostrarInformacion();
        pista2.mostrarInformacion();
        sala1.mostrarInformacion();

        System.out.println("Precio de Pista 1 durante 2 horas (con IVA): "
                + pista1.calcularPrecio(2) + " €");
        System.out.println("Precio de Pista Central durante 3 horas (con IVA): "
                + pista2.calcularPrecio(3) + " €");
        System.out.println();

        System.out.println("Cambiamos la disponibilidad de la Sala...");
        sala1.cambiarDisponibilidad(true);
        sala1.mostrarInformacion();

        System.out.println("Número total de instalaciones creadas: "
                + Instalacion.getNumeroInstalaciones());
    }
}
