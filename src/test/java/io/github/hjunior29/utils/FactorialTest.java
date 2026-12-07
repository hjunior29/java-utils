package io.github.hjunior29.utils;

public class FactorialTest {

  public static void main(String[] args) {
    testFactorialValid();
    testFactorialInvalid();
    System.out.println("All FactorialTest tests passed successfully.");
  }

  private static void testFactorialValid() {
    if (Factorial.factorial(0) != 1L) {
      throw new AssertionError("Factorial of 0 should be 1");
    }
    if (Factorial.factorial(1) != 1L) {
      throw new AssertionError("Factorial of 1 should be 1");
    }
    if (Factorial.factorial(2) != 2L) {
      throw new AssertionError("Factorial of 2 should be 2");
    }
    if (Factorial.factorial(5) != 120L) {
      throw new AssertionError("Factorial of 5 should be 120");
    }
    if (Factorial.factorial(12) != 479001600L) {
      throw new AssertionError("Factorial of 12 should be 479001600");
    }
  }

  private static void testFactorialInvalid() {
    boolean caughtNegative = false;
    try {
      Factorial.factorial(-1);
    } catch (IllegalArgumentException e) {
      caughtNegative = true;
    }
    if (!caughtNegative) {
      throw new AssertionError("Expected IllegalArgumentException for input -1");
    }

    boolean caughtTooLarge = false;
    try {
      Factorial.factorial(13);
    } catch (IllegalArgumentException e) {
      caughtTooLarge = true;
    }
    if (!caughtTooLarge) {
      throw new AssertionError("Expected IllegalArgumentException for input 13");
    }
  }
}
