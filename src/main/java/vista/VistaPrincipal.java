package vista;

/**
 * Ventana principal del sistema de gestión de reservas de hotel.
 * Implementa la interfaz gráfica principal con menú de navegación.
 * @author DELL
 * @version 1.0
 */
import controlador.ReservaController;
import modelo.Reserva;
import org.apache.log4j.Logger;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Clase principal de la interfaz gráfica que extiende JFrame.
 * Sirve como punto de entrada visual de la aplicación.
 */
public class VistaPrincipal extends JFrame {
    /**
     * Logger para registrar eventos de la vista principal.
     */
    private static final Logger logger = Logger.getLogger(VistaPrincipal.class);
    
    /**
     * Controlador para operaciones de negocio de reservas.
     */
    private ReservaController controlador;
    
    /**
     * Constructor principal que inicializa la vista.
     * Obtiene la instancia Singleton del controlador y configura la interfaz.
     */
    public VistaPrincipal() {
        // Obtener instancia única del controlador
        controlador = ReservaController.getInstancia();
        logger.info("Vista principal inicializada");
        initComponents();
    }
    
    /**
     * Inicializa y configura todos los componentes gráficos de la ventana principal.
     * Establece el layout, título, tamaño y elementos visuales.
     */
    private void initComponents() {
        // Configuración básica de la ventana
        setTitle("SISTEMA DE RESERVAS DE HOTEL");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Termina aplicación al cerrar
        setSize(600, 400);
        setLocationRelativeTo(null);  // Centra la ventana en la pantalla
        
        // ============= PANEL PRINCIPAL =============
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // ============= TÍTULO PRINCIPAL =============
        JLabel titulo = new JLabel("SISTEMA DE RESERVAS DE HOTEL", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 102, 204));  // Azul corporativo
        mainPanel.add(titulo, BorderLayout.NORTH);
        
