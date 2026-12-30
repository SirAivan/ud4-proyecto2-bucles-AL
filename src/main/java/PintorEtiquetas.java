/**
 * Dibujos de texto para etiquetas y para el almacén.
 * Los métodos no escriben en pantalla: devuelven el dibujo como un String
 * en el que cada línea termina con un salto de línea ("\n").
 *
 * @Ivan Alvarez
 */
public class PintorEtiquetas {

    /**
     * Dibuja una caja con el ancho y el alto interiores indicados.
     * Ejemplo con ancho 4 y alto 2:
     * <pre>
     * +----+
     * |    |
     * |    |
     * +----+
     * </pre>
     */
    public String dibujarCaja(int ancho, int alto) {
        // TODO
        /*
         * guion y barra guardan los espacios para los guiones y las barras del resultado final.
         * tapas representa la parte de arriba y de abajo de la caja.
         * bordes representa los lados de la caja, se inicializa para que no de error.
         */
        String guion = "";
        String barra = "";
        String tapas;
        String bordes = "";

        /*
         * El primer bucle acumula el número necesario de guiones en función del ancho.
         * Mientras espacio sea inferior al ancho establecido se siguen añadiendo guiones.
         */
        for (int espacio = 0; espacio < ancho; espacio ++){

            guion += "-";

        }

        // El resultado se guarda en la variable tapas
        tapas = String.format("+%s+\n", guion);

        /*
         * El segundo bucle acumula el número de espacios necesario para los extremos.
         * Se usa ancho de tope para el bucle porque el ancho de los extremos depende de él.
         */
        for (int espacio = 0; espacio < ancho; espacio ++){

            barra += " ";


        }

        /*
         * El tercer bucle es para acumular el ancho de los extremos el número de veces necesario según el alto.
         * Se usa alto como tope y se guarda en bordes.
         */
        for (int espacio = 0; espacio < alto; espacio ++){
            bordes += String.format("|%s|\n", barra);
        }

        return tapas + bordes + tapas;
    }

    /**
     * Dibuja una pila de paquetes con forma de pirámide: el nivel de arriba
     * tiene un paquete y cada nivel tiene uno más que el anterior. Cada
     * paquete es "[#]" y cada nivel se desplaza 2 espacios a la derecha
     * respecto al de debajo. Ejemplo con 3 niveles:
     * <pre>
     *     [#]
     *   [#][#]
     * [#][#][#]
     * </pre>
     */
    public String dibujarPila(int niveles) {
        // TODO
        /*
         * paquete representa cada uno de los paquetes de cada nivel, ahí se acumularan.
         * espacio representa los dos espacios a la derecha en cada nivel.
         * pila se usará para juntar espacio y paquete y devolverlo al final.
         */

        String paquete = "";
        String espacio = "";
        String pila = "";

        /*
         * El primer bucle va por filas, mientras las filas sean menores o iguales que los niveles el bucle sigue.
         * El primer bucle anidado es para acumular los espacios, mientras el hueco libre sea menor que el nivel
         * menos la fila actual el bucle sigue, es así para poner espacio solo a los niveles necesarios (el último no tiene).
         * El segundo bucle anidado es para acumular en paquete, mientras el número de paquetes sea menor que la fila el bucle sigue.
         * Al final de cada vuelta se junta el resultado en fila, añadiendo un salto de línea, luego
         * se resetea paquete y espacio para volver a empezar de cero.
         */
        for (int fila = 1; fila <= niveles; fila++){

            for (int hueco = 0; hueco < niveles - fila; hueco ++){
                espacio += "  ";
            }

            for (int paquetes = 0; paquetes < fila; paquetes ++){
                paquete += "[#]";
            }

            pila += String.format("%s%s\n",espacio, paquete);
            paquete = "";
            espacio = "";
        }

        return pila;
    }

    /**
     * Dibuja un código de barras sencillo. Cada cifra del código, de izquierda
     * a derecha, se representa con tantas barras '|' como valga la cifra más
     * una. Las cifras se separan con un espacio, y no hay espacio al final de
     * la línea. Esa línea se repite en tantas filas como indique la altura, y
     * debajo se escribe el código.
     * Ejemplo con el código 102 y altura 2:
     * <pre>
     * || | |||
     * || | |||
     * 102
     * </pre>
     */
    public String dibujarCodigoBarras(int codigo, int altura) {
        // TODO
        /*
         * potencia es la potencia de 10 por la que hay que dividir el código.
         * auxiliar es donde se guarda el resultado de ir dividiendo el código.
         * ayuda es una copia del código para el resultado final.
         * partes es la cuenta de cada barra en cada dígito.
         * lineas es donde se guarda la línea completa del código y se apila sobre si misma.
         * barras es donde se guarda el resultado final de lineas y se añade el numero del código.
         */
        int potencia = 1;
        int auxiliar;
        int ayuda = codigo;
        int partes;
        String lineas = "";
        String barras;
        /*
         * El primer while calcula la potencia de 10 necesaria.
         */
        while (codigo / potencia >= 10){
            potencia = potencia * 10;
        }
        /*
         * El segundo while guarda en auxiliar el dígito del que se van a sacar las barras.
         * Luego retira ese dígito de código.
         * Reduce la potencia.
         * Y cuenta las partes (barras) que hay en ese dígito.
         *
         * El for crea las partes del codigo de barras en líneas, mientras el contador sea menor que las partes este proceso se repite (esto se hace en cada número).
         * El if añade un espacio al final de cada conjunto de barras del dígito, excepto cuando la potencia es 0.
         */
        while (potencia > 0){
            auxiliar = codigo / potencia;
            codigo = codigo % potencia;
            potencia = potencia / 10;
            partes = auxiliar + 1;

            for (int contador = 0; contador < partes; contador ++){
                lineas += "|";
            }
            if (potencia > 0){
                lineas += " ";
            }
        }
        //El segundo for apila las líneas completas sobre sí mismas tantas veces como la altura.
        for (int contador = 1; contador < altura; contador ++){
            lineas += "\n" + lineas;
        }
        //Barras guarda el resultado final juntando líneas y ayuda.
        barras = String.format("%s\n%d\n", lineas, ayuda);
        return barras;
    }

    /**
     * Dibuja una tabla con el precio de enviar de 1 a maxKilos kilos, con las
     * columnas alineadas a la derecha y los precios con dos decimales.
     * Ejemplo con maxKilos 3:
     * <pre>
     * Kilos |    Precio
     * ------+----------
     *     1 |    3,70 €
     *     2 |    4,90 €
     *     3 |    6,10 €
     * </pre>
     * La primera columna mide 5 caracteres y la segunda 9. Los números usan
     * el formato decimal del sistema (coma en un sistema en español).
     */
    public String dibujarTablaPrecios(CalculadoraEnvios calculadora, int maxKilos) {
        // TODO
        int contador = 1;
        double precio = 0;
        String resultado = String.format("%4s | %9s\n------+----------\n", "Kilos", "Precio");
        while (contador <= maxKilos){
            precio = calculadora.calcularPrecio(contador);
            resultado += String.format("%5d | %7.2f €\n",contador, precio);
            contador ++;
        }
        return resultado;
    }

    /**
     * @return un String con el carácter repetido las veces indicadas
     * ("" si veces es 0)
     */
    private String repetir(char caracter, int veces) {
        // TODO
        return "";
    }
}
