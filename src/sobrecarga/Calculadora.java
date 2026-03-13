package sobrecarga;

public final class Calculadora {

    /**
     * @param a é valor 1
     * @param b é balor 2
     * @return a + b
     */
    public int somar(final int a, final int b) {
        return a + b;
    }

    /**
     * @param a é valor 1.
     * @param b é valor 2.
     * @param c é valor 3.
     * @return a + b + c.
     */
    public int somar(final int a, final int b, final int c) {
        return a + b + c;

    }

    /**
     * @param a é valor 1.
     * @param b é valor 2.
     * @return a + b.
     */
    public double somar(final double a, final double b) {
        return a + b;
    }
}