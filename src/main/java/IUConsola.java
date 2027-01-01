import java.util.Scanner;

/**
 * Interfaz de texto de la aplicación: es la única clase que lee del teclado
 * y escribe en pantalla. Los cálculos los hacen sus colaboradores, que
 * recibe en el constructor.
 *
 * @Iván Álvarez
 */
public class IUConsola {

    private static final int GENERAR_CODIGO = 1;
    private static final int VALIDAR_CODIGO = 2;
    private static final int CALCULAR_ENVIO = 3;
    private static final int KILOS_MAXIMOS = 4;
    private static final int DIBUJAR_PILA = 5;
    private static final int TABLA_PRECIOS = 6;
    private static final int SALIR = 7;

    private static final int MAX_NUMERO_ENVIO = 9999999;
    private static final int MAX_CODIGO = 99999999;
    private static final int ALTURA_BARRAS = 3;

    private Scanner teclado;
    private CalculadoraEnvios calculadora;
    private PintorEtiquetas pintor;

    public IUConsola(CalculadoraEnvios calculadora, PintorEtiquetas pintor) {
        this.teclado = new Scanner(System.in);
        this.calculadora = calculadora;
        this.pintor = pintor;
    }

    /**
     * Muestra el menú y ejecuta la opción elegida, una y otra vez, hasta que
     * se elige SALIR.
     */
    public void iniciar() {
        // TODO
        // Creamos una variable donde se guarda lo que escoje el usuario.
        int opcion = 0;
        // Mientras la variable no sea 7, se muestra el menú, y la opción pasa a ser el entero que escoja el usuario.
        // Con un switch se decide que hace cada opción.
        while (opcion != 7){
            mostrarMenu();
            opcion = leerEntero("Opción", 1, 7);
            switch (opcion){
                case 1:
                    generarCodigo();
                    break;
                case 2:
                    validarCodigo();
                    break;
                case 3:
                    calcularEnvio();
                    break;
                case 4:
                    calcularKilosMaximos();
                    break;
                case 5:
                    dibujarPila();
                    break;
                case 6:
                    mostrarTablaPrecios();
                    break;
                case 7:
                    System.out.print("Hasta pronto");
                    break;
            }
            if (opcion != 7) {
                System.out.print("Pulsa Intro para continuar...");
                teclado.nextLine();
            }
        }

    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("========= PaqExpress =========");
        System.out.println(GENERAR_CODIGO + ". Generar código de seguimiento");
        System.out.println(VALIDAR_CODIGO + ". Validar código de seguimiento");
        System.out.println(CALCULAR_ENVIO + ". Calcular precio y entrega");
        System.out.println(KILOS_MAXIMOS + ". Kilos máximos con un presupuesto");
        System.out.println(DIBUJAR_PILA + ". Dibujar una pila de paquetes");
        System.out.println(TABLA_PRECIOS + ". Tabla de precios");
        System.out.println(SALIR + ". Salir");
    }

    private void generarCodigo() {
        int numero = leerEntero("Número de envío", 1, MAX_NUMERO_ENVIO);
        int codigo = Codigos.generarCodigo(numero);
        System.out.println("Código de seguimiento: " + codigo);
        System.out.println("Calle de la cinta: " + Codigos.calcularRaizDigital(numero));
        System.out.print(pintor.dibujarCodigoBarras(codigo, ALTURA_BARRAS));
    }

    private void validarCodigo() {
        int codigo = leerEntero("Código de seguimiento", 0, MAX_CODIGO);
        if (Codigos.esCodigoValido(codigo)) {
            System.out.println("El código " + codigo + " es válido");
        } else {
            System.out.println("El código " + codigo + " NO es válido");
        }
    }

