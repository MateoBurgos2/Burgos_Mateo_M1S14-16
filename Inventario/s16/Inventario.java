package s16;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/** Colección de productos del sistema; ordena con Comparable y con un Comparator lambda. */
public class Inventario {
    private final List<Producto> productos = new ArrayList<>();

    public void agregar(Producto p) {
        if (p == null) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (buscar(p.getCodigo()).isPresent()) {
            throw new IllegalArgumentException("Ya existe el código " + p.getCodigo());
        }
        productos.add(p);
    }

    public Optional<Producto> buscar(String codigo) {
        String c = codigo == null ? "" : codigo.trim().toUpperCase();
        return productos.stream().filter(p -> p.getCodigo().equals(c)).findFirst();
    }

    public int despachar(String codigo, int unidades) {
        return buscar(codigo)
            .orElseThrow(() -> new IllegalArgumentException("No existe el código " + codigo))
            .despachar(unidades);
    }

    public int contar() { return productos.size(); }

    /** Orden natural (Comparable): por código, usando Arrays.sort sobre un arreglo. */
    public Producto[] ordenadoPorCodigo() {
        Producto[] a = productos.toArray(new Producto[0]);
        Arrays.sort(a);
        return a;
    }

    /** Orden por cantidad ascendente con un Comparator expresado como lambda. */
    public Producto[] ordenadoPorCantidad() {
        Producto[] a = productos.toArray(new Producto[0]);
        Arrays.sort(a, (x, y) -> Integer.compare(x.getCantidad(), y.getCantidad()));
        return a;
    }

    public List<Producto> lista() { return List.copyOf(productos); }
}
