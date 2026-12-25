/**
 * Cálculos de precio y plazo de entrega de un envío.
 * Ningún método escribe en pantalla.
 *
 * Los días de la semana se representan con números: 1 lunes, 2 martes,
 * 3 miércoles, 4 jueves, 5 viernes, 6 sábado y 7 domingo.
 *
 * @Ivan Alvarez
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
        double precio;
        double pesoRedondeado = Math.ceil(peso);
        double segundoPeso;
        double tercerPeso;

        /*
         * Si el peso no supera los 5kg se calcula con ese mismo peso.
         * Si supera los 6kg se le restan 5 que se guardan en segundoPeso, que representa los 5 primeros kilos
         * que se calculan según su propio precio, luego se restan esos 5 kilos y se calcula con esas dos variables.
         * En cualquier otro caso (que sea mayor que 11), aparece tercerPeso, que representan los 5kg que siguen para
         * que llegue a 10 y se calcule con su precio, al precio original se le restan 10kg y se calcula el precio con esas 3 variables
         */

        if (pesoRedondeado >= 1 && pesoRedondeado <= 5){
            precio = Math.round((PRECIO_BASE + pesoRedondeado * PRECIO_KILO_TRAMO1) * 100) / 100.0;
        } else if (pesoRedondeado >= 6 && pesoRedondeado <= 10){
            segundoPeso = 5;
            pesoRedondeado = pesoRedondeado - 5;
            precio = Math.round((PRECIO_BASE + segundoPeso * PRECIO_KILO_TRAMO1 + pesoRedondeado * PRECIO_KILO_TRAMO2) * 100) / 100.0;
        } else {
            segundoPeso = 5;
            tercerPeso = 5;
            pesoRedondeado = pesoRedondeado - 10;
            precio = Math.round((PRECIO_BASE + segundoPeso * PRECIO_KILO_TRAMO1 + tercerPeso * PRECIO_KILO_TRAMO2 + pesoRedondeado * PRECIO_KILO_TRAMO3) * 100) / 100.0;
        }
        return precio;
    }

    /**
     * @param presupuesto dinero disponible en euros
     * @return el máximo número de kilos enteros que se pueden enviar con ese
     * dinero (0 si no llega ni para un kilo)
     */
    public int calcularKilosMaximos(double presupuesto) {
        // TODO
        int peso = 1;
        // mientras el presupuesto sea mayor al precio se aumenta el peso en 1
        while (presupuesto >= calcularPrecio(peso)){
            peso++;
        }
        // cuando se salga del bucle se resta 1 al peso para devolver el máximo a pagar
        return peso - 1;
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
        int naturales = 0;
        int habiles = 0;
        int diaActual = diaRegistro;

        /*
         * Mientras el plazo sea mayor que los dias hábiles, todos los dias incrementan.
         * Mientras el diaActual sea 6 o 7 (sabado y domingo) solo incrementa el día actual y los días naturales.
         * Si el diaActual es mayor que 7, su valor pasa a ser 1.
         */

        while (plazoHabiles > habiles){
            diaActual ++;
            naturales ++;
            habiles ++;
            while (diaActual > 5 && diaActual <= 7){
                diaActual ++;
                naturales ++;
            }if (diaActual > 7){
                diaActual = 1;
            }
        }
        return naturales;
    }

    /**
     * @return el día de la semana de la entrega (1 a 7)
     */
    public int calcularDiaEntrega(int diaRegistro, int plazoHabiles) {
        // TODO
        int habiles = 0;
        int diaActual = diaRegistro;

        /*
         * Usamos el mismo bucle que el ejercicio anterior pero quitamos naturales, porque no hace falta.
         * Mantenemos habiles porque sin ellos no tenemos condicion para el bucle.
         */

        while (plazoHabiles > habiles){
            diaActual ++;
            habiles ++;
            while (diaActual > 5 && diaActual <= 7){
                diaActual ++;
            }if (diaActual > 7){
                diaActual = 1;
            }
        }
        return diaActual;
    }

    // Puedes añadir métodos privados de ayuda
}
