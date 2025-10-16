package situacion2;

public class Egreso implements Operacion {
    private double monto;
    private String destino;
    private String autorizadoPor;
    private Metadatos metadatos;


    public Egreso(double monto, String destino, String autorizadoPor, Metadatos metadatos) throws OperacionInvalidaException {
        if (monto <= 0) {
            throw new OperacionInvalidaException("Para un egreso, el monto debe ser mayor que cero.");
        }
        if (destino == null || destino.trim().isEmpty()) {
            throw new OperacionInvalidaException("El destino del egreso no puede estar vacío.");
        }
        if (autorizadoPor == null || autorizadoPor.trim().isEmpty()) {
            throw new OperacionInvalidaException("El egreso debe tener una persona que lo autoriza.");
        }
        

        this.monto = monto;
        this.destino = destino;
        this.autorizadoPor = autorizadoPor;
        this.metadatos = metadatos;
    }


    @Override
    public String generarResumen() {
        return "Egreso registrado: monto=" + monto +
               ", destino=" + destino +
               ", autorizadoPor=" + autorizadoPor +
               ", " + metadatos.toString();
    }

    @Override
    public String toString() {
        return "Egreso [monto=" + monto + ", destino=" + destino + ", autorizadoPor=" + autorizadoPor + "]";
    }
}