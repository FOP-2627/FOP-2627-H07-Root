package h07;

import org.tudalgo.algoutils.student.annotation.*;

/**
 * A class representing a large number using a linked list of bits.
 */
public class BigNumber {
    /**
     * The bit value of this node, if this is the root node it is the least
     * significant bit (LSB first).
     */
    @DoNotTouch
    public final boolean bit;
    /**
     * The next more significant bit in this number, must be null if its the most
     * significant bit of the number, ensuring no leading 0's exist in the number
     */
    @DoNotTouch
    public BigNumber nextBits;

    /**
     * Constructor creating a {@code Number9Large} node with a specified bit value.
     *
     * @param bit the bit value of this node
     */
    @DoNotTouch
    public BigNumber(boolean bit) {
        this.bit = bit;
        this.nextBits = null;
    }

    /**
     * Constructor creating a {@code Number9Large} node with a specified bit value
     * and a reference to the next more significant bit.
     *
     * @param bit      the bit value of this node
     * @param nextBits the next more significant bit in this number
     */
    @DoNotTouch
    public BigNumber(boolean bit, BigNumber nextBits) {
        this.bit = bit;
        this.nextBits = nextBits;
    }

    /**
     * helper function to get the bit at a specific index of a long value
     * used in the construction of a {@code Number9Large} value from a long value
     *
     * @param value the long value to get the bit from
     * @param index the index of the bit to get, 0 is the least significant bit
     * @return the bit at the specified index of the long value
     */
    @DoNotTouch
    private static boolean getBit(long value, int index) {
        return ((value >> index) & 1) != 0;
    }

    /**
     * generates a {@code Number9Large} value from a long value, the msb of the long
     * value will be the msb of the generated {@code Number9Large} value
     * ensuring no leading 0's exist in the generated {@code Number9Large} value
     *
     * @param value the long value to convert
     * @return the generated {@code Number9Large} value
     */
    @DoNotTouch
    public static BigNumber fromLong(long value) {
        int indexOfValueMSB = 63;
        while (indexOfValueMSB >= 0 && !getBit(value, indexOfValueMSB)) {
            indexOfValueMSB--;
        }
        BigNumber bigNumber = null;
        for (int i = indexOfValueMSB; i >= 0; i--) {
            bigNumber = new BigNumber(getBit(value, i), bigNumber);
        }
        return bigNumber;
    }

    /**
     * Converts this {@code Number9Large} value to a long value.
     *
     * @return the long value representing the number
     * @implNote This method assumes that the {@code Number9Large} value can be
     *           represented within the range of a long. If the value exceeds this
     *           range, the result may be incorrect.
     */
    @DoNotTouch
    public long toLong() {
        long result = 0;
        int position = 0;
        BigNumber iter = this;
        while (iter != null) {
            if (iter.bit) {
                result |= (1L << position);
            }
            iter = iter.nextBits;
            position++;
        }
        return result;
    }

    /**
     * A recursive helper method to add two {@code Number9Large} values.
     *
     * @param a     the first number
     * @param b     the second number
     * @param carry the carry bit from the previous addition
     * @return the sum of the two numbers
     */
    @SolutionOnly
    private static BigNumber addRecursiveHelper(BigNumber a, BigNumber b, boolean carry) {
        if (a == null && b == null) {
            return carry ? new BigNumber(true) : null;
        }
        boolean bitA = a != null ? a.bit : false;
        boolean bitB = b != null ? b.bit : false;
        boolean sum = bitA ^ bitB ^ carry;
        boolean newCarry = (bitA && bitB) || (bitA && carry) || (bitB && carry);

        BigNumber next = addRecursiveHelper(
                a != null ? a.nextBits : null,
                b != null ? b.nextBits : null,
                newCarry);

        return new BigNumber(sum, next);
    }

    /**
     * Adds two {@code Number9Large} values recursively.
     *
     * @param other the second number
     * @return the sum of the two numbers
     */
    @StudentImplementationRequired
    public BigNumber addRecursive(BigNumber other) {
        return addRecursiveHelper(this, other, false);
    }

