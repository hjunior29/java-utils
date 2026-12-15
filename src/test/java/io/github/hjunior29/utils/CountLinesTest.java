package io.github.hjunior29.utils;

public class CountLinesTest {
  public static void main(String[] args) {
    testEmptyString();
    testSingleLineNoNewline();
    testSingleLineWithNewline();
    testMultipleLines();
    testTrailingNewline();
    testOnlyNewlines();
    testNullInput();
    System.out.println("All tests passed successfully.");
  }

  private static void testEmptyString() {
    int result = CountLines.countLines("");
    if (result != 0) {
      throw new AssertionError("Expected 0 for empty string, but got " + result);
    }
  }

  private static void testSingleLineNoNewline() {
    int result = CountLines.countLines("Hello");
    if (result != 1) {
      throw new AssertionError("Expected 1 for single line without newline, but got " + result);
    }
  }

  private static void testSingleLineWithNewline() {
    int result = CountLines.countLines("Hello\n");
    if (result != 1) {
      throw new AssertionError(
          "Expected 1 for single line with trailing newline, but got " + result);
    }
  }

  private static void testMultipleLines() {
    int result = CountLines.countLines("First\nSecond\nThird");
    if (result != 3) {
      throw new AssertionError("Expected 3 for multiple lines, but got " + result);
    }
  }

  private static void testTrailingNewline() {
    int result = CountLines.countLines("First\nSecond\n");
    if (result != 2) {
      throw new AssertionError("Expected 2 for lines with trailing newline, but got " + result);
    }
  }

  private static void testOnlyNewlines() {
    int result = CountLines.countLines("\n\n");
    if (result != 2) {
      throw new AssertionError("Expected 2 for newline-only text, but got " + result);
    }
  }

  private static void testNullInput() {
    boolean caught = false;
    try {
      CountLines.countLines(null);
    } catch (IllegalArgumentException e) {
      caught = true;
    }
    if (!caught) {
      throw new AssertionError("Expected IllegalArgumentException for null input");
    }
  }
}
