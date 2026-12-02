package sportgest;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SportGest ===");
        
        Instalacion pista1 = new Instalacion();
        pista1.nombre = "Pista 1";
        pista1.tipo = "Pádel";
        pista1.precioHora = 12.0;
        pista1.disponible = true;

        Instalacion pista2 = new Instalacion();
        pista2.nombre = "Pista Central";
        pista2.tipo = "Tenis";
        pista2.precioHora = 15.0;
        pista2.disponible = true;

        Instalacion sala1 = new Instalacion();
        sala1.nombre = "Sala Polivalente A";
        sala1.tipo = "Sala polivalente";
        sala1.precioHora = 20.0;
        sala1.disponible = false;
        
        // Nombra las tres instalaciones
        
        System.out.println("--- Instalación 1 ---");
        System.out.println("Nombre: " + pista1.nombre);
        System.out.println("Tipo: " + pista1.tipo);
        System.out.println("Precio/hora: " + pista1.precioHora + " €");
        System.out.println("Disponible: " + pista1.disponible);
        System.out.println();

        System.out.println("--- Instalación 2 ---");
        System.out.println("Nombre: " + pista2.nombre);
        System.out.println("Tipo: " + pista2.tipo);
        System.out.println("Precio/hora: " + pista2.precioHora + " €");
        System.out.println("Disponible: " + pista2.disponible);
        System.out.println();

        System.out.println("--- Instalación 3 ---");
        System.out.println("Nombre: " + sala1.nombre);
        System.out.println("Tipo: " + sala1.tipo);
        System.out.println("Precio/hora: " + sala1.precioHora + " €");
        System.out.println("Disponible: " + sala1.disponible);
    }
}
