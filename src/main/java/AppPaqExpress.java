/**
 * Punto de entrada de la aplicación. Se da completa.
 * Crea los objetos que hacen los cálculos y se los pasa a la interfaz.
 *
 * @author (profesorado)
 */
public class AppPaqExpress {

    public static void main(String[] args) {
        CalculadoraEnvios calculadora = new CalculadoraEnvios();
        PintorEtiquetas pintor = new PintorEtiquetas();
        IUConsola interfaz = new IUConsola(calculadora, pintor);
        interfaz.iniciar();
    }
}
