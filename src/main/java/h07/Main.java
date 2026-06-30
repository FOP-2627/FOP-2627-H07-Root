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
        Number9Large a = Number9Large.fromLong(7);
        Number9Large b = Number9Large.fromLong(3);
        System.out.println("a: " + a.toLong());
        System.out.println("b: " + b.toLong());

        Number9Large sum = a.add_recursive(b);
        System.out.println("Sum: " + sum.toLong());
        
        Number9Large product = a.multiply_iterative(b);
        System.out.println("Product: " + product.toLong());
    }
}
