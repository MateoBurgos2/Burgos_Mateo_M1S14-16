package s16;

import java.util.List;

/** Exporta cualquier lista de Exportable: solo conoce la interfaz, no las clases concretas. */
public final class ExportadorCsv {
    private ExportadorCsv() { }

    public static String exportar(List<? extends Exportable> elementos) {
        if (elementos == null || elementos.isEmpty()) {
            throw new IllegalArgumentException("No hay elementos para exportar");
        }
        StringBuilder sb = new StringBuilder(elementos.get(0).encabezadoCsv());
        for (Exportable e : elementos) {
            sb.append('\n').append(e.aCsv());
        }
        return sb.toString();
    }
}
