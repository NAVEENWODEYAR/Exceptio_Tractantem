package com.gowri.errors;

/**
 * @author NaveenWodeyar
 * @date 11-Dec-2026 3:05:17 pm
 */

public class FactorialStackOverflowDemo {

    /**
     * Intentionally flawed recursive factorial method.
     * It has no base case to stop recursion, so `n` decreases past 0
     * (wrapping around after Integer.MIN_VALUE) and pushes frames endlessly
     * until the JVM throws a `StackOverflowError`.
     */
    public static long factorialBroken(int n) {
        return n * factorialBroken(n - 1);
    }

    /**
     * Safe recursive factorial method with input validation and a base case.
     * Stops recursing when `n <= 1` and unwinds the call stack cleanly.
     */
    public static long factorialFixed(int n) {
        // Reject negative numbers because factorial is undefined for n < 0
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers: " + n);
        }

        // Base case: terminates recursion and starts returning values back up
        if (n <= 1) {
            return 1L;
        }

        // Recursive step: moves closer to the base case (`n - 1`)
        return n * factorialFixed(n - 1);
    }

    public static void main(String[] args) {
        // 1. Demonstrate StackOverflowError
        try {
            System.out.println("Calculating broken factorial...");
            long result = factorialBroken(5);
            System.out.println("Result: " + result);
        } catch (StackOverflowError e) {
            // StackOverflowError extends VirtualMachineError (not Exception),
            // though catching it here lets the program print a clean message.
            System.out.println("Caught StackOverflowError: call stack limit exceeded.");
        }

        // 2. Demonstrate the fixed version
        long safeResult = factorialFixed(5);
        System.out.println("Safe factorial of 5 = " + safeResult);
    }
}