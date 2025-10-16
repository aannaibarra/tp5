package situacion2;

public class Ingreso implements Operacion {
    private double monto;
    private String origen;
    private Metadatos metadatos;

    public Ingreso(double monto, String origen, Metadatos metadatos) throws OperacionInvalidaException {
        if (monto <= 0) {
            throw new OperacionInvalidaException("El monto debe ser mayor que cero.");
        }
        if (origen == null || origen.trim().isEmpty()) {
            throw new OperacionInvalidaException("El origen no puede estar vacío.");
        }
        if (metadatos == null || metadatos.getResponsable() == null) {
            throw new OperacionInvalidaException("Se requiere un responsable en los metadatos.");
        }

        this.monto = monto;
        this.origen = origen;
        this.metadatos = metadatos;
    }


    @Override
    public String generarResumen() {
        return "Ingreso registrado: monto=" + monto +
               ", origen=" + origen +
               ", " + metadatos.toString();
    }

    @Override
    public String toString() {
        return "Ingreso [monto=" + monto + ", origen=" + origen + "]";
    }
}