        // ============= PANEL DE BOTONES =============
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 15, 15));  // 2 filas, 3 columnas
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Crear array de botones con sus propiedades
        JButton[] botones = {
            crearBoton("Crear Reserva", new Color(33, 150, 243), "➕"),
            crearBoton("Listar Reservas", new Color(33, 150, 243), "📋"),
            crearBoton("Confirmar Reserva", new Color(33, 150, 243), "✓"),
            crearBoton("Cancelar Reserva", new Color(33, 150, 243), "✗"),
            crearBoton("Ver Estadísticas", new Color(133, 150, 243), "📊"),
            crearBoton("Salir", new Color(96, 125, 139), "🚪")
        };
        
        // Añadir botones al panel
        for (JButton boton : botones) {
            buttonPanel.add(boton);
        }
        
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // ============= PIE DE PÁGINA =============
        JLabel footer = new JLabel("© 2026 Sistema de Reservas Hotel", SwingConstants.CENTER);
        footer.setFont(new Font("Arial", Font.ITALIC, 12));
        footer.setForeground(Color.GRAY);
        mainPanel.add(footer, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Crea y configura un botón con icono, texto y estilo específico.
     * 
     * @param texto Texto descriptivo del botón
     * @param color Color de fondo del botón
     * @param icono Emoji o símbolo representativo
     * @return JButton configurado con acción asociada
     */
    private JButton crearBoton(String texto, Color color, String icono) {
        // Crear botón con texto e icono formateados en HTML
        JButton boton = new JButton("<html><center>" + icono + "<br>" + texto + "</center></html>");
        
        // Configuración de apariencia
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setFocusPainted(false);  // Elimina el borde de foco
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 2),  // Borde externo más oscuro
            BorderFactory.createEmptyBorder(15, 10, 15, 10)    // Márgenes internos
        ));
        
        // Asignar acciones según el texto del botón
        switch (texto) {
            case "Crear Reserva":
                boton.addActionListener(e -> {
                    // Abrir formulario de creación y ocultar ventana principal
                    new CrearReservaForm(this, controlador).setVisible(true);
                    this.setVisible(false);
                });
                break;
                
            case "Listar Reservas":
                boton.addActionListener(e -> listarReservas());
                break;
                
            case "Confirmar Reserva":
                boton.addActionListener(e -> confirmarReserva());
                break;
                
            case "Cancelar Reserva":
                boton.addActionListener(e -> cancelarReserva());
                break;
                
            case "Ver Estadísticas":
                boton.addActionListener(e -> mostrarEstadisticas());
                break;
                
            case "Salir":
                boton.addActionListener(e -> {
                    JOptionPane.showMessageDialog(this, "¡Hasta luego!");
                    logger.info("=== APLICACIÓN FINALIZADA ===");
                    System.exit(0);  // Terminar aplicación
                });
                break;
        }
        
        return boton;
    }
    
    /**
     * Muestra todas las reservas en una tabla dentro de un diálogo.
     * Incluye formato especial para mejor visualización.
     */
    private void listarReservas() {
        // Obtener lista de reservas del controlador
        List<Reserva> reservas = controlador.listarReservas();
        
        // Verificar si hay reservas
        if (reservas.isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "No hay reservas registradas", 
                "Lista de Reservas", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // ============= CREAR MODELO DE TABLA =============
        String[] columnas = {"ID", "Cliente", "Habitación", "Noches", "Total", "Estado"};
        Object[][] datos = new Object[reservas.size()][6];
        
        // Llenar datos de la tabla
        for (int i = 0; i < reservas.size(); i++) {
            Reserva r = reservas.get(i);
            datos[i][0] = r.getId();
            datos[i][1] = r.getCliente();
            datos[i][2] = r.getHabitacion();
            datos[i][3] = r.getNoches();
            datos[i][4] = String.format("$%.2f", r.calcularTotal());  // Formato moneda
            datos[i][5] = r.isConfirmada() ? "Confirmada" : "Pendiente";
        }
        
        // ============= CONFIGURAR TABLA =============
        JTable tabla = new JTable(datos, columnas);
        tabla.setRowHeight(25);  // Altura de filas
        tabla.setFont(new Font("Arial", Font.PLAIN, 12));
        
        // Hacer tabla no editable (solo lectura)
        tabla.setDefaultEditor(Object.class, null);
        
        // Centrar contenido de todas las celdas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // ============= PANEL CON SCROLL =============
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setPreferredSize(new Dimension(500, 250));
        
        // Mostrar diálogo con la tabla
        JOptionPane.showMessageDialog(this, 
            scrollPane, 
            "Lista de Reservas (" + reservas.size() + " registros)", 
            JOptionPane.PLAIN_MESSAGE);
    }
    
    /**
     * Solicita ID de reserva y la confirma mediante el controlador.
     * Maneja errores de entrada inválida.
     */
    private void confirmarReserva() {
        String indexStr = JOptionPane.showInputDialog(this, "ID de reserva a confirmar:");
        try {
            int index = Integer.parseInt(indexStr);
            String resultado = controlador.confirmarReserva(index);
            JOptionPane.showMessageDialog(this, resultado);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }
    
    /**
     * Solicita ID de reserva y la cancela mediante el controlador.
     * Maneja errores de entrada inválida.
     */
    private void cancelarReserva() {
        String indexStr = JOptionPane.showInputDialog(this, "ID de reserva a cancelar:");
        try {
            int index = Integer.parseInt(indexStr);
            String resultado = controlador.cancelarReserva(index);
            JOptionPane.showMessageDialog(this, resultado);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID inválido");
        }
    }
    
    /**
     * Muestra estadísticas del sistema en un diálogo formateado con HTML.
     * Incluye conteo de reservas e ingresos totales.
     */
    private void mostrarEstadisticas() {
        // Crear mensaje HTML con formato visual
        String estadisticas = 
            "<html><body style='width: 300px;'>" +
            "<h2 style='color: #673AB7;'>ESTADÍSTICAS</h2>" +
            "<div style='background-color: #f8f9fa; padding: 15px; border-radius: 5px;'>" +
            "<p><b>Total reservas:</b> " + controlador.contarReservas() + "</p>" +
            "<p><b>Ingresos totales:</b> $" + String.format("%.2f", controlador.calcularIngresosTotales()) + "</p>" +
            "</div></body></html>";
        
        JOptionPane.showMessageDialog(this, 
            estadisticas, 
            "Estadísticas", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Método main que inicia la aplicación gráfica.
     * Usa SwingUtilities.invokeLater para garantizar ejecución segura en EDT.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        logger.info("=== APLICACIÓN INICIADA ===");
        
        // Ejecutar en el Event Dispatch Thread de Swing
        SwingUtilities.invokeLater(() -> {
            VistaPrincipal vista = new VistaPrincipal();
            vista.setVisible(true);
        });
    }
}