package s16;

import java.util.ArrayList;
import java.util.List;

/**
 * Persona beneficiaria. Valida la cédula (módulo 10) y la exporta enmascarada
 * para no difundir datos personales completos.
 */
public class Beneficiario implements Validable, Exportable {
    private final String cedula;
    private final String nombre;
    private final int integrantes;

    public Beneficiario(String cedula, String nombre, int integrantes) {
        this.cedula = cedula == null ? "" : cedula.trim();
        this.nombre = nombre == null ? "" : nombre.trim();
        this.integrantes = integrantes;
    }

    /** Algoritmo de módulo 10 de la cédula ecuatoriana. */
    static boolean cedulaCorrecta(String c) {
        if (c.length() != 10 || !c.chars().allMatch(Character::isDigit)) {
            return false;
        }
        int provincia = Integer.parseInt(c.substring(0, 2));
        if ((provincia < 1 || provincia > 24) && provincia != 30) {
            return false;
        }
        if (c.charAt(2) - '0' > 5) {
            return false;
        }
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int d = (c.charAt(i) - '0') * (i % 2 == 0 ? 2 : 1);
            suma += d > 9 ? d - 9 : d;
        }
        int verificador = (10 - suma % 10) % 10;
        return verificador == c.charAt(9) - '0';
    }

    @Override
    public List<String> validar() {
        List<String> problemas = new ArrayList<>();
        if (!cedulaCorrecta(cedula)) {
            problemas.add("Cédula inválida");
        }
        if (nombre.isBlank()) {
            problemas.add("Nombre vacío");
        }
        if (integrantes < 1 || integrantes > 20) {
            problemas.add("Integrantes fuera de 1 a 20");
        }
        return problemas;
    }

    public String cedulaEnmascarada() {
        return cedula.length() < 4 ? "****" : "******" + cedula.substring(cedula.length() - 4);
    }

    @Override public String encabezadoCsv() { return "cedula,nombre,integrantes"; }

    @Override
    public String aCsv() {
        return cedulaEnmascarada() + "," + nombre.replace(",", " ") + "," + integrantes;
    }

    public String getNombre() { return nombre; }
    public int getIntegrantes() { return integrantes; }

    @Override
    public String toString() { return "Beneficiario " + cedulaEnmascarada() + " " + nombre + " (" + integrantes + ")"; }
}
