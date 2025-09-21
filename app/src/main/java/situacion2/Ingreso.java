package situacion2; 


public class Ingreso implements Operacion {
    private double monto;
    private String origen;
    private Metadatos metadatos;
    private boolean registrado;

    public Ingreso(double monto, String origen, Metadatos metadatos) {
        this.monto = monto;
        this.origen = origen;
        this.metadatos = metadatos;
    }

    @Override
    public boolean validar() {
        registrado = (monto > 0 && origen != null && !origen.isEmpty()
                      && metadatos.getResponsable() != null);
        return registrado;
    }

    @Override
    public String generarResumen() {
        if (registrado) {
            return "Ingreso registrado: monto=" + monto +
                   ", origen=" + origen +
                   ", " + metadatos.toString();
        } else {
            return "ALERTA: Ingreso invalido (monto debe ser > 0, origen y responsable requeridos)";
        }
    }

    @Override
    public String toString() {
        return "Ingreso [monto=" + monto + ", origen=" + origen + "]";
    }
}