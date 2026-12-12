package io.github.hjunior29.utils;

public class IsAsciiTest {
  public static void main(String[] args) {
    testEmptyString();
    testPureAscii();
    testNonAscii();
    testNullInput();
    System.out.println("All IsAscii tests passed successfully.");
  }

  private static void testEmptyString() {
    boolean result = IsAscii.isAscii("");
    if (!result) {
      throw new AssertionError("Empty string should be considered ASCII");
    }
  }

  private static void testPureAscii() {
    boolean result = IsAscii.isAscii("Hello, World! 123");
    if (!result) {
      throw new AssertionError("Standard ASCII string should return true");
    }
  }

  private static void testNonAscii() {
    boolean result = IsAscii.isAscii("Hello, Éspagne!");
    if (result) {
      throw new AssertionError("String with non-ASCII characters should return false");
    }
  }

  private static void testNullInput() {
    boolean caught = false;
    try {
      IsAscii.isAscii(null);
    } catch (IllegalArgumentException e) {
      caught = true;
    }
    if (!caught) {
      throw new AssertionError("Null input should throw IllegalArgumentException");
    }
  }
}
