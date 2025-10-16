package situacion1;


import java.time.LocalDate;


public abstract class Documento {
    private String titulo;
    private String autor;
    private LocalDate fechaDeEmision;

    // Constructor
    public Documento(String titulo, String autor, LocalDate fechaDeEmision) {
        this.titulo = titulo;
        this.autor = autor;
        this.fechaDeEmision = fechaDeEmision;
    }

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public LocalDate getFechaDeEmision() { return fechaDeEmision; }
    public void setFechaDeEmision(LocalDate fechaDeEmision) { this.fechaDeEmision = fechaDeEmision; }

    // Métodos abstractos (cada subclase los implementa)
    public abstract void validarFormato() throws ValidacionException;
    public abstract void registrarEmision();
    public abstract String generarResumen();

    @Override
    public String toString() {
        return "Documento [titulo=" + titulo + ", autor=" + autor + ", fechaDeEmision=" + fechaDeEmision + "]";
    }
}