    /**
     * Adds two {@code Number9Large} values iteratively.
     *
     * @param other the second number
     * @return the sum of the two numbers
     */
    @StudentImplementationRequired
    public BigNumber addIterative(BigNumber other) {
        // note for task iterative, the tail, aka nextBits must be modified unlike with
        // recursion where its immutable

        BigNumber resultHead = null;
        BigNumber resultTail = null;

        BigNumber a_iter = this;
        BigNumber b_iter = other;

        boolean carry = false;

        // a_iter is this, and therefor cannot be null, thus at least 1 iteration will
        // be done
        while (a_iter != null || b_iter != null || carry) {
            boolean bitA = a_iter != null ? a_iter.bit : false;
            boolean bitB = b_iter != null ? b_iter.bit : false;

            boolean sum = bitA ^ bitB ^ carry;
            boolean newCarry = (bitA && bitB) || (bitA && carry) || (bitB && carry);

            BigNumber newNode = new BigNumber(sum);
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

    /**
     * Shifts the given {@code Number9Large} value to the left by one bit, by adding
     * a new least significant bit (LSB) with a value of 0.
     *
     * @param number the number to shift
     * @return the shifted number
     */
    @SolutionOnly
    private static BigNumber shiftLeft(BigNumber number) {
        return new BigNumber(false, number);
    }

    /**
     * Shifts the given {@code Number9Large} value to the right by one bit, by
     * removing the least significant bit (LSB).
     * If the number is null, it returns null.
     *
     * @param number the number to shift
     * @return the shifted number
     */
    @SolutionOnly
    private static BigNumber shiftRight(BigNumber number) {
        if (number == null) {
            return null;
        }
        return number.nextBits;
    }

    /**
     * A recursive helper method to multiply two {@code Number9Large} values, using
     * the shift-and-add method.
     *
     * @param multiplicand the number to be multiplied
     * @param multiplier   the number to multiply with
     * @return the product of the two numbers
     */
    @SolutionOnly
    private static BigNumber multiplyRecursiveHelper(BigNumber multiplicand, BigNumber multiplier) {
        if (multiplier == null) {
            return null;
        }

        BigNumber partialProduct = multiplier.bit ? multiplicand : null;

        return addRecursiveHelper(partialProduct,
                shiftLeft(
                        multiplyRecursiveHelper(
                                multiplicand,
                                shiftRight(multiplier))),
                false);
    }

    /**
     * Multiplies two {@code Number9Large} values recursively, using the
     * shift-and-add method.
     *
     * @param other the number to multiply with
     * @return the product of the two numbers
     */
    @StudentImplementationRequired
    public BigNumber multiplyRecursive(BigNumber other) {
        return multiplyRecursiveHelper(this, other);
    }

    /**
     * Multiplies two {@code Number9Large} values iteratively, using the
     * shift-and-add method.
     *
     * @param other the number to multiply with
     * @return the product of the two numbers
     */
    @StudentImplementationRequired
    public BigNumber multiplyIterative(BigNumber other) {
        BigNumber multiplier = other;
        BigNumber multiplicand = this;

        BigNumber result = null;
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

    /**
     * Raises the current {@code Number9Large} value to the power of the specified
     * exponent.
     *
     * @param exponent the exponent to raise the base to
     * @return the result of raising the base to the power of the exponent
     */
    @DoNotTouch
    public BigNumber pow(BigNumber exponent) {
        BigNumber base = this;
        BigNumber result = new BigNumber(true); // Initialize result as 1

        BigNumber expIter = exponent;

        while (expIter != null) {
            if (expIter.bit) {
                result = result.multiplyIterative(base);
            }
            base = base.multiplyIterative(base);
            expIter = expIter.nextBits;
        }

        return result;
    }

    /**
     * Evaluates a polynomial with arbitrary coefficients and exponents at the
     * current {@code Number9Large} value.
     *
     * @param coefficients an array of {@code Number9Large} representing the
     *                     coefficients of the polynomial
     * @param exponents    an array of {@code Number9Large} representing the
     *                     exponents of the polynomial
     * @return a {@code Number9Large} representing the evaluated result of the
     *         polynomial
     */
    @StudentImplementationRequired
    public BigNumber evaluateArbitraryPolynomial(BigNumber[] coefficients, BigNumber[] exponents) {
        BigNumber result = null;
        for (int i = 0; i < coefficients.length; i++) {
            BigNumber termValue = coefficients[i].multiplyIterative(this.pow(exponents[i]));
            result = result == null ? termValue : result.addIterative(termValue);
        }
        return result;
    }

    /**
     * Returns a string representation of the {@code Number9Large} value in binary
     * format, along with its decimal equivalent.
     * This may be useful for debugging and visualization purposes.
     */
    @DoNotTouch
    @Override
    public String toString() {
        return Utils.n9lToBinaryString(this) + " (decimal: " + Utils.n9lToDecimalString(this) + ")";
    }
}
