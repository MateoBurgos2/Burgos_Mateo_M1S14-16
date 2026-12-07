package s16;

/** Contrato para objetos que pueden mostrarse como una línea CSV (sin datos personales completos). */
public interface Exportable {
    /** Encabezado de las columnas del CSV. */
    String encabezadoCsv();

    /**
     * Convierte el objeto en una línea CSV.
     *
     * @return línea con campos separados por coma, sin salto de línea
     */
    String aCsv();
}
