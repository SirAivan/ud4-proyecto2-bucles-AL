import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase CalculadoraEnvios.
 */
public class CalculadoraEnviosTest {

    private static final double DELTA = 0.001;
    private final CalculadoraEnvios calculadora = new CalculadoraEnvios();

    @Test
    public void precioPorTramos() {
        assertEquals(3.70, calculadora.calcularPrecio(0.5), DELTA);
        assertEquals(6.10, calculadora.calcularPrecio(3), DELTA);
        assertEquals(8.50, calculadora.calcularPrecio(5), DELTA);
        assertEquals(10.30, calculadora.calcularPrecio(6.2), DELTA);   // 7 kilos
        assertEquals(13.00, calculadora.calcularPrecio(10), DELTA);
        assertEquals(14.20, calculadora.calcularPrecio(12), DELTA);
    }

    @Test
    public void precioRedondeadoACentimos() {
        // Sin margen: sumar doubles puede dar 14.200000000000001 si no se redondea
        assertEquals(14.20, calculadora.calcularPrecio(12), 0);
        assertEquals(10.30, calculadora.calcularPrecio(6.2), 0);
        assertEquals(8.50, calculadora.calcularPrecio(5), 0);
    }

    @Test
    public void kilosMaximos() {
        assertEquals(0, calculadora.calcularKilosMaximos(3));
        assertEquals(1, calculadora.calcularKilosMaximos(3.70));
        assertEquals(5, calculadora.calcularKilosMaximos(9));
        assertEquals(12, calculadora.calcularKilosMaximos(14.20));
    }

    @Test
    public void diasNaturalesHastaLaEntrega() {
        assertEquals(1, calculadora.calcularDiasNaturales(1, 1));   // lunes -> martes
        assertEquals(3, calculadora.calcularDiasNaturales(5, 1));   // viernes -> lunes
        assertEquals(2, calculadora.calcularDiasNaturales(6, 1));   // sábado -> lunes
        assertEquals(1, calculadora.calcularDiasNaturales(7, 1));   // domingo -> lunes
        assertEquals(5, calculadora.calcularDiasNaturales(4, 3));   // jueves -> martes
        assertEquals(14, calculadora.calcularDiasNaturales(1, 10));
    }

    @Test
    public void diaDeEntrega() {
        assertEquals(1, calculadora.calcularDiaEntrega(5, 1));
        assertEquals(2, calculadora.calcularDiaEntrega(4, 3));
        assertEquals(5, calculadora.calcularDiaEntrega(3, 2));
    }
}
