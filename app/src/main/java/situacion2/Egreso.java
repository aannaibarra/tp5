package situacion2; 

public class Egreso implements Operacion {
    private double monto;
    private String destino;
    private String autorizadoPor;
    private Metadatos metadatos;
    private boolean registrado;

    public Egreso(double monto, String destino, String autorizadoPor, Metadatos metadatos) {
        this.monto = monto;
        this.destino = destino;
        this.autorizadoPor = autorizadoPor;
        this.metadatos = metadatos;
    }

    @Override
    public boolean validar() {
        registrado = (monto > 0 && destino != null && !destino.isEmpty()
                      && autorizadoPor != null && !autorizadoPor.isEmpty());
        return registrado;
    }

    @Override
    public String generarResumen() {
        if (registrado) {
            return "Egreso registrado: monto=" + monto +
                   ", destino=" + destino +
                   ", autorizadoPor=" + autorizadoPor +
                   ", " + metadatos.toString();
        } else {
            return "ALERTA: Egreso invalido (monto debe ser > 0, destino y autorizacion requeridos)";
        }
    }

    @Override
    public String toString() {
        return "Egreso [monto=" + monto + ", destino=" + destino + ", autorizadoPor=" + autorizadoPor + "]";
    }
}