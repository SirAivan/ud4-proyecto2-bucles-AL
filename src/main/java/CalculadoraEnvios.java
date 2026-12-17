/**
 * Cálculos de precio y plazo de entrega de un envío.
 * Ningún método escribe en pantalla.
 *
 * Los días de la semana se representan con números: 1 lunes, 2 martes,
 * 3 miércoles, 4 jueves, 5 viernes, 6 sábado y 7 domingo.
 *
 * @author
 */
public class CalculadoraEnvios {

    public static final double PRECIO_BASE = 2.50;
    /** precio de cada kilo del 1 al 5 */
    public static final double PRECIO_KILO_TRAMO1 = 1.20;
    /** precio de cada kilo del 6 al 10 */
    public static final double PRECIO_KILO_TRAMO2 = 0.90;
    /** precio de cada kilo a partir del 11 */
    public static final double PRECIO_KILO_TRAMO3 = 0.60;

    public static final int SABADO = 6;
    public static final int DOMINGO = 7;

    /**
     * El precio es PRECIO_BASE más el precio de cada kilo. Los kilos se
     * cuentan redondeando el peso hacia arriba (2,3 kg son 3 kilos) y cada
     * kilo cuesta según su posición: los cinco primeros, PRECIO_KILO_TRAMO1;
     * del sexto al décimo, PRECIO_KILO_TRAMO2; y el resto, PRECIO_KILO_TRAMO3.
     * Ejemplo: 7 kg -> 2.50 + 5 * 1.20 + 2 * 0.90 = 10.30
     * El precio se devuelve redondeado a céntimos (dos decimales).
     *
     * @param peso peso en kg, mayor que 0
     * @return el precio en euros
     */
    public double calcularPrecio(double peso) {
        // TODO
        return 0;
    }

    /**
     * @param presupuesto dinero disponible en euros
     * @return el máximo número de kilos enteros que se pueden enviar con ese
     * dinero (0 si no llega ni para un kilo)
     */
    public int calcularKilosMaximos(double presupuesto) {
        // TODO
        return 0;
    }

    /**
     * Cuenta los días naturales que pasan desde el registro hasta la entrega.
     * El envío tarda tantos días hábiles (de lunes a viernes) como indica el
     * plazo; el día del registro no cuenta.
     * Ejemplo: registrado en viernes (5) con plazo 1 -> se entrega el lunes,
     * 3 días naturales después.
     *
     * @param diaRegistro día de la semana del registro (1 a 7)
     * @param plazoHabiles días hábiles de plazo (1 o más)
     * @return los días naturales hasta la entrega
     */
    public int calcularDiasNaturales(int diaRegistro, int plazoHabiles) {
        // TODO
        return 0;
    }

    /**
     * @return el día de la semana de la entrega (1 a 7)
     */
    public int calcularDiaEntrega(int diaRegistro, int plazoHabiles) {
        // TODO
        return 0;
    }

    // Puedes añadir métodos privados de ayuda
}
