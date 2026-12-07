package s16;

import java.util.List;

/** Contrato para objetos que se pueden validar y explicar por qué no son válidos. */
public interface Validable {
    /**
     * Revisa las reglas del objeto.
     *
     * @return lista de problemas encontrados; vacía si todo está bien
     */
    List<String> validar();

    /** Método por defecto: es válido cuando no hay problemas. */
    default boolean esValido() {
        return validar().isEmpty();
    }
}
