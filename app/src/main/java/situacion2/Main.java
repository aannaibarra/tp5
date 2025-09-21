package situacion2; 

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Pruebas de Operaciones ===");

        Metadatos meta1 = new Metadatos("Ana", "Cobro cliente", "Caja central");
        Metadatos meta2 = new Metadatos("Juan", "Pago proveedor", "Gerencia");
        Metadatos meta3 = new Metadatos("Pedro", "Prueba fallida", "Sin autorizacion");

        Operacion ingresoValido = new Ingreso(1000, "Cliente A", meta1);
        Operacion egresoValido = new Egreso(500, "Proveedor X", "Gerente Juan", meta2);
        Operacion ingresoInvalido = new Ingreso(-50, "", meta3);

        ArrayList<Operacion> operaciones = new ArrayList<>();
        operaciones.add(ingresoValido);
        operaciones.add(egresoValido);
        operaciones.add(ingresoInvalido);

        System.out.println("\n=== Resultados ===");
        for (Operacion op : operaciones) {
            op.validar();
            System.out.println(op.generarResumen());
        }
    }
}