package s14;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Demostración y pruebas de la Sesión 14: sobrecarga, sobrescritura y enlace dinámico.
 * Autor: Mateo Burgos | Fecha: 2026-12-06
 */
public class AppS14 {
    private static final LocalDate HOY = LocalDate.now();

    /** Ordenamiento burbuja por prioridad descendente (estable: solo intercambia si es estrictamente menor). */
    static void ordenarBurbuja(Producto[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j].prioridad() < a[j + 1].prioridad()) {
                    Producto t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                }
            }
        }
    }

    static Producto[] inventario() {
        return new Producto[] {
            new Producto("H01", "Cobija", 10),
            new Alimento("A01", "Arroz 1 kg", 40, HOY.plusDays(90)),
            new Medicamento("M01", "Paracetamol 500 mg", 25, HOY.plusDays(200)),
            new Alimento("A02", "Leche en polvo", 12, HOY.plusDays(3)),
            new ProductoInfantil("I01", "Pañales talla M", 30),
            new Medicamento("M02", "Suero oral", 15, HOY.plusDays(20)),
            new Alimento("A03", "Atún en lata", 60, HOY.plusDays(7)),
            new Producto("H02", "Kit de aseo", 18),
            new ProductoInfantil("I02", "Leche infantil", 8)
        };
    }

    static boolean noCreciente(Producto[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i].prioridad() < a[i + 1].prioridad()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Autor: Mateo Burgos | Fecha del sistema: " + HOY);

        System.out.println("\n=== 1. SOBRECARGA: ServicioDespacho ===");
        ServicioDespacho sv = new ServicioDespacho();
        Producto p1 = new Producto("H01", "Cobija", 10);
        Producto p2 = new Producto("H02", "Kit de aseo", 10);
        Alimento al = new Alimento("A01", "Arroz 1 kg", 40, HOY.plusDays(90));
        Verificador.caso("S01", "despachar(p)", "despachar(Producto)", () -> { sv.despachar(p1); return sv.getUltimaFirma(); });
        Verificador.caso("S02", "despachar(p, 2)", "despachar(Producto, int)", () -> { sv.despachar(p1, 2); return sv.getUltimaFirma(); });
        Verificador.caso("S03", "despachar(p, 2, \"Familia Pérez\")", "despachar(Producto, int, String)", () -> { sv.despachar(p1, 2, "Familia Pérez"); return sv.getUltimaFirma(); });
        Verificador.caso("S04", "despachar(p1, p2) (dos productos)", "despachar(Producto...)", () -> { sv.despachar(p1, p2); return sv.getUltimaFirma(); });
        Verificador.caso("S05", "despachar() sin argumentos (límite)", "despachar(Producto...)", () -> { sv.despachar(); return sv.getUltimaFirma(); });
        Verificador.caso("S06", "despachar(alimento): subclase elige la de Producto", "despachar(Producto)", () -> { sv.despachar(al); return sv.getUltimaFirma(); });
        Verificador.caso("S07", "despachar(p, (short) 1): short se ensancha a int", "despachar(Producto, int)", () -> { sv.despachar(p1, (short) 1); return sv.getUltimaFirma(); });
        Verificador.caso("S08", "despachar(new Producto[]{p1, p2}): arreglo", "despachar(Producto...)", () -> { sv.despachar(new Producto[] {p1, p2}); return sv.getUltimaFirma(); });
        Verificador.caso("S09", "stock de p1 tras retirar 1+2+2+1+1+1 (10-8)", "2", () -> p1.getCantidad());
        Verificador.rechazo("S10", "despachar((Producto) null): elige la fija, no varargs", IllegalArgumentException.class, () -> sv.despachar((Producto) null));
        Verificador.rechazo("S11", "despachar(p, 0) (límite)", IllegalArgumentException.class, () -> sv.despachar(p1, 0));
        Verificador.rechazo("S12", "despachar(p, 999) más que el stock", IllegalStateException.class, () -> sv.despachar(p1, 999));
        Verificador.rechazo("S13", "despachar(p, 1, \"  \") destinatario vacío", IllegalArgumentException.class, () -> sv.despachar(p1, 1, "  "));

        System.out.println("\n=== 2. DONACION: tres constructores que delegan ===");
        Verificador.caso("D01", "new Donacion(\"Mario\") usa la fecha de hoy", HOY.toString(), () -> new Donacion("Mario").getFecha());
        Verificador.caso("D02", "new Donacion(\"Mario\", fecha) valor 0.0", "0.0", () -> new Donacion("Mario", HOY.minusDays(2)).getValorEstimado());
        Verificador.caso("D03", "new Donacion(\"Mario\", fecha, 150.5)", "150.5", () -> new Donacion("Mario", HOY, 150.5).getValorEstimado());
        Verificador.rechazo("D04", "new Donacion(\"  \") (se rechaza en el más completo)", IllegalArgumentException.class, () -> new Donacion("  "));
        Verificador.rechazo("D05", "new Donacion(\"Mario\", HOY, -1) valor negativo", IllegalArgumentException.class, () -> new Donacion("Mario", HOY, -1));

        System.out.println("\n=== 3. SOBRESCRITURA Y ENLACE DINÁMICO ===");
        Producto base = new Producto("H01", "Cobija", 1);
        Producto m = new Medicamento("M01", "Paracetamol", 1, HOY.plusDays(100));
        Verificador.caso("P01", "Producto base: diasAlerta/prioridad/almacenamiento", "30/1/Estante general", () -> base.diasAlerta() + "/" + base.prioridad() + "/" + base.almacenamiento());
        Verificador.caso("P02", "Producto p = new Medicamento(..): se ejecuta la versión real", "60/5/Lugar controlado, lejos del calor", () -> m.diasAlerta() + "/" + m.prioridad() + "/" + m.almacenamiento());
        Verificador.caso("P03", "Alimento a 8 días (fuera de alerta)", "3", () -> new Alimento("A", "x", 1, HOY.plusDays(8)).prioridad());
        Verificador.caso("P04", "Alimento a 7 días (límite de alerta)", "4", () -> new Alimento("A", "x", 1, HOY.plusDays(7)).prioridad());
        Verificador.caso("P05", "Alimento ya caducado (ayer)", "4", () -> new Alimento("A", "x", 1, HOY.minusDays(1)).prioridad());
        Verificador.rechazo("P06", "Alimento sin fecha de caducidad", IllegalArgumentException.class, () -> new Alimento("A", "x", 1, null));

        System.out.println("\n=== 4. ARREGLO Producto[] Y REPORTE POLIMÓRFICO ===");
        Producto[] inv = inventario();
        System.out.printf("%-4s %-20s %-17s %4s %5s  %s%n", "COD", "NOMBRE", "TIPO", "PRIO", "ALERT", "ALMACENAMIENTO");
        for (Producto p : inv) {
            System.out.printf("%-4s %-20s %-17s %4d %5d  %s%n", p.getCodigo(), p.getNombre(),
                p.getClass().getSimpleName(), p.prioridad(), p.diasAlerta(), p.almacenamiento());
        }
        Verificador.caso("R01", "el arreglo tiene al menos 8 objetos de 3 tipos", "true", () -> inv.length >= 8);

        System.out.println("\n=== 5. ORDEN POR PRIORIDAD DESCENDENTE ===");
        Producto[] burbuja = inventario();
        ordenarBurbuja(burbuja);
        Producto[] sorted = inventario();
        Arrays.sort(sorted, Comparator.comparingInt(Producto::prioridad).reversed());
        for (Producto p : burbuja) {
            System.out.println("  prio " + p.prioridad() + "  " + p.getCodigo() + " " + p.getNombre() + " (" + p.getClass().getSimpleName() + ")");
        }
        Verificador.caso("O01", "burbuja deja el arreglo no creciente", "true", () -> noCreciente(burbuja));
        Verificador.caso("O02", "Arrays.sort con comparador da el mismo orden que burbuja", "true", () -> {
            for (int i = 0; i < burbuja.length; i++) {
                if (burbuja[i].getCodigo().equals(sorted[i].getCodigo()) == false) {
                    return false;
                }
            }
            return true;
        });
        Verificador.caso("O03", "arreglo vacío se ordena sin error (límite)", "true", () -> { Producto[] v = new Producto[0]; ordenarBurbuja(v); return true; });

        System.out.println("\n=== 6. instanceof FRENTE A POLIMORFISMO (ProductoInfantil) ===");
        Producto bebe = new ProductoInfantil("I01", "Pañales", 30);
        Verificador.caso("I01", "V1 (instanceof, antes de agregar la clase) con ProductoInfantil", "1", () -> CalculosInstanceofV1.prioridad(bebe));
        Verificador.caso("I02", "V2 (instanceof, después de editar los 3 métodos)", "4", () -> CalculosInstanceofV2.prioridad(bebe));
        Verificador.caso("I03", "polimórfica: bebe.prioridad() sin editar nada", "4", bebe::prioridad);
        Verificador.caso("I04", "V1 almacenamiento de ProductoInfantil (error silencioso)", "Estante general", () -> CalculosInstanceofV1.almacenamiento(bebe));

        System.out.println("\n=== 7. TRAMPA DEL CONSTRUCTOR ===");
        Verificador.caso("T01", "constructor de la superclase llama a un método sobrescrito", "Producto A01 -> null", TrampaConstructor::conTrampa);
        Verificador.caso("T02", "versión corregida (el resumen se calcula después)", "Producto A01 -> Lugar fresco y seco", TrampaConstructor::corregido);
        Verificador.resumen();
    }
}
