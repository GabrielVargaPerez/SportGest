package sportgest;

/**
 * Clase principal. Muestra información de todo el cuento.
 */

public class Main {

    public static void main(String[] args) {
        
        System.out.println("\t=== SportGest ===");

        System.out.println("\nNúmero de instalaciones al inicio: "
                + Instalacion.getNumeroInstalaciones());
        System.out.println();

        Instalacion pista1 = new Instalacion("Pista 1", "Pádel", 12.0);
        Instalacion pista2 = new Instalacion("Pista 2", "Tenis", 15.0, true);
        Instalacion pista3 = new Instalacion(pista1);

        System.out.println("=== Información de las instalaciones ===\n");
        pista1.mostrarInformacion();
        pista2.mostrarInformacion();
        pista3.mostrarInformacion();

        System.out.println("Precio de Pista 1 durante 2 horas (con IVA): "
                + pista1.calcularPrecio(2) + " €");
        System.out.println("---------------------------");

        System.out.println("¿pista 1 y pista 3 mismo objeto? " + (pista1 == pista3));
        System.out.println("Tienen los mismos datos? " + 
                (pista1.getNombre().equals(pista3.getNombre()) && 
                 pista1.getPrecioHora() == pista3.getPrecioHora()));
        System.out.println("---------------------------");

        System.out.println("Número total de instalaciones creadas: "
                + Instalacion.getNumeroInstalaciones());
    }

}