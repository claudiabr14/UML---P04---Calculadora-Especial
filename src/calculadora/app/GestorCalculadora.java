package calculadora.app;

import calculadora.dominio.*;

/**
 * Gestiona la lógica principal de la aplicación.
 */
public class GestorCalculadora {

    private final Calculadora calculadora;
    private final Analizador analizador;

    public GestorCalculadora() {
        this.calculadora = new Calculadora();
        this.analizador = new Analizador();
    }

    /**
     * Procesa una entrada del usuario.
     *
     * @param entrada línea introducida
     */
    public void procesar(String entrada) {

        ResultadoAnalisis resultado =
                analizador.analizar(entrada, calculadora.getResultado());

        switch (resultado.comando()) {

            case CALCULO -> {
                try {
                    double r = calculadora.calcular(
                            entrada,
                            resultado.numeros(),
                            resultado.operadores());
                    System.out.println(r);
                } catch (Exception e) {
                    System.out.println("ERROR");
                }
            }

            case LIST -> {
                int i = 1;
                for (Operacion op : calculadora.getHistorial()) {
                    System.out.println(i++ + ". " + op);
                }
                System.out.println("Resultado actual: "
                        + calculadora.getResultado());
            }

            case RESET -> {
                calculadora.reset();
                System.out.println("Calculadora reiniciada.");
            }

            case RESULT -> System.out.println(calculadora.getResultado());

            case QUIT -> System.exit(0);

            case ERROR -> System.out.println("ERROR");
        }
    }
}