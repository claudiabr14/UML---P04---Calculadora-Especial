package calculadora.dominio;

public class Operacion {

    private final String expresion;
    private final double resultado;

    /**
     * Crea una operación.
     *
     * @param expresion expresión introducida
     * @param resultado resultado obtenido
     */
    public Operacion(String expresion, double resultado) {
        this.expresion = expresion;
        this.resultado = resultado;
    }

    public double getResultado() {
        return resultado;
    }

    @Override
    public String toString() {
        return expresion + " = " + resultado;
    }
}