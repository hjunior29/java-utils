package io.github.hjunior29.utils;

public final class Factorial {

  private Factorial() {
    // Prevent instantiation
  }

  public static long factorial(int n) {
    if (n < 0 || n > 12) {
      throw new IllegalArgumentException("Input must be between 0 and 12 inclusive.");
    }
    long result = 1;
    for (int i = 2; i <= n; i++) {
      result *= i;
    }
    return result;
  }
}
