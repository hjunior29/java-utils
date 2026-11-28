package io.github.hjunior29.utils;

public final class IsPrime {

  private IsPrime() {
    throw new UnsupportedOperationException("Utility class");
  }

  public static boolean isPrime(int n) {
    if (n < 2) {
      return false;
    }
    if (n == 2) {
      return true;
    }
    if (n % 2 == 0) {
      return false;
    }
    int limit = (int) Math.sqrt(n);
    for (int i = 3; i <= limit; i += 2) {
      if (n % i == 0) {
        return false;
      }
    }
    return true;
  }
}
