package h07;

public class BigNumber {

    public final BitType type;
    public final BigNumber followingBits;
    public final boolean mostSignificantBit;

    public BigNumber(boolean value) {
        this.type = BitType.LSB;
        this.followingBits = null;
        this.mostSignificantBit = value;
    }

    public BigNumber(boolean mostSignificantBit, BigNumber followingBits) {
        this.type = BitType.FOLLOWING;
        this.followingBits = followingBits;
        this.mostSignificantBit = mostSignificantBit;
    }

    private static boolean getBit(long value, int index) {
        long mask = 1L << index;
        return (value & mask) != 0;
    }

    private static int log(final long x, final long base){
        return (int) (Math.log(x) / Math.log(base));
    }

    public static BigNumber fromLong(long value) {
        final int limit = (int) Math.ceil(log(value, 2));
        BigNumber bigNumber = new BigNumber(getBit(value, 0));
        for (int i = 1; i < 64; i++) {
            bigNumber = new BigNumber(getBit(value, i), bigNumber);
        }
        return bigNumber;
    }

    public long toLong() {
        long depth = 1;
        BigNumber current = this;
        while (current.type != BitType.LSB) {
            current = current.followingBits;
            depth += 1;
        }
        current = this;
        while (current.type != BitType.LSB) {
            
        }
        return 0L;
    }

    private boolean checkCarry(BigNumber bigNumber) {
        if (type == BitType.LSB) {
            return false;
        }
        if (followingBits.mostSignificantBit && bigNumber.followingBits.mostSignificantBit) {
            return true;
        }
        if (followingBits.mostSignificantBit || bigNumber.followingBits.mostSignificantBit) {
            return followingBits.checkCarry(bigNumber.followingBits);
        }
        return false;
    }

    public BigNumber add(BigNumber bigNumber) {
        if (type == BitType.LSB) {
            return new BigNumber(mostSignificantBit ^ bigNumber.mostSignificantBit ^ checkCarry(bigNumber));
        }
        return new BigNumber(followingBits.mostSignificantBit ^ bigNumber.followingBits.mostSignificantBit ^ checkCarry(bigNumber), followingBits.add(bigNumber.followingBits));
    }

    @Override
    public String toString() {
        if (type == BitType.LSB) {
            return "" + (mostSignificantBit ? 1 : 0);
        }
        return "" + (mostSignificantBit ? 1 : 0) + followingBits;
    }
}
