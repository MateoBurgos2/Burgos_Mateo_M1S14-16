package s16;

import java.io.InputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Sistema de gestión básico con menú de consola. Recibe la entrada y la salida para poder probarlo. */
public class Menu {
    private final Scanner in;
    private final PrintStream out;
    private final boolean eco;
    private final Inventario inventario = new Inventario();
    private final List<Beneficiario> beneficiarios = new ArrayList<>();

    public Menu(InputStream entrada, PrintStream salida) {
        this(entrada, salida, false);
    }

    /** Con eco = true repite en pantalla lo leído (útil cuando la entrada viene de un guion y no del teclado). */
    public Menu(InputStream entrada, PrintStream salida, boolean eco) {
        this.in = new Scanner(entrada, "UTF-8");
        this.out = salida;
        this.eco = eco;
    }

    public Inventario getInventario() { return inventario; }

    private String leer(String pregunta) {
        out.print(pregunta + ": ");
        String valor = in.nextLine().trim();
        if (eco) {
            out.println(valor);
        }
        return valor;
    }

    private int leerEntero(String pregunta) {
        String t = leer(pregunta);
        try {
            return Integer.parseInt(t);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + t + "' no es un número entero");
        }
    }

    private LocalDate leerFecha(String pregunta) {
        String t = leer(pregunta + " (AAAA-MM-DD)");
        try {
            return LocalDate.parse(t);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Fecha inválida: " + t);
        }
    }

    private void mostrarMenu() {
        out.println("\n===== SISTEMA DE GESTIÓN - Familia de Familias =====");
        out.println("1. Registrar alimento      5. Despachar producto");
        out.println("2. Registrar medicamento   6. Listar ordenado");
        out.println("3. Registrar infantil      7. Exportar CSV");
        out.println("4. Registrar material      8. Validar beneficiario");
        out.println("0. Salir");
    }

    private void ejecutar(String op) {
        switch (op) {
            case "1" -> inventario.agregar(new Alimento(leer("Código"), leer("Nombre"), leerEntero("Cantidad"), leerFecha("Caducidad")));
            case "2" -> inventario.agregar(new Medicamento(leer("Código"), leer("Nombre"), leerEntero("Cantidad"), leerFecha("Caducidad"),
                leer("¿Requiere receta? (s/n)").equalsIgnoreCase("s")));
            case "3" -> inventario.agregar(new ProductoInfantil(leer("Código"), leer("Nombre"), leerEntero("Cantidad"), leerEntero("Edad mínima (meses)")));
            case "4" -> inventario.agregar(new MaterialCarpinteria(leer("Código"), leer("Nombre"), leerEntero("Cantidad"), leer("Unidad")));
            case "5" -> {
                String codigo = leer("Código a despachar");
                int restante = inventario.despachar(codigo, leerEntero("Unidades"));
                out.println("Despacho realizado. Stock restante: " + restante);
            }
            case "6" -> listar();
            case "7" -> exportar();
            case "8" -> validarBeneficiario();
            default -> out.println("Opción no válida: '" + op + "'");
        }
        if (op.matches("[1-4]")) {
            out.println("Producto registrado.");
        }
    }

    private void listar() {
        String criterio = leer("Orden: 1) por código (Comparable)  2) por cantidad (Comparator lambda)");
        Producto[] a = criterio.equals("2") ? inventario.ordenadoPorCantidad() : inventario.ordenadoPorCodigo();
        if (a.length == 0) {
            out.println("(inventario vacío)");
        }
        for (Producto p : a) {
            out.println("  " + p + (p.puedeDespacharse() ? "" : "  [NO DESPACHABLE]"));
        }
    }

    private void exportar() {
        out.println(ExportadorCsv.exportar(inventario.lista()));
    }

    private void validarBeneficiario() {
        Beneficiario b = new Beneficiario(leer("Cédula"), leer("Nombre"), leerEntero("Integrantes"));
        List<String> problemas = b.validar();
        if (problemas.isEmpty()) {
            beneficiarios.add(b);
            out.println("Beneficiario válido y registrado: " + b);
        } else {
            out.println("Beneficiario NO válido: " + problemas);
        }
    }

    /** Ciclo principal: los errores del usuario se informan sin cerrar el programa. */
    public void iniciar() {
        String op = "";
        while (!op.equals("0")) {
            mostrarMenu();
            try {
                op = leer("Opción");
                ejecutar(op);
            } catch (IllegalArgumentException | IllegalStateException e) {
                out.println("AVISO: " + e.getMessage());
            } catch (NoSuchElementException e) {
                out.println("Fin de la entrada.");
                return;
            }
        }
        out.println("Hasta pronto.");
    }
}
