package io.github.hjunior29.utils;

public final class ToSnakeCaseTest {
  public static void main(String[] args) {
    testCamelCase();
    testPascalCase();
    testAcronyms();
    testDigits();
    testEmptyAndNull();
    System.out.println("All tests passed successfully.");
  }

  private static void testCamelCase() {
    String result = ToSnakeCase.toSnakeCase("fooBarBaz");
    if (!"foo_bar_baz".equals(result)) {
      throw new AssertionError("Expected foo_bar_baz, got " + result);
    }
  }

  private static void testPascalCase() {
    String result = ToSnakeCase.toSnakeCase("FooBarBaz");
    if (!"foo_bar_baz".equals(result)) {
      throw new AssertionError("Expected foo_bar_baz, got " + result);
    }
  }

  private static void testAcronyms() {
    String result = ToSnakeCase.toSnakeCase("XMLParser");
    if (!"xml_parser".equals(result)) {
      throw new AssertionError("Expected xml_parser, got " + result);
    }
    String result2 = ToSnakeCase.toSnakeCase("getHTTPResponse");
    if (!"get_http_response".equals(result2)) {
      throw new AssertionError("Expected get_http_response, got " + result2);
    }
  }

  private static void testDigits() {
    String result = ToSnakeCase.toSnakeCase("version2Update");
    if (!"version_2_update".equals(result)) {
      throw new AssertionError("Expected version_2_update, got " + result);
    }
  }

  private static void testEmptyAndNull() {
    String result = ToSnakeCase.toSnakeCase("");
    if (!"".equals(result)) {
      throw new AssertionError("Expected empty string, got " + result);
    }
    boolean caught = false;
    try {
      ToSnakeCase.toSnakeCase(null);
    } catch (IllegalArgumentException e) {
      caught = true;
    }
    if (!caught) {
      throw new AssertionError("Expected IllegalArgumentException for null input");
    }
  }
}
