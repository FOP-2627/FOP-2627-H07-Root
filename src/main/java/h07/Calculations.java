package h07;

public class Calculations {
    public static long factorial(long value) {
        return value == 0 ? 1 : factorial(value - 1) * value;
    }

    public static double approxE(int n) {
        return n == 0 ? (double) 1 / factorial(n) : approxE(n - 1) + (double) 1 / factorial(n);
    }
}
