package s16;

/** Producto infantil: no caduca, pero se registra la edad mínima recomendada en meses. */
public class ProductoInfantil extends Producto {
    private final int edadMinimaMeses;

    public ProductoInfantil(String codigo, String nombre, int cantidad, int edadMinimaMeses) {
        super(codigo, nombre, cantidad);
        if (edadMinimaMeses < 0) {
            throw new IllegalArgumentException("La edad mínima no puede ser negativa");
        }
        this.edadMinimaMeses = edadMinimaMeses;
    }

    public int getEdadMinimaMeses() { return edadMinimaMeses; }

    @Override public String categoria() { return "INFANTIL"; }
    @Override public int diasAlerta() { return 15; }
    @Override public boolean puedeDespacharse() { return true; }
}
