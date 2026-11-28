package io.github.hjunior29.utils;

public class IsPrimeTest {

  public static void main(String[] args) {
    testNegativeNumbers();
    testZeroAndOne();
    testSmallPrimes();
    testSmallComposites();
    testLargerNumbers();
    System.out.println("All IsPrimeTest tests passed successfully.");
  }

  private static void testNegativeNumbers() {
    if (IsPrime.isPrime(-1)) {
      throw new AssertionError("Expected -1 not to be prime");
    }
    if (IsPrime.isPrime(-7)) {
      throw new AssertionError("Expected -7 not to be prime");
    }
  }

  private static void testZeroAndOne() {
    if (IsPrime.isPrime(0)) {
      throw new AssertionError("Expected 0 not to be prime");
    }
    if (IsPrime.isPrime(1)) {
      throw new AssertionError("Expected 1 not to be prime");
    }
  }

  private static void testSmallPrimes() {
    if (!IsPrime.isPrime(2)) {
      throw new AssertionError("Expected 2 to be prime");
    }
    if (!IsPrime.isPrime(3)) {
      throw new AssertionError("Expected 3 to be prime");
    }
    if (!IsPrime.isPrime(5)) {
      throw new AssertionError("Expected 5 to be prime");
    }
    if (!IsPrime.isPrime(7)) {
      throw new AssertionError("Expected 7 to be prime");
    }
  }

  private static void testSmallComposites() {
    if (IsPrime.isPrime(4)) {
      throw new AssertionError("Expected 4 not to be prime");
    }
    if (IsPrime.isPrime(6)) {
      throw new AssertionError("Expected 6 not to be prime");
    }
    if (IsPrime.isPrime(8)) {
      throw new AssertionError("Expected 8 not to be prime");
    }
    if (IsPrime.isPrime(9)) {
      throw new AssertionError("Expected 9 not to be prime");
    }
  }

  private static void testLargerNumbers() {
    if (!IsPrime.isPrime(97)) {
      throw new AssertionError("Expected 97 to be prime");
    }
    if (IsPrime.isPrime(100)) {
      throw new AssertionError("Expected 100 not to be prime");
    }
    if (!IsPrime.isPrime(101)) {
      throw new AssertionError("Expected 101 to be prime");
    }
  }
}
