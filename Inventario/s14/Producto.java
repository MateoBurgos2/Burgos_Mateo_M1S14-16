package s14;

/**
 * Producto donado (versión concreta de la Sesión 14).
 * Los métodos diasAlerta(), prioridad() y almacenamiento() se sobrescriben en las subclases.
 * Autor: Mateo Burgos | Fecha: 2026-12-06
 */
public class Producto {
    private final String codigo;
    private final String nombre;
    private int cantidad;

    public Producto(String codigo, String nombre, int cantidad) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.cantidad = cantidad;
    }

    /** Días antes de la caducidad en que se debe dar la alerta (valor base). */
    public int diasAlerta() { return 30; }

    /** Prioridad de despacho: mayor número significa más urgente (valor base). */
    public int prioridad() { return 1; }

    /** Indicación de almacenamiento (valor base). */
    public String almacenamiento() { return "Estante general"; }

    /** Retira unidades del stock; lanza excepción si no alcanzan. */
    public void retirar(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades a retirar deben ser mayores que cero");
        }
        if (unidades > cantidad) {
            throw new IllegalStateException("Stock insuficiente: hay " + cantidad + " y se piden " + unidades);
        }
        cantidad -= unidades;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + codigo + " " + nombre + " x" + cantidad + "]";
    }
}
