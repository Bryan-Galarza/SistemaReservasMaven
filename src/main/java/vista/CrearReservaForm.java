package vista;

/**
 * Formulario gráfico para la creación de nuevas reservas.
 * Implementa una interfaz de usuario con validaciones en tiempo real.
 * @version 1.0
 */
import controlador.ReservaController;
import org.apache.log4j.Logger;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase que representa la ventana de creación de reservas.
 * Extiende JFrame para crear una ventana independiente.
 */
public class CrearReservaForm extends JFrame {
    /**
     * Logger para registrar eventos específicos de esta ventana.
     */
    private static final Logger logger = Logger.getLogger(CrearReservaForm.class);
    
    /**
     * Controlador que maneja la lógica de negocio de reservas.
     */
    private ReservaController controlador;
    
    /**
     * Referencia a la ventana principal para navegación entre ventanas.
     */
    private VistaPrincipal vistaPrincipal;
    
    // ============= COMPONENTES DE LA INTERFAZ =============
    
    /**
     * Campo de texto para ingresar el nombre del cliente.
     */
    private JTextField txtCliente;
    
    /**
     * Campo de texto para ingresar el número de habitación.
     */
    private JTextField txtHabitacion;
    
    /**
     * Campo de texto para ingresar el número de noches.
     */
    private JTextField txtNoches;
    
    /**
     * Campo de texto para ingresar el precio por noche.
     */
    private JTextField txtPrecio;
    
    /**
     * Etiqueta que muestra el total calculado dinámicamente.
     */
    private JLabel lblTotal;
    
    /**
     * Constructor principal que inicializa el formulario.
     * 
     * @param principal Referencia a la ventana principal
     * @param controlador Instancia del controlador para operaciones de negocio
     */
    public CrearReservaForm(VistaPrincipal principal, ReservaController controlador) {
        this.vistaPrincipal = principal;
        this.controlador = controlador;
        initComponents();
    }
    
    /**
     * Inicializa y configura todos los componentes gráficos de la ventana.
     * Organiza la interfaz en paneles con BorderLayout y GridBagLayout.
     */
    private void initComponents() {
        // Configuración básica de la ventana
        setTitle("Crear Nueva Reserva");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);  // Cierra solo esta ventana
        setSize(500, 450);
        setLocationRelativeTo(null);  // Centra la ventana en la pantalla
        setLayout(new BorderLayout(10, 10));  // Layout principal con espacios
        
