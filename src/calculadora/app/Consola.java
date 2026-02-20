package calculadora.app;

import java.util.Scanner;

/**
 * Clase principal que inicia la aplicación.
 */
public class Consola {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GestorCalculadora gestor = new GestorCalculadora();

        System.out.println("CALCULADORA");
        System.out.println("-----------------");

        while (true) {
            System.out.print("> ");
            String entrada = scanner.nextLine();
            gestor.procesar(entrada);
        }
    }
}