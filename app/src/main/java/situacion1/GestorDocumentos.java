package situacion1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class GestorDocumentos {
    private HashMap<String, Documento> documentos;

    public GestorDocumentos() {
        this.documentos = new HashMap<>();
    }

    public void agregarDocumento(Documento doc) throws ValidacionException {
        doc.validarFormato();

        if (documentos.containsKey(doc.getTitulo())) {
            throw new ValidacionException("Ya existe un documento con el título: " + doc.getTitulo());
        }

        documentos.put(doc.getTitulo(), doc);
        System.out.println("Documento '" + doc.getTitulo() + "' agregado correctamente.");
    }

    public List<Documento> obtenerTodosLosDocumentos() {
        return new ArrayList<>(documentos.values());
    }

    public List<Documento> obtenerDocumentosOrdenadosPorTitulo() {
        List<Documento> lista = obtenerTodosLosDocumentos();
        
        lista.sort(Comparator.comparing(Documento::getTitulo));
        
        return lista;
    }
}