package s14;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Versión SIN polimorfismo (antes de agregar ProductoInfantil): cadenas de instanceof. */
public final class CalculosInstanceofV1 {
    private CalculosInstanceofV1() { }

    public static int prioridad(Producto p) {
        if (p instanceof Medicamento) {
            return 5;
        } else if (p instanceof Alimento) {
            long dias = ChronoUnit.DAYS.between(LocalDate.now(), ((Alimento) p).getFechaCaducidad());
            return dias <= 7 ? 4 : 3;
        }
        return 1;
    }

    public static int diasAlerta(Producto p) {
        if (p instanceof Medicamento) {
            return 60;
        } else if (p instanceof Alimento) {
            return 7;
        }
        return 30;
    }

    public static String almacenamiento(Producto p) {
        if (p instanceof Medicamento) {
            return "Lugar controlado, lejos del calor";
        } else if (p instanceof Alimento) {
            return "Lugar fresco y seco";
        }
        return "Estante general";
    }
}
