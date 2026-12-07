package s14;

import java.time.LocalDate;

/** Donación con tres constructores sobrecargados que delegan en el más completo. */
public class Donacion {
    private final String donante;
    private final LocalDate fecha;
    private final double valorEstimado;

    /** Constructor 1: solo donante (fecha de hoy, valor 0). */
    public Donacion(String donante) {
        this(donante, LocalDate.now());
    }

    /** Constructor 2: donante y fecha (valor 0). */
    public Donacion(String donante, LocalDate fecha) {
        this(donante, fecha, 0.0);
    }

    /** Constructor 3, el más completo: aquí están todas las validaciones. */
    public Donacion(String donante, LocalDate fecha, double valorEstimado) {
        if (donante == null || donante.isBlank()) {
            throw new IllegalArgumentException("El donante es obligatorio");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        if (valorEstimado < 0) {
            throw new IllegalArgumentException("El valor estimado no puede ser negativo");
        }
        this.donante = donante.trim();
        this.fecha = fecha;
        this.valorEstimado = valorEstimado;
    }

    public String getDonante() { return donante; }
    public LocalDate getFecha() { return fecha; }
    public double getValorEstimado() { return valorEstimado; }
}
