package s14;

/** Producto infantil (se agrega en el paso 6: no se modificó ninguna clase anterior). */
public class ProductoInfantil extends Producto {
    public ProductoInfantil(String codigo, String nombre, int cantidad) {
        super(codigo, nombre, cantidad);
    }

    @Override
    public int diasAlerta() { return 15; }

    @Override
    public int prioridad() { return 4; }

    @Override
    public String almacenamiento() { return "Zona limpia y seca para artículos de niños"; }
}
