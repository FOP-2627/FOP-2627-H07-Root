package h07;

import org.tudalgo.algoutils.student.annotation.*;

/**
 * A class implementing basic calculations used to approximate the value of e
 * and calculate factorials.
 */
public class Calculations {
    /**
     * Calculates the factorial of a given value recursively.
     * 
     * @param value the value to calculate the factorial for
     * @return the factorial of the given value
     */
    @StudentImplementationRequired
    public static long factorial(long value) {
        return value == 0 ? 1 : factorial(value - 1) * value;
    }

    /**
     * Approximates the value of e using a series expansion.
     * 
     * @param n the number of terms to include in the approximation
     * @return the approximate value of e
     */
    @StudentImplementationRequired
    public static double approxE(int n) {
        return n == 0 ? (double) 1 / factorial(n) : approxE(n - 1) + (double) 1 / factorial(n);
    }
}
