package h07;

public class Number9Large {
    // LSB is first!
    public final boolean bit;
    public Number9Large nextBits;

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

    // identically to the previous function this will generate a Number9Large value,
    // however it will immediately stop once it hit the msb of the long value
    public static Number9Large fromLongTrucated(long value) {
        int indexOfValueMSB = 63;
        while (indexOfValueMSB >= 0 && !getBit(value, indexOfValueMSB)) {
            indexOfValueMSB--;
        }
        Number9Large bigNumber = null;
        for (int i = indexOfValueMSB; i >= 0; i--) {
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

    // rippel carry adder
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

    public Number9Large add_recursive(Number9Large other) {
        return add_recursive_helper(this, other, false);
    }

    // note for task iterative, the tail, aka nextBits must be modified unlike with
    // recursion where its immutable
    public Number9Large add_iterative(Number9Large other) {
        Number9Large resultHead = null;
        Number9Large resultTail = null;

        Number9Large a_iter = this;
        Number9Large b_iter = other;

        boolean carry = false;

        // a_iter is this, and therefor cannot be null, thus at least 1 iteration will
        // be done
        while (a_iter != null || b_iter != null || carry) {
            boolean bitA = a_iter != null ? a_iter.bit : false;
            boolean bitB = b_iter != null ? b_iter.bit : false;

            boolean sum = bitA ^ bitB ^ carry;
            boolean newCarry = (bitA && bitB) || (bitA && carry) || (bitB && carry);

            Number9Large newNode = new Number9Large(sum);
            if (resultHead == null) {
                resultHead = newNode;
                resultTail = newNode;
            } else {
                // resultTail at this point will always be valid as the true case is guaranteed
                // to be executed at least once before the false case can be executed
                resultTail.nextBits = newNode;
                resultTail = newNode;
            }

            carry = newCarry;
            a_iter = a_iter != null ? a_iter.nextBits : null;
            b_iter = b_iter != null ? b_iter.nextBits : null;
        }

        return resultHead;
    }

    // shift and add multiplication
    private static Number9Large shiftLeft(Number9Large number) {
        return new Number9Large(false, number);
    }

    private static Number9Large shiftRight(Number9Large number) {
        if (number == null) {
            return null;
        }
        return number.nextBits;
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
            multiplicand = shiftLeft(multiplicand);
            multiplier = shiftRight(multiplier);
        }

        return result;
    }

    private static Number9Large multiply_recursive_helper(Number9Large multiplicand, Number9Large multiplier) {
        if (multiplier == null) {
            return null;
        }

        Number9Large partialProduct = multiplier.bit ? multiplicand : null;

        return add_recursive_helper(partialProduct,
                shiftLeft(
                        multiply_recursive_helper(
                                multiplicand,
                                shiftRight(multiplier))),
                false);
    }

    public Number9Large multiply_recursive(Number9Large other) {
        return multiply_recursive_helper(this, other);
    }

    @Override
    public String toString() {
        if (nextBits == null) {
            return "" + (bit ? 1 : 0);
        }
        return "" + nextBits + (bit ? 1 : 0);
    }
}
