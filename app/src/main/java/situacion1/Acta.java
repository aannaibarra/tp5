package situacion1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


public class Acta extends Documento {
    private LocalDateTime fechaInicioSesion;
    private LocalDateTime fechaFinSesion;
    private List<String> asistentes;
    private List<String> temasTratados;

    public Acta(String titulo, String autor, LocalDate fechaDeEmision,
                LocalDateTime fechaInicioSesion, LocalDateTime fechaFinSesion,
                List<String> asistentes, List<String> temasTratados) {
        super(titulo, autor, fechaDeEmision);
        this.fechaInicioSesion = fechaInicioSesion;
        this.fechaFinSesion = fechaFinSesion;
        this.asistentes = asistentes;
        this.temasTratados = temasTratados;
    }

    // Getters y Setters
    public LocalDateTime getFechaInicioSesion() { return fechaInicioSesion; }
    public void setFechaInicioSesion(LocalDateTime fechaInicioSesion) { this.fechaInicioSesion = fechaInicioSesion; }

    public LocalDateTime getFechaFinSesion() { return fechaFinSesion; }
    public void setFechaFinSesion(LocalDateTime fechaFinSesion) { this.fechaFinSesion = fechaFinSesion; }

    public List<String> getAsistentes() { return asistentes; }
    public void setAsistentes(List<String> asistentes) { this.asistentes = asistentes; }

    public List<String> getTemasTratados() { return temasTratados; }
    public void setTemasTratados(List<String> temasTratados) { this.temasTratados = temasTratados; }

    // Implementaciones
    @Override
    public void validarFormato() throws ValidacionException {
    if (fechaInicioSesion == null || fechaFinSesion == null) {
        throw new ValidacionException("Las fechas de inicio y fin de sesión no pueden ser nulas.");
    }
    if (asistentes == null || asistentes.isEmpty()) {
        throw new ValidacionException("El acta debe tener al menos un asistente.");
    }
}

    @Override
    public void registrarEmision() {
        System.out.println("Acta registrada en fecha: " + getFechaDeEmision());
    }

    @Override
    public String generarResumen() {
        return "Acta de sesión (" + asistentes.size() + " asistentes, " + temasTratados.size() + " temas tratados)";
    }

    @Override
    public String toString() {
        return super.toString() + " Acta [fechaInicio=" + fechaInicioSesion +
                ", fechaFin=" + fechaFinSesion +
                ", asistentes=" + asistentes +
                ", temasTratados=" + temasTratados + "]";
    }
}