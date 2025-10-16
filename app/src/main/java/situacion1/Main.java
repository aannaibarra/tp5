package situacion1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import situacion1.excepciones.ValidacionException; 

public class Main {
    public static void main(String[] args) {
       
        Informe informeValido = new Informe("Informe de Ventas", "Ana Pérez", LocalDate.now(), "Resumen...", 15);
        Acta actaValida = new Acta("Acta de Reunión", "Laura Martínez", LocalDate.now(), LocalDateTime.now(), LocalDateTime.now().plusHours(2), Arrays.asList("Ana", "Juan"), Arrays.asList("Presupuesto"));

        Informe informeInvalido = new Informe("Informe Vacío", "Carlos Ruiz", LocalDate.now(), "", 0);

        List<Documento> documentos = Arrays.asList(informeValido, actaValida, informeInvalido);

        System.out.println("=== Validando Documentos ===");
        for (Documento doc : documentos) {
            try {
                doc.validarFormato();
                System.out.println("  - El documento '" + doc.getTitulo() + "' es VÁLIDO.");
                System.out.println("    Resumen: " + doc.generarResumen());
                doc.registrarEmision();

            } catch (ValidacionException e) {
                System.out.println("  - El documento '" + doc.getTitulo() + "' es INVÁLIDO.");
                System.out.println("    Error: " + e.getMessage()); 
            }
            System.out.println("--------------------");
        }
    }
}