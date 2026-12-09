package sportgest;

import java.time.LocalDate;
import java.time.LocalTime;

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
        Instalacion pista3 = new Instalacion("Pista 3", "Fútbol", 21.0);

        System.out.println("=== Información de las instalaciones ===\n");
        pista1.mostrarInformacion();
        pista2.mostrarInformacion();
        pista3.mostrarInformacion();

        System.out.println("Número total de instalaciones creadas: "
                + Instalacion.getNumeroInstalaciones());
        System.out.println();

        Reserva r1 = new Reserva("1", "Fernando Alonso", pista1,
                LocalDate.of(2026, 11, 25), LocalTime.of(10, 0), 2);

        Reserva r2 = new Reserva("2", "Jesu Cristo", pista2,
                LocalDate.of(2026, 11, 25), LocalTime.of(12, 0), 2);

        System.out.println("=== Reservas ===\n");
        System.out.println(r1.generarDescripcion());
        System.out.println();
        System.out.println(r2.generarDescripcion());
        System.out.println();

        ReservaSocios rs1 = new ReservaSocios("3", "Luis Fernández", pista3,
                LocalDate.of(2026, 11, 26), LocalTime.of(16, 0), 1, "codsocio---");

        System.out.println();
        System.out.println(rs1.generarDescripcion());

    }

}
