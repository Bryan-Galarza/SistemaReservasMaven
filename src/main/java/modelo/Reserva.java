package modelo;

/**
 * Clase que representa una reserva de hotel en el sistema.
 * Contiene la información básica de una reserva y métodos para gestionar su estado.
 * @author Bryan Galarza
 * @version 1.0
 */
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;

/**
 * Modelo de datos que representa una reserva de habitación de hotel.
 * Incluye propiedades para identificar la reserva, cliente, habitación,
 * estadía y estado de confirmación.
 */
public class Reserva {
    /**
     * Logger estático para registrar eventos relacionados con las reservas.
     * Utiliza Log4J para el manejo de logs.
     */
    private static final Logger logger = Logger.getLogger(Reserva.class);
    
    /**
     * Contador estático para generar IDs únicos y autoincrementales.
     * Se incrementa cada vez que se crea una nueva reserva.
     */
    private static int contadorId = 1; 
    
    /**
     * Identificador único de la reserva.
     * Se asigna automáticamente al crear la reserva.
     */
    private int id;
    
    /**
     * Nombre del cliente que realiza la reserva.
     * No puede ser nulo ni vacío.
     */
    private String cliente;
    
    /**
     * Número de habitación reservada.
     * Debe ser un número positivo.
     */
    private int habitacion;
    
    /**
     * Número de noches de estadía.
     * Debe ser un número positivo.
     */
    private int noches;
    
    /**
     * Precio por noche de la habitación.
     * Debe ser un valor positivo.
     */
    private double precioNoche;
    
    /**
     * Estado de confirmación de la reserva.
     * true = reserva confirmada, false = reserva pendiente o cancelada.
     */
    private boolean confirmada;
    
    /**
     * Constructor principal para crear una nueva reserva.
     * Asigna un ID único automáticamente y valida los datos básicos.
     * 
     * @param cliente Nombre del cliente (no puede ser nulo o vacío)
     * @param habitacion Número de habitación a reservar
     * @param noches Número de noches de estadía
     * @param precioNoche Precio por noche de la habitación
     * @throws IllegalArgumentException Si el cliente es nulo o vacío
     */
    public Reserva(String cliente, int habitacion, int noches, double precioNoche) {
        // Validar que el cliente no sea nulo o vacío
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalArgumentException("Cliente es requerido");
        }
        
        // Asignar ID único autoincremental
        this.id = contadorId++;
        
        // Asignar y limpiar el nombre del cliente (eliminar espacios)
        this.cliente = cliente.trim();
        
        // Asignar los demás parámetros
        this.habitacion = habitacion;
        this.noches = noches;
        this.precioNoche = precioNoche;
        
        // Inicializar estado como no confirmado
        this.confirmada = false;
    }
    
    /**
     * Confirma la reserva cambiando su estado a confirmada.
     * Registra el evento en el log de información.
     */
    public void confirmar(){
        this.confirmada = true;
        logger.info ("Reservado para: " + cliente);
    }
    
    /**
     * Cancela la reserva cambiando su estado a no confirmada.
     * Registra el evento en el log de advertencias.
     */
    public void cancelar(){
        this.confirmada = false;
        logger.warn ("Reserva cancelada por: " + cliente);
    }
    
    /**
     * Calcula el costo total de la reserva.
     * Multiplica el número de noches por el precio por noche.
     * Registra el cálculo en el log de depuración.
     * 
     * @return Total calculado de la reserva
     */
    public double calcularTotal (){
        double total = noches * precioNoche;
        logger.debug("Total calculado: $" + total);
        return total;
    }

    /**
     * Genera un resumen formateado de la reserva.
     * Incluye todos los datos relevantes en un formato legible.
     * 
     * @return Cadena de texto con el resumen de la reserva
     */
    public String reservaResumen() {
        return "ID: " + id + " - Cliente: " + cliente + 
               ", Habitación: " + habitacion + 
               ", Noches: " + noches + 
               ", Total: $" + calcularTotal() + 
               ", Estado: " + (confirmada ? "Confirmada" : "Pendiente");
    }
    
    // ============= MÉTODOS GETTER =============
    
    /**
     * Obtiene el nombre del cliente asociado a la reserva.
     * 
     * @return Nombre del cliente
     */
    public String getCliente() {
        return cliente;
    }

    /**
     * Obtiene el número de habitación reservada.
     * 
     * @return Número de habitación
     */
    public int getHabitacion() {
        return habitacion;
    }

    /**
     * Obtiene el número de noches de estadía.
     * 
     * @return Número de noches
     */
    public int getNoches() {
        return noches;
    }

    /**
     * Obtiene el precio por noche de la habitación.
     * 
     * @return Precio por noche
     */
    public double getPrecioNoche() {
        return precioNoche;
    }

    /**
     * Verifica si la reserva está confirmada.
     * 
     * @return true si la reserva está confirmada, false en caso contrario
     */
    public boolean isConfirmada() {
        return confirmada;
    }

    /**
     * Obtiene el identificador único de la reserva.
     * 
     * @return ID de la reserva
     */
    public int getId() {
        return id;
    }
    
    /**
     * Representación en cadena de texto del objeto Reserva.
     * Utiliza el método reservaResumen() para generar la representación.
     * 
     * @return Cadena de texto representando la reserva
     */
    @Override
    public String toString() {
        return reservaResumen();
    }
}