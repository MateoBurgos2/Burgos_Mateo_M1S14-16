package s16;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Producto donado: clase abstracta con el método plantilla {@link #despachar(int)} (final).
 * Las subclases definen la categoría, los días de alerta y la regla para poder despachar.
 * Autor: Mateo Burgos | Fecha: 2026-12-06
 */
public abstract class Producto implements Comparable<Producto>, Exportable, Validable {
    /** Comparador por cantidad ascendente (se usa también como lambda en el menú). */
    public static final Comparator<Producto> POR_CANTIDAD = (a, b) -> Integer.compare(a.cantidad, b.cantidad);


    private final String codigo;
    private final String nombre;
    private int cantidad;

    protected Producto(String codigo, String nombre, int cantidad) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.codigo = codigo.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.cantidad = cantidad;
    }


    /** Categoría legible del producto (por ejemplo, ALIMENTO). */
    public abstract String categoria();

    /** Días antes de la caducidad en que se avisa. */
    public abstract int diasAlerta();

    /** Indica si, por su estado, el producto puede salir hoy. */
    public abstract boolean puedeDespacharse();

    /** Gancho opcional que las subclases pueden usar tras un despacho. No hace nada por defecto. */
    protected void despuesDeDespachar(int unidades) { }

    /**
     * Método plantilla: fija el orden de los pasos y no se puede sobrescribir.
     *
     * @param unidades unidades a despachar (mayor que cero)
     * @return unidades que quedan en stock
     * @throws IllegalArgumentException si las unidades no son mayores que cero
     * @throws IllegalStateException si el producto no puede despacharse o no alcanza el stock
     */
    public final int despachar(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades a despachar deben ser mayores que cero");
        }
        if (!puedeDespacharse()) {
            throw new IllegalStateException("El producto " + codigo + " no puede despacharse (" + categoria() + ")");
        }
        if (unidades > cantidad) {
            throw new IllegalStateException("Stock insuficiente: hay " + cantidad + " y se piden " + unidades);
        }
        cantidad -= unidades;
        despuesDeDespachar(unidades);
        return cantidad;
    }

    /** Suma unidades al stock. */
    public void ingresar(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades a ingresar deben ser mayores que cero");
        }
        cantidad += unidades;
    }

    @Override
    public int compareTo(Producto otro) {
        return codigo.compareTo(otro.codigo);
    }

    @Override
    public List<String> validar() {
        List<String> problemas = new ArrayList<>();
        if (cantidad == 0) {
            problemas.add("Sin stock");
        }
        if (!puedeDespacharse()) {
            problemas.add("No puede despacharse");
        }
        return problemas;
    }

    @Override
    public String encabezadoCsv() { return "codigo,nombre,categoria,cantidad"; }

    @Override
    public String aCsv() {
        return codigo + "," + nombre.replace(",", " ") + "," + categoria() + "," + cantidad;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }

    @Override
    public String toString() {
        return categoria() + " " + codigo + " " + nombre + " x" + cantidad;
    }
}
