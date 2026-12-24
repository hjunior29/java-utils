package io.github.hjunior29.utils;

public class CountOccurrencesTest {
  public static void main(String[] args) {
    testNormalOccurrences();
    testEmptyNeedle();
    testEmptyText();
    testOverlapHandling();
    testNullArguments();
    System.out.println("All CountOccurrences tests passed successfully.");
  }

  private static void testNormalOccurrences() {
    int result = CountOccurrences.countOccurrences("banana", "ana");
    if (result != 1) {
      throw new AssertionError("Expected 1 occurrence, got " + result);
    }
    int result2 = CountOccurrences.countOccurrences("hello world", "l");
    if (result2 != 3) {
      throw new AssertionError("Expected 3 occurrences, got " + result2);
    }
  }

  private static void testEmptyNeedle() {
    int result = CountOccurrences.countOccurrences("hello", "");
    if (result != 0) {
      throw new AssertionError("Expected 0 occurrences for empty needle, got " + result);
    }
  }

  private static void testEmptyText() {
    int result = CountOccurrences.countOccurrences("", "a");
    if (result != 0) {
      throw new AssertionError("Expected 0 occurrences for empty text, got " + result);
    }
  }

  private static void testOverlapHandling() {
    int result = CountOccurrences.countOccurrences("aaaa", "aa");
    if (result != 2) {
      throw new AssertionError("Expected 2 non-overlapping occurrences, got " + result);
    }
  }

  private static void testNullArguments() {
    boolean caught = false;
    try {
      CountOccurrences.countOccurrences(null, "test");
    } catch (IllegalArgumentException e) {
      caught = true;
    }
    if (!caught) {
      throw new AssertionError("Expected IllegalArgumentException for null text");
    }
  }
}
