package situacion2;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Registro Contable ===");

        LibroContable miLibro = new LibroContable();

        Metadatos meta1 = new Metadatos("Ana", "Cobro cliente", "Caja central");
        Metadatos meta2 = new Metadatos("Juan", "Pago proveedor", "Gerencia");

        try {
            Operacion ingresoValido = new Ingreso(1000, "Cliente A", meta1);
            miLibro.registrarOperacion(ingresoValido);

            Operacion egresoValido = new Egreso(500, "Proveedor X", "Gerente Juan", meta2);
            miLibro.registrarOperacion(egresoValido);

            System.out.println("\nIntentando registrar una operación inválida...");
            Operacion ingresoInvalido = new Ingreso(-50, "Cliente B", meta1);
            miLibro.registrarOperacion(ingresoInvalido); 

        } catch (OperacionInvalidaException e) {
            System.err.println("ERROR: No se pudo crear la operación. Razón: " + e.getMessage());
        }

        miLibro.generarReporte();
    }
}