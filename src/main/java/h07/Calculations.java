package h07;

public class Calculations {
    public static long factorial(long value) {
        if (value == 0) {
            return 1;
        }
        return factorial(value - 1) * value;
    }

    public static double approxE(int n) {
        if (n == 0) {
            return (double) 1 / factorial(n);
        }
        return approxE(n - 1) + (double) 1 / factorial(n);
    }
}
