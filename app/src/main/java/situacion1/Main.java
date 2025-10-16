package situacion1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        GestorDocumentos gestor = new GestorDocumentos();

        System.out.println("--- INTENTANDO AGREGAR DOCUMENTOS ---");
        try {
            gestor.agregarDocumento(new Informe("Informe Anual", "Ana Pérez", LocalDate.now(), "Ventas...", 15));
            gestor.agregarDocumento(new Acta("Acta de Directorio", "Laura Martínez", LocalDate.now(), LocalDateTime.now(), LocalDateTime.now().plusHours(2), Arrays.asList("Ana", "Juan"), Arrays.asList("Presupuesto")));
            gestor.agregarDocumento(new Resolucion("Resolución 123", "Juan Gómez", LocalDate.now(), 123, "Presupuesto aprobado."));
        
           
            System.out.println("\n--- Intentando agregar duplicado... ---");
            gestor.agregarDocumento(new Informe("Informe Anual", "Carlos Ruiz", LocalDate.now(), "Otro contenido...", 5));

        } catch (ValidacionException e) {
            System.err.println("ERROR AL AGREGAR: " + e.getMessage());
        }
        
        System.out.println("\n--- INTENTANDO AGREGAR DOCUMENTO INVÁLIDO ---");
        try {

            gestor.agregarDocumento(new Informe("Informe Inválido", "Carlos Ruiz", LocalDate.now(), "", 0));
        } catch (ValidacionException e) {
            System.err.println("ERROR AL AGREGAR: " + e.getMessage());
        }

        System.out.println("\n--- DOCUMENTOS ORDENADOS POR TÍTULO ---");
        List<Documento> documentosOrdenados = gestor.obtenerDocumentosOrdenadosPorTitulo();
        for (Documento doc : documentosOrdenados) {
            System.out.println(" - " + doc.getTitulo() + " (Autor: " + doc.getAutor() + ")");
        }
    }
}