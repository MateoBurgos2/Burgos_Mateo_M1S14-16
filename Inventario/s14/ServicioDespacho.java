package s14;

/**
 * Servicio con sobrecargas de despachar. Guarda la firma de la última sobrecarga invocada
 * para poder construir la tabla "llamada → método invocado".
 */
public class ServicioDespacho {
    private String ultimaFirma = "(ninguna)";

    public String getUltimaFirma() { return ultimaFirma; }

    /** Sobrecarga 1: una unidad de un producto. */
    public int despachar(Producto p) {
        ultimaFirma = "despachar(Producto)";
        return despachar(p, 1, "sin destinatario", false);
    }

    /** Sobrecarga 2: una cantidad de un producto. */
    public int despachar(Producto p, int cantidad) {
        ultimaFirma = "despachar(Producto, int)";
        return despachar(p, cantidad, "sin destinatario", false);
    }

    /** Sobrecarga 3: cantidad y nombre del destinatario. */
    public int despachar(Producto p, int cantidad, String destinatario) {
        ultimaFirma = "despachar(Producto, int, String)";
        return despachar(p, cantidad, destinatario, false);
    }

    /** Sobrecarga 4 (varargs): una unidad de cada producto recibido; devuelve el total despachado. */
    public int despachar(Producto... productos) {
        ultimaFirma = "despachar(Producto...)";
        int total = 0;
        for (Producto p : productos) {
            total += despachar(p, 1, "sin destinatario", false);
        }
        ultimaFirma = "despachar(Producto...)";
        return total;
    }

    /** Sobrecarga 5 (privada, interna): trabajo común. El último parámetro evita confundirla con las públicas. */
    private int despachar(Producto p, int cantidad, String destinatario, boolean interno) {
        if (p == null) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (destinatario == null || destinatario.isBlank()) {
            throw new IllegalArgumentException("El destinatario es obligatorio");
        }
        p.retirar(cantidad);
        return cantidad;
    }
}
