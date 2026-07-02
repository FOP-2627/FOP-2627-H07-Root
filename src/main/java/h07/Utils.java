package h07;

import java.util.ArrayList;

public class Utils {
    public static String toBinaryString_helper(Number9Large number) {
        Number9Large iter = number;
        StringBuilder sb = new StringBuilder();
        while (iter != null) {
            sb.append(iter.bit ? '1' : '0');
            iter = iter.nextBits;
        }
        return sb.reverse().toString();
    }

    public static String toDecimalString_helper(Number9Large number) {
        if (number == null) {
            return "0";
        }

        // Convert the linked list into a standard array or list to read from MSB to LSB
        ArrayList<Boolean> bits = new java.util.ArrayList<>();
        Number9Large iter = number;
        while (iter != null) {
            bits.add(iter.bit);
            iter = iter.nextBits;
        }

        String decimalStr = "0";

        // Double-and-Add from Most Significant Bit to Least Significant Bit
        for (int i = bits.size() - 1; i >= 0; i--) {
            decimalStr = doubleDecimalString(decimalStr);
            if (bits.get(i)) {
                decimalStr = addOneToDecimalString(decimalStr);
            }
        }

        return decimalStr;
    }

    // Helper to double a string representation of a decimal number
    private static String doubleDecimalString(String s) {
        StringBuilder sb = new StringBuilder();
        int carry = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            int digit = (s.charAt(i) - '0') * 2 + carry;
            sb.append(digit % 10);
            carry = digit / 10;
        }
        if (carry > 0) {
            sb.append(carry);
        }
        return sb.reverse().toString();
    }

    // Helper to add 1 to a string representation of a decimal number
    private static String addOneToDecimalString(String s) {
        StringBuilder sb = new StringBuilder();
        int carry = 1;
        for (int i = s.length() - 1; i >= 0; i--) {
            int digit = (s.charAt(i) - '0') + carry;
            sb.append(digit % 10);
            carry = digit / 10;
        }
        if (carry > 0) {
            sb.append(carry);
        }
        return sb.reverse().toString();
    }

}
