package s16;

import java.time.LocalDate;

/** Alimento perecible: no se despacha si ya caducó. */
public class Alimento extends Producto {
    private final LocalDate caducidad;

    public Alimento(String codigo, String nombre, int cantidad, LocalDate caducidad) {
        super(codigo, nombre, cantidad);
        if (caducidad == null) {
            throw new IllegalArgumentException("El alimento necesita fecha de caducidad");
        }
        this.caducidad = caducidad;
    }

    public LocalDate getCaducidad() { return caducidad; }

    @Override public String categoria() { return "ALIMENTO"; }
    @Override public int diasAlerta() { return 7; }
    @Override public boolean puedeDespacharse() { return !caducidad.isBefore(LocalDate.now()); }
}
