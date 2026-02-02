package vista;

/**
 * Clase principal de entrada al sistema de gestión de reservas.
 * Punto de inicio de la aplicación que delega en la clase principal de la vista.
 * Esta clase implementa el patrón Facade para simplificar el arranque de la aplicación.
 * 
 * @version 1.0
 * @author Equipo de Desarrollo
 */
public class Main {
    
    /**
     * Constructor por defecto.
     * No se requiere inicialización especial para esta clase.
     */
    public Main() {
        // Constructor vacío - no requiere inicialización
    }
    
    /**
     * Método principal (entry point) de la aplicación Java.
     * Este método es el primer punto de ejecución cuando se inicia la aplicación.
     * Sigue el principio de delegación para mantener la arquitectura modular.
     * 
     * @param args Argumentos de línea de comandos pasados al programa.
     *             Pueden incluir configuraciones como:
     *             - Modo de depuración
     *             - Configuraciones de base de datos
     *             - Opciones de logging
     *             
     * @see VistaPrincipal#main(String[]) Para detalles sobre el procesamiento de argumentos.
     */
    public static void main(String[] args) {
        /**
         * Delegación del punto de inicio a la clase VistaPrincipal.
         * Esta arquitectura permite:
         * 1. Separación clara entre el lanzador y la lógica principal
         * 2. Flexibilidad para cambiar la implementación de inicio
         * 3. Mejor organización del código mediante responsabilidades únicas
         * 
         * El método main de VistaPrincipal se encargará de:
         * - Inicializar el controlador de reservas (patrón Singleton)
         * - Crear y mostrar la interfaz gráfica principal
         * - Configurar manejadores de eventos
         * - Establecer el look and feel de la aplicación
         */
        VistaPrincipal.main(args);
    }
}