package h07;

public class Number9Large {
    /**
     * The bit value of this node, if this is the root node it is the least
     * significant bit (LSB first).
     */
    public final boolean bit;
    /**
     * The next more significant bit in this number, must be null if its the most
     * significant bit of the number, ensuring no leading 0's exist in the number
     */
    public Number9Large nextBits;

    public Number9Large(boolean bit) {
        this.bit = bit;
        this.nextBits = null;
    }

    public Number9Large(boolean bit, Number9Large nextBits) {
        this.bit = bit;
        this.nextBits = nextBits;
    }

    /**
     * helper function to get the bit at a specific index of a long value
     * used in the construction of a Number9Large value from a long value
     *
     * @param value the long value to get the bit from
     * @param index the index of the bit to get, 0 is the least significant bit
     * @return the bit at the specified index of the long value
     */
    private static boolean getBit(long value, int index) {
        return ((value >> index) & 1) != 0;
    }

    /**
     * generates a {@code Number9Large} value from a long value, the msb of the long
     * value will be the msb of the generated Number9Large value
     * ensuring no leading 0's exist in the generated Number9Large value
     *
     * @param value the long value to convert
     * @return the generated Number9Large value
     */
    public static Number9Large fromLong(long value) {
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
    private static Number9Large addRecursiveHelper(Number9Large a, Number9Large b, boolean carry) {
        if (a == null && b == null) {
            return carry ? new Number9Large(true) : null;
        }
        boolean bitA = a != null ? a.bit : false;
        boolean bitB = b != null ? b.bit : false;
        boolean sum = bitA ^ bitB ^ carry;
        boolean newCarry = (bitA && bitB) || (bitA && carry) || (bitB && carry);

        Number9Large next = addRecursiveHelper(
                a != null ? a.nextBits : null,
                b != null ? b.nextBits : null,
                newCarry);

        return new Number9Large(sum, next);
    }

    public Number9Large addRecursive(Number9Large other) {
        return addRecursiveHelper(this, other, false);
    }

    // note for task iterative, the tail, aka nextBits must be modified unlike with
    // recursion where its immutable
    public Number9Large addIterative(Number9Large other) {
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

    public Number9Large multiplyIterative(Number9Large other) {
        Number9Large multiplier = other;
        Number9Large multiplicand = this;

        Number9Large result = null;
        while (multiplier != null) {
            if (multiplier.bit) {
                result = result == null ? multiplicand
                        : addRecursiveHelper(result, multiplicand, false);
            }
            multiplicand = shiftLeft(multiplicand);
            multiplier = shiftRight(multiplier);
        }

        return result;
    }

    private static Number9Large multiplyRecursiveHelper(Number9Large multiplicand, Number9Large multiplier) {
        if (multiplier == null) {
            return null;
        }

        Number9Large partialProduct = multiplier.bit ? multiplicand : null;

        return addRecursiveHelper(partialProduct,
                shiftLeft(
                        multiplyRecursiveHelper(
                                multiplicand,
                                shiftRight(multiplier))),
                false);
    }

    public Number9Large multiplyRecursive(Number9Large other) {
        return multiplyRecursiveHelper(this, other);
    }

    /*
     * no longer needed
     *
     * private static boolean check_not_zero(Number9Large number) {
     * if (number == null) {
     * return false;
     * }
     *
     * Number9Large iter = number;
     * while (iter != null) {
     * if (iter.bit) {
     * return true;
     * }
     * iter = iter.nextBits;
     * }
     * return false;
     * }
     */
    
    /**
     * 
     * @param exponent
     * @return
     */
    public Number9Large powIterative(Number9Large exponent) {
        Number9Large base = this;
        Number9Large result = new Number9Large(true); // Initialize result as 1

        Number9Large expIter = exponent;

        while (expIter != null) {
            if (expIter.bit) {
                result = result.multiplyIterative(base);
            }
            base = base.multiplyIterative(base);
            expIter = shiftRight(expIter);
        }

        return result;
    }

    /**
     * Evaluates a polynomial with arbitrary coefficients and exponents at the current Number9Large value.
     *
     * @param coefficients an array of Number9Large representing the coefficients of the polynomial
     * @param exponents    an array of Number9Large representing the exponents of the polynomial
     * @return a Number9Large representing the evaluated result of the polynomial
     */
    public Number9Large evaluateArbitraryPolynomial(Number9Large[] coefficients, Number9Large[] exponents) {
        Number9Large result = null;
        for (int i = 0; i < coefficients.length; i++) {
            Number9Large termValue = coefficients[i].multiplyIterative(this.powIterative(exponents[i]));
            result = result == null ? termValue : result.addIterative(termValue);
        }
        return result;
    }

    /**
     * Returns a string representation of the Number9Large value in binary format, along with its decimal equivalent.
     */
    @Override
    public String toString() {
        return Utils.toBinaryString_helper(this) + " (decimal: " + Utils.toDecimalString_helper(this) + ")";
    }
}
