package residuos;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una ruta de recogida de residuos urbanos.
 * Composición con Contenedor: una Ruta contiene 0..* Contenedores.
 *
 * @author Equipo GRU
 * @version 1.0
 */
public class Ruta {

    /** Identificador único de la ruta. */
    private String id;

    /** Nombre descriptivo de la ruta. */
    private String nombre;

    /** Fecha programada de ejecución. */
    private String fechaProgramada;

    /**
     * Contenedores que forman la ruta.
     * Composición 1 Ruta -- 0..* Contenedor.
     */
    private List<Contenedor> contenedores;

    /** Vehículo asignado a esta ruta. */
    private Vehiculo vehiculo;

    /**
     * Constructor de Ruta.
     *
     * @param id identificador único
     * @param nombre nombre descriptivo
     * @param fechaProgramada fecha de ejecución
     */
    public Ruta(String id, String nombre, String fechaProgramada) {
        this.id = id;
        this.nombre = nombre;
        this.fechaProgramada = fechaProgramada;
        this.contenedores = new ArrayList<>();
        this.vehiculo = null;
    }

    /**
     * Agrega un contenedor a la ruta.
     *
     * @param contenedor contenedor a agregar
     */
    public void agregarContenedor(Contenedor contenedor) {
        // TODO: implementar lógica de adición
        throw new UnsupportedOperationException("agregarContenedor() no implementado");
    }

    /**
     * Elimina un contenedor de la ruta por su id.
     *
     * @param id identificador del contenedor a eliminar
     * @return true si se eliminó, false si no se encontró
     */
    public boolean eliminarContenedor(String id) {
        // TODO: implementar lógica de eliminación
        throw new UnsupportedOperationException("eliminarContenedor() no implementado");
    }

    /**
     * Asigna un vehículo a esta ruta.
     *
     * @param vehiculo vehículo a asignar
     */
    public void asignarVehiculo(Vehiculo vehiculo) {
        // TODO: implementar lógica de asignación
        throw new UnsupportedOperationException("asignarVehiculo() no implementado");
    }

    /**
     * Devuelve el identificador de la ruta.
     *
     * @return id
     */
    public String getId() { return id; }

    /**
     * Devuelve el nombre de la ruta.
     *
     * @return nombre
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el nombre de la ruta.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Devuelve la fecha programada de la ruta.
     *
     * @return fechaProgramada
     */
    public String getFechaProgramada() { return fechaProgramada; }

    /**
     * Establece la fecha programada de la ruta.
     *
     * @param fechaProgramada nueva fecha
     */
    public void setFechaProgramada(String fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    /**
     * Devuelve la lista de contenedores de la ruta.
     *
     * @return lista de contenedores
     */
    public List<Contenedor> getContenedores() { return contenedores; }

    /**
     * Devuelve el vehículo asignado a la ruta.
     *
     * @return vehículo asignado, null si no hay ninguno
     */
    public Vehiculo getVehiculo() { return vehiculo; }
}
