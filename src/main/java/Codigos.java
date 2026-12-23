/**
 * Utilidades para trabajar con los números de envío y los códigos de
 * seguimiento. Solo tiene métodos estáticos: no hace falta crear objetos.
 *
 * Un código de seguimiento es el número de envío seguido de un dígito de
 * control. Por ejemplo, el envío 1234 tiene el código 12348.
 *
 * @ivanalvarez
 */
public class Codigos {

    /**
     * @param numero un número mayor o igual que 0
     * @return cuántas cifras tiene (el 0 tiene una cifra)
     */
    public static int contarCifras(int numero) {
        // TODO
        int cifras = 0;
        do{
            cifras += 1;
            numero = numero / 10;
        }
        while(numero != 0);
        return cifras;
    }

    /**
     * @param numero un número mayor o igual que 0
     * @return la suma de sus cifras. Ejemplo: 1234 -> 10
     */
    public static int sumarCifras(int numero) {
        // TODO
        int cifras = 0;
        int auxiliar = numero;
        int total = 0;
        while (auxiliar != 0){
            cifras = auxiliar % 10;
            total += cifras;
            auxiliar = auxiliar / 10;
        }
        return total;
    }

    /**
     * La raíz digital se obtiene sumando las cifras del número, después las
     * cifras del resultado, y así hasta que quede una sola cifra.
     * Ejemplo: 98765 -> 35 -> 8.
     * Se hace de forma RECURSIVA.
     *
     * @param numero un número mayor o igual que 0
     * @return su raíz digital (de 0 a 9)
     */
    public static int calcularRaizDigital(int numero) {
        // TODO
        int resultado;
        if (numero >= 0 && numero <= 9){
            resultado = numero;
            return resultado;
        } else{
            resultado = calcularRaizDigital(sumarCifras(numero));
        }
        return resultado;
    }

    /**
     * Calcula el dígito de control de un número de envío:
     * 1. Se recorren sus cifras de derecha a izquierda. La primera se
     *    multiplica por 3, la segunda por 1, la tercera por 3, y así
     *    alternando, y se suman los productos.
     * 2. El dígito de control es lo que le falta a esa suma para llegar a la
     *    siguiente decena (0 si ya es múltiplo de 10).
     * Ejemplo: 1234 -> 4*3 + 3*1 + 2*3 + 1*1 = 22 -> dígito 8.
     *
     * @param numero número de envío, mayor o igual que 0
     * @return el dígito de control (de 0 a 9)
     */
    public static int calcularDigitoControl(int numero) {
        // TODO
        int auxiliar;
        int suma = 0;
        int cifras = contarCifras(numero);
        boolean multiplicar = true;

        // para restar una cifra y que el número de cifras sea par se divide entre 10, luego la cifra se añade a auxiliar y se multiplica por lo que corresponde, luego suma lo guarda.
        while (numero != 0){
            if (multiplicar){
                auxiliar = ((numero % 10) * 3);
                suma += auxiliar;
                cifras = cifras / 10;
            } else{
                auxiliar = (numero % 10);
                suma += auxiliar;
                cifras = cifras / 10;
            }
            multiplicar = !multiplicar;
            numero = numero / 10;
        }

        int digito = 10 - (suma % 10);
        if (digito == 10){
            digito = 0;
        }
        return digito;
    }

    /**
     * @param numero número de envío, mayor o igual que 0
     * @return el código de seguimiento: el número seguido de su dígito de
     * control. Ejemplo: 1234 -> 12348
     */
    public static int generarCodigo(int numero) {
        // TODO
        // se multiplica el numero por 10 para dejar un espacio libre al dígito de control, que se suma en la última cifra
        int repuesto = numero * 10;
        return repuesto + calcularDigitoControl(numero);

    }

    /**
     * Un código es válido si tiene al menos dos cifras y su última cifra es
     * el dígito de control del número formado por las demás.
     *
     * @return true si el código es válido
     */
    public static boolean esCodigoValido(int codigo) {
        // TODO
        boolean valido;
        // la primera condición indica que el código es válido solo si tiene dos o más números, la segunda indica que el último número del código (que se supone que es el dígito de control) debe ser igual al cálculo del dígito de control (sin ese último número)
        if (contarCifras(codigo) >= 2 && codigo % 10 == calcularDigitoControl(codigo / 10)){
            valido = true;
        } else {
            valido = false;
        }
        return valido;
    }
}
