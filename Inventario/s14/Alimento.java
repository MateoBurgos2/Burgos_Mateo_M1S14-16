package s14;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Alimento perecible: prioridad alta cuando la caducidad está dentro del margen de alerta. */
public class Alimento extends Producto {
    private final LocalDate fechaCaducidad;

    public Alimento(String codigo, String nombre, int cantidad, LocalDate fechaCaducidad) {
        super(codigo, nombre, cantidad);
        if (fechaCaducidad == null) {
            throw new IllegalArgumentException("El alimento necesita fecha de caducidad");
        }
        this.fechaCaducidad = fechaCaducidad;
    }

    public LocalDate getFechaCaducidad() { return fechaCaducidad; }

    @Override
    public int diasAlerta() { return 7; }

    @Override
    public int prioridad() {
        long dias = ChronoUnit.DAYS.between(LocalDate.now(), fechaCaducidad);
        return dias <= diasAlerta() ? 4 : 3;
    }

    @Override
    public String almacenamiento() { return "Lugar fresco y seco"; }
}
