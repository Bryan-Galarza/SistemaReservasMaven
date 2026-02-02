package controlador;

/**
 * Controlador principal para la gestión de reservas de hotel.
 * Implementa el patrón Singleton para garantizar una única instancia.
 * @author DELL
 * @version 1.0
 */
import modelo.Reserva;
import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;

/**
 * Clase controladora que maneja todas las operaciones relacionadas con reservas.
 * Proporciona métodos CRUD, validaciones y gestión del estado de reservas.
 */
public class ReservaController {
    /**
     * Logger estático para registrar eventos y errores de la aplicación.
     * Utiliza Log4J para el manejo de logs.
     */
    private static final Logger logger = Logger.getLogger(ReservaController.class);
    
    /**
     * Lista que almacena todas las reservas del sistema en memoria.
     */
    private List<Reserva> reservas;
    
    /**
     * Instancia única del controlador (patrón Singleton).
     * Es estática para garantizar una sola instancia en toda la aplicación.
     */
    private static ReservaController instancia;
    
    /**
     * Constructor privado para implementar el patrón Singleton.
     * Inicializa la lista de reservas y registra el evento en el log.
     * Solo se puede invocar desde dentro de la clase.
     */
    private ReservaController() {
        reservas = new ArrayList<>();
        logger.info("Controlador inicializado");
    }
    
    /**
     * Obtiene la instancia única del controlador (Singleton).
     * Si no existe, crea una nueva instancia (lazy initialization).
     * 
     * @return La instancia única de ReservaController
     */
    public static ReservaController getInstancia() {
        if (instancia == null) {
            instancia = new ReservaController();
        }
        return instancia;
    }
    
    // Métodos CRUD
    
    /**
     * Crea una nueva reserva con los parámetros proporcionados.
     * Realiza validaciones antes de crear la reserva.
     * 
     * @param cliente Nombre del cliente (no puede ser vacío o solo números)
     * @param habitacion Número de habitación (debe ser mayor a 0)
     * @param noches Número de noches de estadía (debe ser mayor a 0)
     * @param precio Precio por noche (debe ser mayor a 0)
     * @return Mensaje de éxito con ID de reserva o mensaje de error
     */
    public String crearReserva(String cliente, int habitacion, int noches, double precio) {
        try {
            // Validar los campos de entrada
            validarCampos(cliente, habitacion, noches, precio);
            
            // Crear el objeto Reserva con los parámetros validados
            Reserva reserva = new Reserva(cliente, habitacion, noches, precio);
            
            // Agregar la reserva a la lista de reservas
            reservas.add(reserva);
            
            // Registrar el evento en el log
            logger.info("Reserva creada ID: " + reserva.getId() + " - Cliente: " + cliente);
            
            // Retornar mensaje de éxito con el ID generado
            return "Reserva creada exitosamente. ID: " + reserva.getId();
        } catch (IllegalArgumentException e) {
            // Registrar el error en el log
            logger.error("Error creando reserva: " + e.getMessage());
            
            // Retornar mensaje de error al usuario
            return "Error: " + e.getMessage();
        }
    }
    
    /**
     * Valida todos los campos requeridos para crear una reserva.
     * Lanza excepción si algún campo no cumple con las validaciones.
     * 
     * @param cliente Nombre del cliente a validar
     * @param habitacion Número de habitación a validar
     * @param noches Número de noches a validar
     * @param precio Precio por noche a validar
     * @throws IllegalArgumentException Si algún campo no pasa la validación
     */
    public void validarCampos(String cliente, int habitacion, int noches, double precio){
        // Validación del nombre del cliente
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío");
        }
        
        // Validar que el cliente no sea solo números (expresión regular)
        if (cliente.matches("\\d+")) {
            throw new IllegalArgumentException("El nombre del cliente no puede contener solo números");
        }
        
        // Validar número de habitación
        if (habitacion <= 0) {
            throw new IllegalArgumentException("El número de habitación debe ser mayor a 0");
        }
        
        // Validar número de noches
        if (noches <= 0) {
            throw new IllegalArgumentException("El número de noches debe ser mayor a 0");
        }
        
        // Validar precio por noche
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser mayor a 0");
        }
    }
    
    /**
     * Busca una reserva por su ID único.
     * 
     * @param id Identificador único de la reserva a buscar
     * @return Objeto Reserva si se encuentra, null si no existe o ID es inválido
     */
    public Reserva buscarReservaPorId(int id) {
        // Validar que el ID sea positivo
        if (id <= 0) {
            return null;
        }
        
        // Búsqueda lineal en la lista de reservas
        for (Reserva r : reservas) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }
    
    /**
     * Confirma una reserva existente cambiando su estado.
     * 
     * @param id Identificador de la reserva a confirmar
     * @return Mensaje indicando el resultado de la operación
     */
    public String confirmarReserva(int id) {
        // Buscar la reserva por ID
        Reserva reserva = buscarReservaPorId(id);
        
        if (reserva != null) {
            // Verificar que la reserva no esté ya confirmada
            if (reserva.isConfirmada()) {
                return "La reserva ID: " + id + " ya está confirmada";
            }
            
            // Cambiar el estado de la reserva a confirmada
            reserva.confirmar();
            
            // Registrar el evento en el log
            logger.info("Reserva confirmada ID: " + id + " - Cliente: " + reserva.getCliente());
            
            return "Reserva ID: " + id + " confirmada";
        }
        
        // Reserva no encontrada
        return "Reserva ID: " + id + " no encontrada";
    }
    
    /**
     * Cancela una reserva existente.
     * 
     * @param id Identificador de la reserva a cancelar
     * @return Mensaje indicando el resultado de la operación
     */
    public String cancelarReserva(int id) {
        // Buscar la reserva por ID
        Reserva reserva = buscarReservaPorId(id);
        
        if (reserva != null) {
            // Cambiar el estado de la reserva a cancelada
            reserva.cancelar();
            
            // Registrar el evento como advertencia (nivel WARN)
            logger.warn("Reserva cancelada ID: " + id + " - Cliente: " + reserva.getCliente());
            
            return "Reserva ID: " + id + " cancelada";
        }
        
        // Reserva no encontrada
        return "Reserva ID: " + id + " no encontrada";
    }
    
    /**
     * Obtiene una lista con todas las reservas del sistema.
     * Retorna una copia de la lista para evitar modificaciones externas.
     * 
     * @return Nueva lista con todas las reservas
     */
    public List<Reserva> listarReservas() {
        return new ArrayList<>(reservas);
    }
    
    /**
     * Cuenta el número total de reservas en el sistema.
     * 
     * @return Cantidad total de reservas almacenadas
     */
    public int contarReservas() {
        return reservas.size();
    }
    
    /**
     * Calcula los ingresos totales de todas las reservas confirmadas.
     * 
     * @return Suma total de los costos de todas las reservas confirmadas
     */
    public double calcularIngresosTotales() {
        double total = 0;
        
        // Iterar sobre todas las reservas
        for (Reserva r : reservas) {
            // Solo sumar las reservas confirmadas
            if (r.isConfirmada()) {
                total += r.calcularTotal();
            }
        }
        
        return total;
    }
    
    /**
     * Elimina todas las reservas del sistema.
     * Útil para pruebas o reinicio del sistema.
     */
    public void limpiarReservas() {
        // Vaciar la lista de reservas
        reservas.clear();
        
        // Registrar el evento en el log
        logger.info("Todas las reservas han sido eliminadas");
    }
}