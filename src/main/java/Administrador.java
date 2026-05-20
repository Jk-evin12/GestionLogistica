package residuos;

import java.util.ArrayList;
import java.util.List;

/**
	 * Administrador del sistema de gestión de residuos urbanos.
	 *
	 * @author Equipo GRU
	 * @version 1.0
	 */
	public class Administrador {

	    /** Identificador único del administrador. */
	    private String id;

	    /** Nombre completo del administrador. */
	    private String nombre;

	    /** Rutas gestionadas por el administrador. Relación 1 Administrador -- 0..* Ruta. */
	    private List<Ruta> rutas;

	    /** Vehículos gestionados por el administrador. Relación 1 Administrador -- 0..* Vehiculo. */
	    private List<Vehiculo> vehiculos;

	    /**
	     * Constructor de Administrador.
	     *
	     * @param id identificador único
	     * @param nombre nombre completo
	     */
	    public Administrador(String id, String nombre) {
	        this.id = id;
	        this.nombre = nombre;
	        this.rutas = new ArrayList<>();
	        this.vehiculos = new ArrayList<>();
	    }

	    /**
	     * Planifica una nueva ruta de recogida.
	     *
	     * @param ruta ruta a planificar
	     */
	    public void planificarRuta(Ruta ruta) {
	        // TODO: implementar lógica de planificación
	        throw new UnsupportedOperationException("planificarRuta() no implementado");
	    }

	    /**
	     * Asigna un vehículo a una ruta.
	     *
	     * @param ruta ruta destino
	     * @param vehiculo vehículo a asignar
	     */
	    public void asignarVehiculo(Ruta ruta, Vehiculo vehiculo) {
	        // TODO: implementar lógica de asignación
	        throw new UnsupportedOperationException("asignarVehiculo() no implementado");
	    }

	    /**
	     * Genera un informe del estado del sistema.
	     *
	     * @return informe en formato texto
	     */
	    public String generarInforme() {
	        // TODO: implementar generación de informe
	        throw new UnsupportedOperationException("generarInforme() no implementado");
	    }

	    /**
	     * Devuelve el identificador del administrador.
	     *
	     * @return id
	     */
	    public String getId() { return id; }

	    /**
	     * Devuelve el nombre del administrador.
	     *
	     * @return nombre
	     */
	    public String getNombre() { return nombre; }

	    /**
	     * Establece el nombre del administrador.
	     *
	     * @param nombre nuevo nombre
	     */
	    public void setNombre(String nombre) { this.nombre = nombre; }

	    /**
	     * Devuelve las rutas gestionadas.
	     *
	     * @return lista de rutas
	     */
	    public List<Ruta> getRutas() { return rutas; }

	    /**
	     * Devuelve los vehículos gestionados.
	     *
	     * @return lista de vehículos
	     */
	    public List<Vehiculo> getVehiculos() { return vehiculos; }
	}
