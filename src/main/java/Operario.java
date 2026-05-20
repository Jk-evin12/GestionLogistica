package residuos;

import java.util.ArrayList;
import java.util.List;

/**
 * Operario encargado de ejecutar las rutas de recogida de residuos.
 *
 * @author Equipo GRU
 * @version 1.0
 */
public class Operario {

    /** Identificador único del operario. */
    private String id;

    /** Nombre completo del operario. */
    private String nombre;

    /** Número de empleado. */
    private String numeroEmpleado;

    /** Rutas asignadas al operario. Relación 1 Operario -- 0..* Ruta. */
    private List<Ruta> rutasAsignadas;

    /**
     * Constructor de Operario.
     *
     * @param id identificador único
     * @param nombre nombre completo
     * @param numeroEmpleado número de empleado
     */
    public Operario(String id, String nombre, String numeroEmpleado) {
        this.id = id;
        this.nombre = nombre;
        this.numeroEmpleado = numeroEmpleado;
        this.rutasAsignadas = new ArrayList<>();
    }

    /**
     * Consulta las rutas asignadas al operario.
     *
     * @return lista de rutas asignadas
     */
    public List<Ruta> consultarRutas() {
        // TODO: implementar consulta de rutas
        throw new UnsupportedOperationException("consultarRutas() no implementado");
    }

    /**
     * Registra el vaciado de un contenedor durante la ruta en curso.
     *
     * @param contenedor contenedor a vaciar
     */
    public void registrarVaciado(Contenedor contenedor) {
        // TODO: implementar registro de vaciado
        throw new UnsupportedOperationException("registrarVaciado() no implementado");
    }

    /**
     * Devuelve el identificador del operario.
     *
     * @return id
     */
    public String getId() { return id; }

    /**
     * Devuelve el nombre del operario.
     *
     * @return nombre
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el nombre del operario.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Devuelve el número de empleado.
     *
     * @return numeroEmpleado
     */
    public String getNumeroEmpleado() { return numeroEmpleado; }

    /**
     * Devuelve las rutas asignadas al operario.
     *
     * @return lista de rutas asignadas
     */
    public List<Ruta> getRutasAsignadas() { return rutasAsignadas; }
}
