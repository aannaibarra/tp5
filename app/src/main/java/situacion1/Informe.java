package situacion1;


import java.time.LocalDate;

public class Informe extends Documento {
    private String contenido;
    private int paginas;

    public Informe(String titulo, String autor, LocalDate fechaDeEmision, String contenido, int paginas) {
        super(titulo, autor, fechaDeEmision);
        this.contenido = contenido;
        this.paginas = paginas;
    }

    // Getters y Setters
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) { this.paginas = paginas; }

    // Implementaciones
   @Override
    public void validarFormato() throws ValidacionException {
    if (paginas <= 0) {
        throw new ValidacionException("El informe debe tener al menos una página.");
    }
    if (contenido == null || contenido.isEmpty()) {
        throw new ValidacionException("El informe no puede tener contenido vacío.");
    }
}


    @Override
    public void registrarEmision() {
        System.out.println("Informe registrado en fecha: " + getFechaDeEmision());
    }

    @Override
    public String generarResumen() {
        return "Informe resumen: " + getTitulo() + " (" + paginas + " páginas)";
    }

    @Override
    public String toString() {
        return super.toString() + " Informe [contenido=" + contenido + ", paginas=" + paginas + "]";
    }
}