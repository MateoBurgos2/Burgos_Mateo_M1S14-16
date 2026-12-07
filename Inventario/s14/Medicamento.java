package s14;

import java.time.LocalDate;

/** Medicamento: máxima prioridad y almacenamiento controlado. */
public class Medicamento extends Producto {
    private final LocalDate fechaCaducidad;

    public Medicamento(String codigo, String nombre, int cantidad, LocalDate fechaCaducidad) {
        super(codigo, nombre, cantidad);
        if (fechaCaducidad == null) {
            throw new IllegalArgumentException("El medicamento necesita fecha de caducidad");
        }
        this.fechaCaducidad = fechaCaducidad;
    }

    public LocalDate getFechaCaducidad() { return fechaCaducidad; }

    @Override
    public int diasAlerta() { return 60; }

    @Override
    public int prioridad() { return 5; }

    @Override
    public String almacenamiento() { return "Lugar controlado, lejos del calor"; }
}
