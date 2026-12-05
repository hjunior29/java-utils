package io.github.hjunior29.utils;

public class MedianIntsTest {
  public static void main(String[] args) {
    testOddNumberOfElements();
    testEvenNumberOfElements();
    testSingleElement();
    testAlreadySorted();
    testReverseSorted();
    testDuplicates();
    testNegativeValues();
    testEmptyArrayNull();
    testEmptyArrayEmpty();
    System.out.println("All MedianIntsTest cases passed successfully.");
  }

  private static void testOddNumberOfElements() {
    int[] input = {5, 1, 3};
    double result = MedianInts.medianInts(input);
    if (result != 3.0) {
      throw new AssertionError("Expected median to be 3.0, but got " + result);
    }
  }

  private static void testEvenNumberOfElements() {
    int[] input = {4, 1, 3, 2};
    double result = MedianInts.medianInts(input);
    if (result != 2.5) {
      throw new AssertionError("Expected median to be 2.5, but got " + result);
    }
  }

  private static void testSingleElement() {
    int[] input = {42};
    double result = MedianInts.medianInts(input);
    if (result != 42.0) {
      throw new AssertionError("Expected median to be 42.0, but got " + result);
    }
  }

  private static void testAlreadySorted() {
    int[] input = {10, 20, 30, 40, 50};
    double result = MedianInts.medianInts(input);
    if (result != 30.0) {
      throw new AssertionError("Expected median to be 30.0, but got " + result);
    }
  }

  private static void testReverseSorted() {
    int[] input = {50, 40, 30, 20, 10};
    double result = MedianInts.medianInts(input);
    if (result != 30.0) {
      throw new AssertionError("Expected median to be 30.0, but got " + result);
    }
  }

  private static void testDuplicates() {
    int[] input = {2, 2, 8, 8};
    double result = MedianInts.medianInts(input);
    if (result != 5.0) {
      throw new AssertionError("Expected median to be 5.0, but got " + result);
    }
  }

  private static void testNegativeValues() {
    int[] input = {-5, -1, -3};
    double result = MedianInts.medianInts(input);
    if (result != -3.0) {
      throw new AssertionError("Expected median to be -3.0, but got " + result);
    }
  }

  private static void testEmptyArrayNull() {
    boolean thrown = false;
    try {
      MedianInts.medianInts(null);
    } catch (IllegalArgumentException e) {
      thrown = true;
    }
    if (!thrown) {
      throw new AssertionError("Expected IllegalArgumentException for null input.");
    }
  }

  private static void testEmptyArrayEmpty() {
    boolean thrown = false;
    try {
      MedianInts.medianInts(new int[0]);
    } catch (IllegalArgumentException e) {
      thrown = true;
    }
    if (!thrown) {
      throw new AssertionError("Expected IllegalArgumentException for empty array input.");
    }
  }
}