    private void calcularEnvio() {
        // TODO (fíjate en generarCodigo y dibujarPila)
        // A cada variable se le asigna un método que le da su valor.
        double peso = leerDecimalPositivo("Peso (kg)");
        int registro = leerEntero("Día de registro (1 lunes ... 7 domingo)", 1, 7 );
        int habiles = leerEntero("Plazo en días hábiles",1,10);
        double precio = calculadora.calcularPrecio(peso);
        int naturales = calculadora.calcularDiasNaturales(registro,habiles);
        int entrega = calculadora.calcularDiaEntrega(registro,habiles);

        //luego se imprimen el precio y la entrega.
        System.out.printf("Precio: %.2f €\n", precio);
        System.out.printf("Se entrega dentro de %d día/s, el %s\n", naturales,nombreDia(entrega));
    }

    private void calcularKilosMaximos() {
        // TODO
        // Creamos las variables presupuesto y kilos para guardar los valores usando métodos auxiliares.
        double presupuesto = leerDecimalPositivo("Presupuesto (€)");
        int kilos = calculadora.calcularKilosMaximos(presupuesto);

        /*
         * Si los kilos son mayores que 0, el mensaje indica cuantos kilos se pueden comprar con el presupuesto dado.
         * Si no, el mensaje indica que con ese presupuesto no se puede comprar nada.
         */
        if (kilos > 0) {
            System.out.printf("Con %.2f € se pueden enviar hasta %d kg\n", presupuesto, kilos);
        } else{
            System.out.printf("Con %.2f € no se puede enviar nada\n", presupuesto);
        }
    }

    private void mostrarTablaPrecios() {
        int maxKilos = leerEntero("Hasta cuántos kilos", 1, 20);
        System.out.print(pintor.dibujarTablaPrecios(calculadora, maxKilos));
    }

    private void dibujarPila() {
        int niveles = leerEntero("Niveles", 1, 10);
        System.out.print(pintor.dibujarPila(niveles));
    }

    /**
     * Pide un número entero hasta que se teclea uno válido entre min y max
     * (ambos incluidos). Si se teclea algo que no es un número, se avisa y
     * se vuelve a pedir.
     */
    private int leerEntero(String mensaje, int min, int max) {
        // TODO
        // Creamos una variable para poner en el while, que decide si el numero es valido o no.
        // Creamos tambien una variable que represente el número escogido.
        boolean valido = false;
        int numero = 0;
        /* Mientras el numero no sea valido, se manda el mensaje, si hasNext.Int da true el numero se valida y lee y se abre otra posibilidad.
         * Si el numero es más pequeño que el minimo y más grande que el máximo se avisa que está fuera de rango.
         * En cualquier otro caso valido pasa a ser true.
         * En cambio si next.Int da falso se manda el aviso de que el numero no es entero.
         */
        while (valido == false){
            System.out.printf("%s [%d-%d]: ",mensaje,min,max);
            if (teclado.hasNextInt()){
                numero = teclado.nextInt();
                if (numero < min || numero > max){
                    System.out.println("Fuera de rango");
                }else{
                    valido = true;
                }
            } else {
                System.out.println("Eso no es un número entero");
            }
            teclado.nextLine();
        }
        return numero;
    }

    /**
     * Pide un número decimal hasta que se teclea uno mayor que 0.
     */
    private double leerDecimalPositivo(String mensaje) {
        // repetimos el mismo concepto que el método anterior pero adaptándolo a double.
        boolean valido = false;
        double numero = 0;

        while (valido == false){
            System.out.printf("%s: ",mensaje);
            if (teclado.hasNextDouble()){
                numero = teclado.nextDouble();
                if (numero <= 0){
                    System.out.println("Debe ser mayor que 0");
                } else{
                    valido = true;
                }
            } else{
                System.out.println("Eso no es un número");
            }
            teclado.nextLine();
        }

        return numero;
    }

    /**
     * @return el nombre del día de la semana (1 lunes ... 7 domingo)
     */
    private String nombreDia(int dia) {
        switch (dia) {
            case 1:
                return "lunes";
            case 2:
                return "martes";
            case 3:
                return "miércoles";
            case 4:
                return "jueves";
            case 5:
                return "viernes";
            case 6:
                return "sábado";
            default:
                return "domingo";
        }
    }

    private void pausa() {
        System.out.print("Pulsa Intro para continuar...");
        teclado.nextLine();
    }
}
