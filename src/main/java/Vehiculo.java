package residuos;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un vehículo de la flota de recogida de residuos urbanos.
 *
 * @author Equipo GRU
 * @version 1.0
 */
public class Vehiculo {

    /** Identificador único del vehículo. */
    private String id;

    /** Matrícula del vehículo. */
    private String matricula;

    /** Capacidad máxima de carga en kilogramos. */
    private double capacidadMaximaKg;

    /** Rutas asignadas a este vehículo. Relación 1 Vehiculo -- 0..* Ruta. */
    private List<Ruta> rutas;

    /**
     * Constructor de Vehiculo.
     *
     * @param id identificador único
     * @param matricula matrícula del vehículo
     * @param capacidadMaximaKg capacidad máxima en kilogramos
     */
    public Vehiculo(String id, String matricula, double capacidadMaximaKg) {
        this.id = id;
        this.matricula = matricula;
        this.capacidadMaximaKg = capacidadMaximaKg;
        this.rutas = new ArrayList<>();
    }

    /**
     * Comprueba si el vehículo puede recoger la cantidad indicada.
     *
     * @param cantidadKg cantidad en kilogramos
     * @return true si puede recoger, false en caso contrario
     */
    public boolean puedeRecoger(double cantidadKg) {
        // TODO: implementar lógica de comprobación de capacidad
        throw new UnsupportedOperationException("puedeRecoger() no implementado");
    }

    /**
     * Vacía el vehículo en el punto de descarga.
     */
    public void vaciar() {
        // TODO: implementar lógica de vaciado
        throw new UnsupportedOperationException("vaciar() no implementado");
    }

    /**
     * Devuelve el identificador del vehículo.
     *
     * @return id
     */
    public String getId() { return id; }

    /**
     * Devuelve la matrícula del vehículo.
     *
     * @return matrícula
     */
    public String getMatricula() { return matricula; }

    /**
     * Establece la matrícula del vehículo.
     *
     * @param matricula nueva matrícula
     */
    public void setMatricula(String matricula) { this.matricula = matricula; }

    /**
     * Devuelve la capacidad máxima en kilogramos.
     *
     * @return capacidad máxima
     */
    public double getCapacidadMaximaKg() { return capacidadMaximaKg; }

    /**
     * Devuelve las rutas asignadas al vehículo.
     *
     * @return lista de rutas
     */
    public List<Ruta> getRutas() { return rutas; }
}
