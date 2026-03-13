package sobrecarga;

import java.util.Scanner;

public final class TesteSobrecarga {
    private TesteSobrecarga() {

    }

    /**
     * o metodo roda a main.
     * @param args .
     */
    public static void main(final String[] args) {
        Calculadora calc = new Calculadora();
        Scanner teclado = new Scanner(System.in);
        System.out.println(calc.somar(2, 3));       // Chama o primeiro método
        System.out.println(calc.somar(2, 3, 4));    // Chama o segundo método
        System.out.println(calc.somar(2.5, 3.5));   // Chama o terceiro método
    }
}
