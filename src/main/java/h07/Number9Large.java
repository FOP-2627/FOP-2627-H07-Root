package h07;

public class Number9Large {
    // LSB is first!
    public final boolean bit;
    public final Number9Large nextBits;

    public Number9Large(boolean bit) {
        this.bit = bit;
        this.nextBits = null;
    }

    public Number9Large(boolean bit, Number9Large nextBits) {
        this.bit = bit;
        this.nextBits = nextBits;
    }

    // conversion shit will possibly be removed or shit
    private static boolean getBit(long value, int index) {
        return ((value >> index) & 1) != 0;
    }

    public static Number9Large fromLong(long value) {
        Number9Large bigNumber = null;
        for (int i = 63; i >= 0; i--) {
            bigNumber = new Number9Large(getBit(value, i), bigNumber);
        }
        return bigNumber;
    }
    public long toLong() {
        long result = 0;
        int position = 0;
        Number9Large iter = this;
        while (iter != null) {
            if (iter.bit) {
                result |= (1L << position);
            }
            iter = iter.nextBits;
            position++;
        }
        return result;
    }

    private static Number9Large add_recursive_helper(Number9Large a, Number9Large b, boolean carry) {
        if (a == null && b == null) {
            return carry ? new Number9Large(true) : null;
        }
        boolean bitA = a != null ? a.bit : false;
        boolean bitB = b != null ? b.bit : false;
        boolean sum = bitA ^ bitB ^ carry;
        boolean newCarry = (bitA && bitB) || (bitA && carry) || (bitB && carry);

        Number9Large next = add_recursive_helper(
                a != null ? a.nextBits : null,
                b != null ? b.nextBits : null,
                newCarry);

        return new Number9Large(sum, next);
    }

    // rippel carry adder
    public Number9Large add_recursive(Number9Large other) {
        return add_recursive_helper(this, other, false);
    }

    public Number9Large add_iterative(Number9Large other) {

        Number9Large a_iter = this;
        Number9Large b_iter = other;

        // Implementation for iterative adder
        return null;
    }

    // shift and add multiplication
    private static Number9Large shiftLeft(Number9Large number, int positions) {
        Number9Large result = number;
        for (int i = 0; i < positions; i++) {
            result = new Number9Large(false, result);
        }
        return result;
    }

    private static Number9Large shiftRight(Number9Large number, int positions) {
        Number9Large result = number;
        for (int i = 0; i < positions; i++) {
            if (result != null) {
                result = result.nextBits;
            } else {
                break;
            }
        }
        return result;
    }

    public Number9Large multiply_iterative(Number9Large other) {

        Number9Large multiplier = other;
        Number9Large multiplicand = this;

        Number9Large result = null;
        while (multiplier != null) {
            if (multiplier.bit) {
                result = result == null ? multiplicand
                        : add_recursive_helper(result, multiplicand, false);
            }
            multiplicand = shiftLeft(multiplicand, 1);
            multiplier = shiftRight(multiplier, 1);
        }

        return result;
    }

    @Override
    public String toString() {
        if (nextBits == null) {
            return "" + (bit ? 1 : 0);
        }
        return "" + nextBits + (bit ? 1 : 0);
    }
}
