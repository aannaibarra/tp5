package situacion1;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        // Crear un Informe
        Informe informe = new Informe(
                "Informe de Ventas",
                "Ana Pérez",
                LocalDate.now(),
                "Resumen de ventas trimestrales.",
                15
        );

        // Crear una Resolución
        Resolucion resolucion = new Resolucion(
                "Resolución Nº 123",
                "Juan Gómez",
                LocalDate.now(),
                123,
                "Se aprueba el presupuesto anual."
        );

        // Crear un Acta
        List<String> asistentes = Arrays.asList("Ana", "Juan", "Pedro");
        List<String> temas = Arrays.asList("Presupuesto", "Nuevos proyectos");

        Acta acta = new Acta(
                "Acta de Reunión",
                "Laura Martínez",
                LocalDate.now(),
                LocalDateTime.of(2025, 9, 18, 10, 0),
                LocalDateTime.of(2025, 9, 18, 12, 0),
                asistentes,
                temas
        );

        // Probar métodos
        System.out.println("=== Pruebas de Objetos ===");
        System.out.println(informe);
        System.out.println(resolucion);
        System.out.println(acta);

        System.out.println("\n=== Resúmenes ===");
        System.out.println(informe.generarResumen());
        System.out.println(resolucion.generarResumen());
        System.out.println(acta.generarResumen());

        System.out.println("\n=== Registro de Emisión ===");
        informe.registrarEmision();
        resolucion.registrarEmision();
        acta.registrarEmision();
    }
}