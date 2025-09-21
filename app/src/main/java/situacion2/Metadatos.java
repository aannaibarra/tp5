package situacion2; 

import java.time.LocalDate;

public class Metadatos {
    private String responsable;
    private String proposito;
    private String criterioAutorizacion;
    private LocalDate fecha;

    public Metadatos(String responsable, String proposito, String criterioAutorizacion) {
        this.responsable = responsable;
        this.proposito = proposito;
        this.criterioAutorizacion = criterioAutorizacion;
        this.fecha = LocalDate.now();
    }

    public String getResponsable() { return responsable; }
    public String getProposito() { return proposito; }
    public String getCriterioAutorizacion() { return criterioAutorizacion; }
    public LocalDate getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Responsable=" + responsable +
               ", Propósito=" + proposito +
               ", CriterioAutorización=" + criterioAutorizacion +
               ", Fecha=" + fecha;
    }
}