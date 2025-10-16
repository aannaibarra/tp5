package situacion1;

import java.time.LocalDate;


public class Resolucion extends Documento {
    private int numResoluc;
    private String fundamento;

    public Resolucion(String titulo, String autor, LocalDate fechaDeEmision, int numResoluc, String fundamento) {
        super(titulo, autor, fechaDeEmision);
        this.numResoluc = numResoluc;
        this.fundamento = fundamento;
    }

    // Getters y Setters
    public int getNumResoluc() { return numResoluc; }
    public void setNumResoluc(int numResoluc) { this.numResoluc = numResoluc; }

    public String getFundamento() { return fundamento; }
    public void setFundamento(String fundamento) { this.fundamento = fundamento; }

    // Implementaciones
    @Override
    public void validarFormato() throws ValidacionException {
    if (numResoluc <= 0) {
        throw new ValidacionException("El número de resolución debe ser positivo.");
    }
    if (fundamento == null || fundamento.isEmpty()) {
        throw new ValidacionException("La resolución debe tener un fundamento.");
    }
}

    @Override
    public void registrarEmision() {
        System.out.println("Resolución Nº " + numResoluc + " emitida el " + getFechaDeEmision());
    }

    @Override
    public String generarResumen() {
        return "Resolución Nº " + numResoluc + ": " + fundamento;
    }

    @Override
    public String toString() {
        return super.toString() + " Resolucion [numResoluc=" + numResoluc + ", fundamento=" + fundamento + "]";
    }
}