import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase Codigos. Cada método comprueba un método de Codigos,
 * en el mismo orden en que aparecen en la clase.
 */
public class CodigosTest {

    @Test
    public void contarCifras() {
        assertEquals(1, Codigos.contarCifras(0));
        assertEquals(1, Codigos.contarCifras(7));
        assertEquals(2, Codigos.contarCifras(10));
        assertEquals(5, Codigos.contarCifras(98765));
    }

    @Test
    public void sumarCifras() {
        assertEquals(0, Codigos.sumarCifras(0));
        assertEquals(10, Codigos.sumarCifras(1234));
        assertEquals(35, Codigos.sumarCifras(98765));
    }

    @Test
    public void raizDigital() {
        assertEquals(0, Codigos.calcularRaizDigital(0));
        assertEquals(7, Codigos.calcularRaizDigital(7));
        assertEquals(8, Codigos.calcularRaizDigital(98765));
        assertEquals(1, Codigos.calcularRaizDigital(1234));
        assertEquals(9, Codigos.calcularRaizDigital(999999));
    }

    @Test
    public void digitoDeControl() {
        assertEquals(8, Codigos.calcularDigitoControl(1234));
        assertEquals(7, Codigos.calcularDigitoControl(1));
        assertEquals(0, Codigos.calcularDigitoControl(0));
        assertEquals(0, Codigos.calcularDigitoControl(55));   // 5*3 + 5*1 = 20
    }

    @Test
    public void generarCodigo() {
        assertEquals(12348, Codigos.generarCodigo(1234));
        assertEquals(17, Codigos.generarCodigo(1));
    }

    @Test
    public void validarCodigo() {
        assertTrue(Codigos.esCodigoValido(12348));
        assertTrue(Codigos.esCodigoValido(17));
        assertTrue(Codigos.esCodigoValido(550));
        assertFalse(Codigos.esCodigoValido(12347));
        assertFalse(Codigos.esCodigoValido(7));
        assertFalse(Codigos.esCodigoValido(0));
    }
}
