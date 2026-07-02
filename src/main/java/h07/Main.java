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
        Number9Large a = Number9Large.fromLong(111);
        Number9Large b = Number9Large.fromLong(37);
        System.out.println("a: " + a);
        System.out.println("b: " + b);

        Number9Large sum = a.add_recursive(b);
        System.out.println("Sum (recursive): " + sum);
        Number9Large sum_it = a.add_iterative(b);
        System.out.println("Sum (iterative): " + sum_it);

        Number9Large product = a.multiply_iterative(b);
        System.out.println("Product (iterative): " + product);
        Number9Large product_rec = a.multiply_recursive(b);
        System.out.println("Product (recursive): " + product_rec);

        // additional testing code handling inequal truncation of a and b
        Number9Large c = Number9Large.fromLong(3);
        System.out.println("c (truncated): " + c);
        System.out.println("c (truncated binary): " + c);

        Number9Large sum_trunc = a.add_recursive(c);
        System.out.println("Sum (truncated): " + sum_trunc);
        Number9Large sum_trunc_it = a.add_iterative(c);
        System.out.println("Sum (truncated, iterative): " + sum_trunc_it);

        Number9Large product_trunc = a.multiply_iterative(c);
        System.out.println("Product (truncated): " + product_trunc);
        Number9Large product_trunc_rec = a.multiply_recursive(c);
        System.out.println("Product (truncated, recursive): " + product_trunc_rec);

        Number9Large fastexp = a.pow_iterative(b);
        System.out.println("Fast exponentiation (iterative): " + fastexp);

    }
}
