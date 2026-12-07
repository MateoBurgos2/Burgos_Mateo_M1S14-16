package s14;

import java.util.function.Supplier;

/** Utilidad de pruebas: compara el resultado esperado con el obtenido e imprime cada caso. */
final class Verificador {
    private static int aprobados = 0;
    private static int total = 0;

    private Verificador() { }

    static void caso(String id, String entrada, String esperado, Supplier<Object> accion) {
        String obtenido;
        try {
            obtenido = String.valueOf(accion.get());
        } catch (RuntimeException e) {
            obtenido = e.getClass().getSimpleName() + ": " + e.getMessage();
        }
        registrar(id, entrada, esperado, obtenido, esperado.equals(obtenido));
    }

    static void rechazo(String id, String entrada, Class<? extends RuntimeException> tipo, Runnable accion) {
        String obtenido;
        boolean ok;
        try {
            accion.run();
            obtenido = "sin excepción";
            ok = false;
        } catch (RuntimeException e) {
            obtenido = e.getClass().getSimpleName() + ": " + e.getMessage();
            ok = tipo.isInstance(e);
        }
        registrar(id, entrada, tipo.getSimpleName(), obtenido, ok);
    }

    private static void registrar(String id, String entrada, String esperado, String obtenido, boolean ok) {
        total++;
        if (ok) {
            aprobados++;
        }
        System.out.println("[" + (ok ? "OK" : "FALLA") + "] " + id + " | " + entrada);
        System.out.println("      esperado: " + esperado + " | obtenido: " + obtenido);
    }

    static void resumen() {
        System.out.println("\nResultado: " + aprobados + "/" + total + " casos aprobados");
    }
}
