package s16;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

/**
 * Pruebas de la Sesión 16 y recorrido del menú con una entrada guionizada.
 * Autor: Mateo Burgos | Fecha: 2026-12-06
 */
public class AppS16 {
    private static final LocalDate HOY = LocalDate.now();

    static String menu(String guion) {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(bos, true, StandardCharsets.UTF_8);
        new Menu(new ByteArrayInputStream(guion.getBytes(StandardCharsets.UTF_8)), ps, true).iniciar();
        return bos.toString(StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        System.out.println("Autor: Mateo Burgos | Fecha del sistema: " + HOY);

        System.out.println("\n=== 1. CLASE ABSTRACTA Y MÉTODO PLANTILLA ===");
        Alimento ar = new Alimento("a01", "Arroz 1 kg", 10, HOY.plusDays(30));
        Alimento vencido = new Alimento("A02", "Leche", 5, HOY.minusDays(1));
        Alimento hoy = new Alimento("A03", "Pan", 5, HOY);
        MaterialCarpinteria tablero = new MaterialCarpinteria("T01", "Tablero MDF", 20, "unidad");
        Verificador.caso("A01", "despachar(4) de 10 (normal)", "6", () -> ar.despachar(4));
        Verificador.caso("A02", "código se guarda en mayúsculas ('a01')", "A01", ar::getCodigo);
        Verificador.rechazo("A03", "despachar(7) con 6 en stock", IllegalStateException.class, () -> ar.despachar(7));
        Verificador.rechazo("A04", "despachar(0) (límite)", IllegalArgumentException.class, () -> ar.despachar(0));
        Verificador.rechazo("A05", "alimento caducado ayer no se despacha", IllegalStateException.class, () -> vencido.despachar(1));
        Verificador.caso("A06", "alimento que caduca hoy sí se despacha (límite)", "4", () -> hoy.despachar(1));
        Verificador.caso("A07", "material de carpintería: puedeDespacharse()", "true", tablero::puedeDespacharse);
        Verificador.caso("A08", "enlace dinámico: categorías de una lista Producto", "[ALIMENTO, MATERIAL, INFANTIL, MEDICAMENTO]", () -> List.of(ar, tablero,
            new ProductoInfantil("I01", "Pañales", 3, 6), new Medicamento("M01", "Suero", 4, HOY.plusDays(90), false)).stream().map(Producto::categoria).toList());

        System.out.println("\n=== 2. INTERFACES Exportable Y Validable ===");
        Beneficiario ok = new Beneficiario("1700000001", "Ana Prueba", 4);
        Verificador.caso("B01", "cédula válida 1700000001", "true", ok::esValido);
        Verificador.caso("B02", "cédula con dígito verificador incorrecto 1700000002", "[Cédula inválida]", () -> new Beneficiario("1700000002", "Ana Prueba", 4).validar());
        Verificador.caso("B03", "cédula con letras y 0 integrantes", "[Cédula inválida, Integrantes fuera de 1 a 20]", () -> new Beneficiario("17A0000001", "Ana Prueba", 0).validar());
        Verificador.caso("B04", "CSV del beneficiario enmascara la cédula", "******0001,Ana Prueba,4", ok::aCsv);
        Verificador.caso("B05", "CSV del producto", "A01,Arroz 1 kg,ALIMENTO,6", ar::aCsv);
        Verificador.caso("B06", "producto sin stock no es válido (default esValido)", "false", () -> new MaterialCarpinteria("T9", "Clavos", 0, "caja").esValido());
        Verificador.rechazo("B07", "exportar una lista vacía", IllegalArgumentException.class, () -> ExportadorCsv.exportar(List.of()));

        System.out.println("\n=== 3. Comparable, Arrays.sort Y Comparator LAMBDA ===");
        Inventario inv = new Inventario();
        inv.agregar(new MaterialCarpinteria("T01", "Tablero MDF", 20, "unidad"));
        inv.agregar(new Alimento("A01", "Arroz 1 kg", 6, HOY.plusDays(30)));
        inv.agregar(new ProductoInfantil("I01", "Pañales", 3, 6));
        inv.agregar(new Medicamento("M01", "Suero", 12, HOY.plusDays(90), false));
        Verificador.caso("C01", "orden natural (Comparable) por código", "[A01, I01, M01, T01]", () -> java.util.Arrays.stream(inv.ordenadoPorCodigo()).map(Producto::getCodigo).toList());
        Verificador.caso("C02", "orden por cantidad con lambda", "[I01, A01, M01, T01]", () -> java.util.Arrays.stream(inv.ordenadoPorCantidad()).map(Producto::getCodigo).toList());
        Verificador.rechazo("C03", "agregar código repetido", IllegalArgumentException.class, () -> inv.agregar(new ProductoInfantil("i01", "Otro", 1, 0)));
        Verificador.rechazo("C04", "despachar un código inexistente", IllegalArgumentException.class, () -> inv.despachar("Z99", 1));
        Verificador.caso("C05", "inventario vacío se ordena sin error (límite)", "0", () -> new Inventario().ordenadoPorCodigo().length);

        System.out.println("\n=== 4. SISTEMA DE GESTIÓN: MENÚ DE CONSOLA (entrada guionizada) ===");
        String fecha = HOY.plusDays(40).toString();
        String guion = String.join("\n",
            "1", "a10", "Arroz 1 kg", "40", fecha,
            "2", "m10", "Paracetamol", "25", fecha, "n",
            "3", "i10", "Pañales talla M", "30", "6",
            "4", "t10", "Tablero MDF", "15", "unidad",
            "5", "A10", "5",
            "5", "A10", "500",
            "1", "a11", "Leche", "abc",
            "6", "2",
            "7",
            "8", "1700000001", "Ana Prueba", "4",
            "8", "1700000002", "Ana Prueba", "4",
            "9",
            "0");
        String salida = menu(guion);
        System.out.print(salida);
        Verificador.caso("M01", "el menú registra los 4 tipos de producto", "4", () -> salida.split("Producto registrado\\.", -1).length - 1);
        Verificador.caso("M02", "despacho normal informa el stock restante (40-5)", "true", () -> salida.contains("Stock restante: 35"));
        Verificador.caso("M03", "despacho de más unidades no cierra el programa", "true", () -> salida.contains("AVISO: Stock insuficiente: hay 35 y se piden 500"));
        Verificador.caso("M04", "cantidad no numérica se informa", "true", () -> salida.contains("AVISO: 'abc' no es un número entero"));
        Verificador.caso("M05", "CSV en pantalla con encabezado", "true", () -> salida.contains("codigo,nombre,categoria,cantidad\nA10,Arroz 1 kg,ALIMENTO,35"));
        Verificador.caso("M06", "beneficiario válido registrado y enmascarado", "true", () -> salida.contains("Beneficiario válido y registrado: Beneficiario ******0001"));
        Verificador.caso("M07", "beneficiario con cédula incorrecta rechazado", "true", () -> salida.contains("Beneficiario NO válido: [Cédula inválida]"));
        Verificador.caso("M08", "opción inexistente '9' se informa", "true", () -> salida.contains("Opción no válida: '9'"));
        Verificador.caso("M09", "el programa termina con la opción 0", "true", () -> salida.trim().endsWith("Hasta pronto."));
        Verificador.resumen();
    }
}