        // Panel principal con márgenes internos
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // ============= TÍTULO DE LA VENTANA =============
        JLabel titulo = new JLabel("NUEVA RESERVA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(41, 128, 185));  // Azul corporativo
        mainPanel.add(titulo, BorderLayout.NORTH);
        
        // ============= PANEL DEL FORMULARIO =============
        JPanel formPanel = new JPanel(new GridBagLayout());  // Layout flexible
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            "Datos de la Reserva"  // Título del panel
        ));
        
        // Configuración del GridBagLayout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);  // Márgenes entre componentes
        gbc.fill = GridBagConstraints.HORIZONTAL;  // Expansión horizontal
        gbc.anchor = GridBagConstraints.WEST;  // Alineación a la izquierda
        
        // Configuración de fuentes para consistencia visual
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);
        
        // ============= CAMPO: NOMBRE DEL CLIENTE =============
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 0;  // Ancho fijo para etiquetas
        JLabel lblCliente = new JLabel("Nombre del Cliente:");
        lblCliente.setFont(labelFont);
        formPanel.add(lblCliente, gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.weightx = 1.0;  // Expansión para campo de texto
        txtCliente = new JTextField(20);
        txtCliente.setFont(fieldFont);
        formPanel.add(txtCliente, gbc);
        
        // ============= CAMPO: NÚMERO DE HABITACIÓN =============
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0;
        JLabel lblHabitacion = new JLabel("Número de Habitación:");
        lblHabitacion.setFont(labelFont);
        formPanel.add(lblHabitacion, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.weightx = 1.0;
        txtHabitacion = new JTextField(10);
        txtHabitacion.setFont(fieldFont);
        formPanel.add(txtHabitacion, gbc);
        
        // ============= CAMPO: NÚMERO DE NOCHES =============
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.weightx = 0;
        JLabel lblNoches = new JLabel("Número de Noches:");
        lblNoches.setFont(labelFont);
        formPanel.add(lblNoches, gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.weightx = 1.0;
        txtNoches = new JTextField(10);
        txtNoches.setFont(fieldFont);
        formPanel.add(txtNoches, gbc);
        
        // ============= CAMPO: PRECIO POR NOCHE =============
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.weightx = 0;
        JLabel lblPrecio = new JLabel("Precio por Noche ($):");
        lblPrecio.setFont(labelFont);
        formPanel.add(lblPrecio, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.weightx = 1.0;
        txtPrecio = new JTextField(10);
        txtPrecio.setFont(fieldFont);
        
        // Listener para cálculo automático del total
        txtPrecio.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { calcularTotal(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { calcularTotal(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { calcularTotal(); }
        });
        formPanel.add(txtPrecio, gbc);
        
        // ============= TOTAL CALCULADO =============
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.weightx = 0;
        JLabel lblTotalTexto = new JLabel("Total a Pagar:");
        lblTotalTexto.setFont(new Font("Arial", Font.BOLD, 16));
        formPanel.add(lblTotalTexto, gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.weightx = 1.0;
        lblTotal = new JLabel("$0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(new Color(46, 204, 113));  // Verde para destacar
        formPanel.add(lblTotal, gbc);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // ============= PANEL DE BOTONES =============
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        // Botón Guardar
        JButton btnGuardar = new JButton("Guardar Reserva");
        btnGuardar.setBackground(new Color(76, 175, 80));  // Verde
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
        btnGuardar.setPreferredSize(new Dimension(150, 40));
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarReserva();  // Acción al hacer clic
            }
        });
        
        // Botón Cancelar
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(244, 67, 54));  // Rojo
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancelar.setPreferredSize(new Dimension(150, 40));
        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverMenuPrincipal();  // Acción al hacer clic
            }
        });
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Calcula el total a pagar en tiempo real basado en noches y precio.
     * Se ejecuta automáticamente cuando cambian los campos de noches o precio.
     */
    private void calcularTotal() {
        try {
            // Obtener y convertir valores numéricos
            int noches = Integer.parseInt(txtNoches.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            
            // Calcular total
            double total = noches * precio;
            
            // Formatear y mostrar resultado
            lblTotal.setText(String.format("$%.2f", total));
        } catch (NumberFormatException e) {
            // Si hay error en la conversión, mostrar cero
            lblTotal.setText("$0.00");
        }
    }
    
    /**
     * Procesa la creación de una nueva reserva.
     * Valida los datos ingresados y llama al controlador.
     * Muestra mensajes de éxito o error apropiados.
     */
    private void guardarReserva() {
        // Validación del campo cliente (requerido)
        if (txtCliente.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Debe ingresar el nombre del cliente", 
                "Error", 
                JOptionPane.ERROR_MESSAGE
            );
            txtCliente.requestFocus();  // Enfocar el campo con error
            return;
        }
        
        try {
            // Obtener y convertir datos del formulario
            String cliente = txtCliente.getText().trim();
            int habitacion = Integer.parseInt(txtHabitacion.getText().trim());
            int noches = Integer.parseInt(txtNoches.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            
            // Validaciones de negocio
            if (habitacion <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "El número de habitación debe ser mayor a 0", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            
            if (noches <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "El número de noches debe ser mayor a 0", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            
            if (precio <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "El precio debe ser mayor a 0", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            
            // Llamar al controlador para crear la reserva
            String resultado = controlador.crearReserva(cliente, habitacion, noches, precio);
            
            // Mostrar resultado al usuario
            JOptionPane.showMessageDialog(this, 
                resultado, 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE
            );
            
            // Limpiar formulario para nueva entrada
            limpiarCampos();
            
        } catch (NumberFormatException e) {
            // Manejo de errores de formato numérico
            JOptionPane.showMessageDialog(this, 
                "Error en los datos ingresados:\n" +
                "- Habitación debe ser un número entero\n" +
                "- Noches debe ser un número entero\n" +
                "- Precio debe ser un número decimal", 
                "Error de Formato", 
                JOptionPane.ERROR_MESSAGE
            );
            logger.error("Error de formato: " + e.getMessage());
        }
    }
    
    /**
     * Limpia todos los campos del formulario.
     * Restablece el formulario para una nueva entrada.
     */
    private void limpiarCampos() {
        txtCliente.setText("");
        txtHabitacion.setText("");
        txtNoches.setText("");
        txtPrecio.setText("");
        lblTotal.setText("$0.00");
        txtCliente.requestFocus();  // Enfocar primer campo
    }
    
    /**
     * Cierra esta ventana y vuelve al menú principal.
     * Libera recursos y muestra la ventana principal.
     */
    private void volverMenuPrincipal() {
        this.dispose();  // Cerrar esta ventana
        vistaPrincipal.setVisible(true);  // Mostrar ventana principal
    }
}