package s14;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Versión SIN polimorfismo (después de agregar ProductoInfantil): hubo que tocar los tres métodos. */
public final class CalculosInstanceofV2 {
    private CalculosInstanceofV2() { }

    public static int prioridad(Producto p) {
        if (p instanceof Medicamento) {
            return 5;
        } else if (p instanceof Alimento) {
            long dias = ChronoUnit.DAYS.between(LocalDate.now(), ((Alimento) p).getFechaCaducidad());
            return dias <= 7 ? 4 : 3;
        } else if (p instanceof ProductoInfantil) {
            return 4;
        }
        return 1;
    }

    public static int diasAlerta(Producto p) {
        if (p instanceof Medicamento) {
            return 60;
        } else if (p instanceof Alimento) {
            return 7;
        } else if (p instanceof ProductoInfantil) {
            return 15;
        }
        return 30;
    }

    public static String almacenamiento(Producto p) {
        if (p instanceof Medicamento) {
            return "Lugar controlado, lejos del calor";
        } else if (p instanceof Alimento) {
            return "Lugar fresco y seco";
        } else if (p instanceof ProductoInfantil) {
            return "Zona limpia y seca para artículos de niños";
        }
        return "Estante general";
    }
}
