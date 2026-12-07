package s16;

import java.time.LocalDate;

/** Medicamento: no se despacha si caducó; exige registrar si requiere receta. */
public class Medicamento extends Producto {
    private final LocalDate caducidad;
    private final boolean requiereReceta;

    public Medicamento(String codigo, String nombre, int cantidad, LocalDate caducidad, boolean requiereReceta) {
        super(codigo, nombre, cantidad);
        if (caducidad == null) {
            throw new IllegalArgumentException("El medicamento necesita fecha de caducidad");
        }
        this.caducidad = caducidad;
        this.requiereReceta = requiereReceta;
    }

    public LocalDate getCaducidad() { return caducidad; }
    public boolean isRequiereReceta() { return requiereReceta; }

    @Override public String categoria() { return "MEDICAMENTO"; }
    @Override public int diasAlerta() { return 60; }
    @Override public boolean puedeDespacharse() { return !caducidad.isBefore(LocalDate.now()); }
}
