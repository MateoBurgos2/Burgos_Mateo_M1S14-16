package s16;

/** Material de la sección de carpintería (tableros, clavos, pegamento). No caduca. */
public class MaterialCarpinteria extends Producto {
    private final String unidad;

    public MaterialCarpinteria(String codigo, String nombre, int cantidad, String unidad) {
        super(codigo, nombre, cantidad);
        if (unidad == null || unidad.isBlank()) {
            throw new IllegalArgumentException("La unidad de medida es obligatoria");
        }
        this.unidad = unidad.trim();
    }

    public String getUnidad() { return unidad; }

    @Override public String categoria() { return "MATERIAL"; }
    @Override public int diasAlerta() { return 0; }
    @Override public boolean puedeDespacharse() { return true; }
}
