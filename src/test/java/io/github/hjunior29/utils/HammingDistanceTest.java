package io.github.hjunior29.utils;

public class HammingDistanceTest {
  public static void main(String[] args) {
    testEqualStrings();
    testDifferentStrings();
    testEmptyStrings();
    testUnicodeStrings();
    testUnequalLengthThrows();
    testNullThrows();
    System.out.println("All HammingDistance tests passed successfully.");
  }

  private static void testEqualStrings() {
    int result = HammingDistance.hammingDistance("abc", "abc");
    if (result != 0) {
      throw new AssertionError("Expected 0 for identical strings, got " + result);
    }
  }

  private static void testDifferentStrings() {
    int result = HammingDistance.hammingDistance("karolin", "kathrin");
    if (result != 3) {
      throw new AssertionError("Expected 3 differences, got " + result);
    }
  }

  private static void testEmptyStrings() {
    int result = HammingDistance.hammingDistance("", "");
    if (result != 0) {
      throw new AssertionError("Expected 0 for empty strings, got " + result);
    }
  }

  private static void testUnicodeStrings() {
    int result = HammingDistance.hammingDistance("h\uD83D\uDE00llo", "h\uD83D\uDE42llo");
    if (result != 1) {
      throw new AssertionError("Expected 1 difference for emoji code points, got " + result);
    }
  }

  private static void testUnequalLengthThrows() {
    boolean threw = false;
    try {
      HammingDistance.hammingDistance("abc", "abcd");
    } catch (IllegalArgumentException e) {
      threw = true;
    }
    if (!threw) {
      throw new AssertionError("Expected IllegalArgumentException for unequal lengths");
    }
  }

  private static void testNullThrows() {
    boolean threw = false;
    try {
      HammingDistance.hammingDistance(null, "abc");
    } catch (IllegalArgumentException e) {
      threw = true;
    }
    if (!threw) {
      throw new AssertionError("Expected IllegalArgumentException for null argument");
    }
  }
}
