package io.github.hjunior29.utils;

public final class ToSnakeCase {
  private ToSnakeCase() {}

  public static String toSnakeCase(String input) {
    if (input == null) {
      throw new IllegalArgumentException("Input cannot be null");
    }
    StringBuilder result = new StringBuilder();
    boolean lastWasLower = false;
    boolean lastWasUpper = false;
    boolean lastWasDigit = false;
    for (int i = 0; i < input.length(); i++) {
      char c = input.charAt(i);
      if (c == '_') {
        result.append('_');
        lastWasLower = false;
        lastWasUpper = false;
        lastWasDigit = false;
        continue;
      }
      if (Character.isUpperCase(c)) {
        if (lastWasLower || lastWasDigit) {
          result.append('_');
        } else if (lastWasUpper
            && i + 1 < input.length()
            && Character.isLowerCase(input.charAt(i + 1))) {
          result.append('_');
        }
        result.append(Character.toLowerCase(c));
        lastWasLower = false;
        lastWasUpper = true;
        lastWasDigit = false;
      } else if (Character.isDigit(c)) {
        if (lastWasLower || lastWasUpper) {
          result.append('_');
        }
        result.append(c);
        lastWasLower = false;
        lastWasUpper = false;
        lastWasDigit = true;
      } else {
        result.append(c);
        lastWasLower = true;
        lastWasUpper = false;
        lastWasDigit = false;
      }
    }
    return result.toString();
  }
}
