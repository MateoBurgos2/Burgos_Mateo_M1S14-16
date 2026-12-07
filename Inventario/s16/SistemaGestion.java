package s16;

/** Punto de entrada del sistema con menú de consola. */
public class SistemaGestion {
    public static void main(String[] args) {
        new Menu(System.in, System.out).iniciar();
    }
}
