package situacion2;

import java.util.ArrayList;
import java.util.List;

public class LibroContable {
    private List<Operacion> operacionesRegistradas;

    public LibroContable() {
        this.operacionesRegistradas = new ArrayList<>();
    }

   
    public void registrarOperacion(Operacion operacion) {
        operacionesRegistradas.add(operacion);
        System.out.println("INFO: Operación registrada correctamente en el libro contable.");
    }

    public void generarReporte() {
        System.out.println("\n=== REPORTE DEL LIBRO CONTABLE ===");
        if (operacionesRegistradas.isEmpty()) {
            System.out.println("No hay operaciones registradas.");
            return;
        }

        for (Operacion op : operacionesRegistradas) {
            System.out.println(op.generarResumen());
        }
        System.out.println("==================================");
    }
}
