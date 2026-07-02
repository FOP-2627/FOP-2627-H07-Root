package h07;

/**
 * Main entry point in executing the program.
 */
public class Main {
    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {

        // remove all this for the final submission, this is just for testing purposes
        Number9Large a = Number9Large.fromLong(111);
        Number9Large b = Number9Large.fromLong(37);
        System.out.println("a: " + a);
        System.out.println("b: " + b);

        Number9Large sum = a.addRecursive(b);
        System.out.println("Sum (recursive): " + sum);
        Number9Large sum_it = a.addIterative(b);
        System.out.println("Sum (iterative): " + sum_it);

        Number9Large product = a.multiplyIterative(b);
        System.out.println("Product (iterative): " + product);
        Number9Large product_rec = a.multiplyRecursive(b);
        System.out.println("Product (recursive): " + product_rec);

        Number9Large fastexp = a.pow(b);
        System.out.println("Fast exponentiation (iterative): " + fastexp);

        Number9Large[] coefficients = {
                Number9Large.fromLong(1),  // Coefficient for x^0
                Number9Large.fromLong(2),  // Coefficient for x^1
                Number9Large.fromLong(3)   // Coefficient for x^2
        };
        Number9Large[] exponents = {
                Number9Large.fromLong(0),  // Exponent for x^0
                Number9Large.fromLong(1),  // Exponent for x^1
                Number9Large.fromLong(2)   // Exponent for x^2
        };

        Number9Large polynomialResult = a.evaluateArbitraryPolynomial(coefficients, exponents);
        System.out.println("Polynomial evaluation result: " + polynomialResult);
    }
}
