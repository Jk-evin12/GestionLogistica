package residuos;

/**
 * Representa un contenedor de residuos ubicado en la vía pública.
 *
 * @author Equipo GRU
 * @version 1.0
 */
public class Contenedor {

    /** Identificador único del contenedor. */
    private String id;

    /** Dirección donde está ubicado el contenedor. */
    private String direccion;

    /** Capacidad máxima del contenedor en kilogramos. */
    private double capacidadMaximaKg;

    /** Nivel de llenado actual en porcentaje (0-100). */
    private double nivelLlenadoPorcentaje;

    /**
     * Constructor de Contenedor.
     *
     * @param id identificador único
     * @param direccion dirección de ubicación
     * @param capacidadMaximaKg capacidad máxima en kilogramos
     */
    public Contenedor(String id, String direccion, double capacidadMaximaKg) {
        this.id = id;
        this.direccion = direccion;
        this.capacidadMaximaKg = capacidadMaximaKg;
        this.nivelLlenadoPorcentaje = 0.0;
    }

    /**
     * Registra el vaciado del contenedor y reinicia su nivel de llenado.
     */
    public void registrarVaciado() {
        // TODO: implementar lógica de vaciado y registro
        throw new UnsupportedOperationException("registrarVaciado() no implementado");
    }

    /**
     * Indica si el contenedor necesita vaciado urgente.
     *
     * @return true si el nivel supera el umbral de urgencia
     */
    public boolean necesitaVaciadoUrgente() {
        // TODO: implementar comprobación de umbral
        throw new UnsupportedOperationException("necesitaVaciadoUrgente() no implementado");
    }

    /**
     * Devuelve el identificador del contenedor.
     *
     * @return id
     */
    public String getId() { return id; }

    /**
     * Devuelve la dirección del contenedor.
     *
     * @return dirección
     */
    public String getDireccion() { return direccion; }

    /**
     * Establece la dirección del contenedor.
     *
     * @param direccion nueva dirección
     */
    public void setDireccion(String direccion) { this.direccion = direccion; }

    /**
     * Devuelve la capacidad máxima en kilogramos.
     *
     * @return capacidad máxima
     */
    public double getCapacidadMaximaKg() { return capacidadMaximaKg; }

    /**
     * Devuelve el nivel de llenado actual en porcentaje.
     *
     * @return nivel de llenado (0-100)
     */
    public double getNivelLlenadoPorcentaje() { return nivelLlenadoPorcentaje; }

    /**
     * Establece el nivel de llenado del contenedor.
     *
     * @param nivelLlenadoPorcentaje nuevo nivel (0-100)
     */
    public void setNivelLlenadoPorcentaje(double nivelLlenadoPorcentaje) {
        this.nivelLlenadoPorcentaje = nivelLlenadoPorcentaje;
    }
}
