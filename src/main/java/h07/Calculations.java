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

    /**
     * Calculates the nth power of x, where n is an integer.
     * @param x the number to calculate the power of
     * @param n the degree of the power
     * @return the nth power of x
     */
    @DoNotTouch
    private static double pow(double x, int n) {
        double result = 1;
        for (int i = 0; i < n; i++) {
            result *= x;
        }
        return result;
    }

    /**
     * Approximates the exponential function with precision n using a series expansion.
     *
     * @param x the argument of the exponential function
     * @param n the number of terms to include in the approximation
     * @return the approximate value of e
     */
    @StudentImplementationRequired
    public static double approxExp(double x, int n) {
        return n == 0 ? pow(x, n) / factorial(n) : approxExp(x, n - 1) + pow(x, n) / factorial(n);
    }

    /**
     * Approximates the xth power of a.
     *
     * @param a the number to approximate the power of
     * @param x the degree of the power
     * @param n the precision of the approximation
     * @return approximation of the xth power of a
     */
    @StudentImplementationRequired
    public static double extendedPow(double a, double x, int n) {
        return approxExp(x * StrictMath.log(a), n);
    }

}
