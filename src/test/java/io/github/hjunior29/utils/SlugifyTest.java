package io.github.hjunior29.utils;

public class SlugifyTest {
  public static void main(String[] args) {
    testNullInput();
    testEmptyAndBlank();
    testBasicConversion();
    testSpecialCharacters();
    testNumericAndMixed();
    System.out.println("All Slugify tests passed successfully.");
  }

  private static void testNullInput() {
    boolean caught = false;
    try {
      Slugify.slugify(null);
    } catch (IllegalArgumentException e) {
      caught = true;
    }
    if (!caught) {
      throw new AssertionError("Expected IllegalArgumentException for null input");
    }
  }

  private static void testEmptyAndBlank() {
    if (!Slugify.slugify("").equals("")) {
      throw new AssertionError("Failed empty string test");
    }
    if (!Slugify.slugify("   ").equals("")) {
      throw new AssertionError("Failed blank string test");
    }
  }

  private static void testBasicConversion() {
    String result = Slugify.slugify("Hello World!");
    if (!result.equals("hello-world")) {
      throw new AssertionError("Failed basic conversion, got: " + result);
    }
  }

  private static void testSpecialCharacters() {
    String result = Slugify.slugify("---Java 17 & Slugify!___");
    if (!result.equals("java-17-slugify")) {
      throw new AssertionError("Failed special characters test, got: " + result);
    }
  }

  private static void testNumericAndMixed() {
    String result = Slugify.slugify("Version 2.0 Release Candidate");
    if (!result.equals("version-2-0-release-candidate")) {
      throw new AssertionError("Failed numeric and mixed test, got: " + result);
    }
  }
}
