package controlador;

import java.util.List;
import modelo.Reserva;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @author Grupo
 */
public class ReservaControllerTest {
    private ReservaController controller;
    public ReservaControllerTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        controller = ReservaController.getInstancia();
        controller.limpiarReservas();
    }
    
    @After
    public void tearDown() {
    // Limpiar después de cada test
        controller.limpiarReservas();
    }

    /**
     * Test of crearReserva method, of class ReservaController.
     */
    @Test
    //Caso valido
    public void testCrearReserva() {
        System.out.println("crearReserva - Caso válido");
        String cliente = "Bryan D";
        int habitacion = 10;
        int noches = 3;
        double precio = 20.0;
        String expResult = "Reserva creada exitosamente. ID: ";
        String result = controller.crearReserva(cliente, habitacion, noches, precio);
        assertTrue("Resultado: " + result, result.startsWith(expResult));
        assertEquals("Debe tener 1 reserva", 1, controller.contarReservas());
    }
    
    //Evaluar en caso de error
    @Test
    public void testCrearReservaErronea() {
        System.out.println("crearReserva - Caso no valido");
        String cliente = "20194";
        int habitacion = 10;
        int noches = 3;
        double precio = 20.0;
        // Se espera que salga error
        String expResult = "Error: El nombre del cliente no puede contener solo números";
        String result = controller.crearReserva(cliente, habitacion, noches, precio);
        assertEquals(expResult, result);
        assertEquals("No debe crear reserva", 0, controller.contarReservas());
    }
    
     @Test
     public void testCrearReservaErrorHabitacion() {
        System.out.println("crearReserva - Caso habitación 0");
        String cliente = "Bryan D";
        int habitacion = 0;
        int noches = 3;
        double precio = 20.0;
        
        String expResult = "Error: El número de habitación debe ser mayor a 0";
        String result = controller.crearReserva(cliente, habitacion, noches, precio);
        assertEquals(expResult, result);
    }
     
    /**
     * Test of buscarReservaPorId method, of class ReservaController.
     */
    @Test
    public void testBuscarReservaPorId() {
       System.out.println("buscarReservaPorId- Caso valido");
        
        controller.crearReserva("Luis Martin", 102, 2, 200.0);
        Reserva result = controller.buscarReservaPorId(1);
        
        // Se espera que no sea null
        assertNotNull("No debería ser null", result);
        assertEquals("Cliente esperado", "Luis Martin", result.getCliente());
        assertEquals("Habitación esperada", 102, result.getHabitacion());
    }

    /**
     * Test of confirmarReserva method, of class ReservaController.
     */
    @Test
    public void testConfirmarReserva() {
        System.out.println("confirmarReserva");
        
        String expResult = "Reserva ID: 99 no encontrada";
        String result = controller.confirmarReserva(99);
        assertEquals(expResult, result);
    }

    /**
     * Test of cancelarReserva method, of class ReservaController.
     */
    @Test
    public void testCancelarReserva() {
       System.out.println("cancelarReserva");
       // Primero crear una reserva
       controller.crearReserva("Ana García", 104, 5, 180.0);
       controller.confirmarReserva(1);
       //Cancelar reserva
       String expResult = "Reserva ID: 1 cancelada";
       String result = controller.cancelarReserva(1); 
       assertEquals(expResult, result);
    }
    /**
     * Test of calcularIngresosTotales method, of class ReservaController.
     */
    @Test
    public void testCalcularIngresosTotales() {
        // Sin reservas
        assertEquals(0.0, controller.calcularIngresosTotales(), 0.01);
        // Crear reservas
        controller.crearReserva("Cliente1", 101, 2, 100.0);  
        controller.crearReserva("Cliente2", 102, 3, 150.0); 
        
        // Sin confirmar - ingresos deben ser 0
        assertEquals(0.0, controller.calcularIngresosTotales(), 0.01);
        //confirmar primera reserva
        controller.confirmarReserva(1);
        assertEquals(200.0, controller.calcularIngresosTotales(), 0.01);
        // Confirmar segunda reserva
        controller.confirmarReserva(2);
        assertEquals(650.0, controller.calcularIngresosTotales(), 0.01);
    }
}
