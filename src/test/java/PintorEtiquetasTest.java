import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase PintorEtiquetas.
 */
public class PintorEtiquetasTest {

    private final CalculadoraEnvios calculadora = new CalculadoraEnvios();
    private final PintorEtiquetas pintor = new PintorEtiquetas();

    @Test
    public void caja() {
        assertEquals("+----+\n|    |\n|    |\n+----+\n", pintor.dibujarCaja(4, 2));
        assertEquals("++\n++\n", pintor.dibujarCaja(0, 0));
    }

    @Test
    public void pila() {
        assertEquals("    [#]\n  [#][#]\n[#][#][#]\n", pintor.dibujarPila(3));
        assertEquals("[#]\n", pintor.dibujarPila(1));
    }

    @Test
    public void codigoDeBarras() {
        String aviso = "Entre cifras hay un espacio, pero no al final de la línea. "
                + "Cada línea, también la última, termina en \\n";
        assertEquals("|| | |||\n|| | |||\n102\n", pintor.dibujarCodigoBarras(102, 2), aviso);
        assertEquals("|\n0\n", pintor.dibujarCodigoBarras(0, 1), aviso);
    }

    @Test
    public void tablaDePrecios() {
        // String.format usa el formato decimal del sistema: se normaliza la coma
        String tabla = pintor.dibujarTablaPrecios(calculadora, 3).replace(',', '.');
        assertEquals("Kilos |    Precio\n"
                + "------+----------\n"
                + "    1 |    3.70 €\n"
                + "    2 |    4.90 €\n"
                + "    3 |    6.10 €\n", tabla);
        assertEquals("Kilos |    Precio\n------+----------\n",
                pintor.dibujarTablaPrecios(calculadora, 0));
    }
}
