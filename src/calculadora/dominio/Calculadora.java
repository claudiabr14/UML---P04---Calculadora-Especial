package calculadora.dominio;

import java.util.ArrayList;
import java.util.List;

public class Calculadora {

    private double resultado;
    private final List<Operacion> historial;

    /**
     * Crea una calculadora con resultado inicial 0.
     */
    public Calculadora() {
        this.resultado = 0;
        this.historial = new ArrayList<>();
    }

    /**
     * Ejecuta un cálculo sin prioridad de operadores.
     *
     * @param expresion expresión original
     * @param numeros lista de operandos
     * @param operadores lista de operadores
     * @return resultado final
     * @throws ArithmeticException si hay división por cero
     */
    public double calcular(String expresion,
                           List<Double> numeros,
                           List<TipoOperador> operadores) {

        double resultadoTemporal = numeros.get(0);

        for (int i = 0; i < operadores.size(); i++) {

            double siguiente = numeros.get(i + 1);

            switch (operadores.get(i)) {
                case SUMA -> resultadoTemporal += siguiente;
                case RESTA -> resultadoTemporal -= siguiente;
                case MULTIPLICACION -> resultadoTemporal *= siguiente;
                case DIVISION -> {
                    if (siguiente == 0) {
                        throw new ArithmeticException("División por cero");
                    }
                    resultadoTemporal /= siguiente;
                }
            }
        }

        this.resultado = resultadoTemporal;
        historial.add(new Operacion(expresion, resultadoTemporal));

        return resultadoTemporal;
    }

    /**
     * Reinicia el estado de la calculadora.
     */
    public void reset() {
        resultado = 0;
        historial.clear();
    }

    public double getResultado() {
        return resultado;
    }

    public List<Operacion> getHistorial() {
        return historial;
    }
}