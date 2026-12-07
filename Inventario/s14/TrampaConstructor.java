package s14;

/** Reproducción de la «trampa del constructor»: llamar a un método sobrescribible dentro del constructor. */
public final class TrampaConstructor {
    private TrampaConstructor() { }

    /** Superclase con el error: su constructor invoca a un método que las subclases sobrescriben. */
    static class ProductoTrampa {
        private final String resumen;

        ProductoTrampa(String codigo) {
            // ERROR DE DISEÑO: se llama a un método sobrescribible antes de que la subclase se inicialice.
            this.resumen = "Producto " + codigo + " -> " + almacenamiento();
        }

        String almacenamiento() { return "Estante general"; }

        String getResumen() { return resumen; }
    }

    /** Subclase: su campo lugar todavía es null cuando el constructor de la superclase lo usa. */
    static class AlimentoTrampa extends ProductoTrampa {
        private final String lugar;

        AlimentoTrampa(String codigo, String lugar) {
            super(codigo);
            this.lugar = lugar;
        }

        @Override
        String almacenamiento() { return lugar; }
    }

    /** Versión corregida: el resumen se calcula al pedirlo, cuando el objeto ya está completo. */
    static class ProductoCorrecto {
        private final String codigo;

        ProductoCorrecto(String codigo) { this.codigo = codigo; }

        String almacenamiento() { return "Estante general"; }

        String getResumen() { return "Producto " + codigo + " -> " + almacenamiento(); }
    }

    static class AlimentoCorrecto extends ProductoCorrecto {
        private final String lugar;

        AlimentoCorrecto(String codigo, String lugar) {
            super(codigo);
            this.lugar = lugar;
        }

        @Override
        String almacenamiento() { return lugar; }
    }

    static String conTrampa() { return new AlimentoTrampa("A01", "Lugar fresco y seco").getResumen(); }

    static String corregido() { return new AlimentoCorrecto("A01", "Lugar fresco y seco").getResumen(); }
}
