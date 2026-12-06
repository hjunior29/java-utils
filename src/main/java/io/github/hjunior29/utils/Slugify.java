package io.github.hjunior29.utils;

public final class Slugify {
  private Slugify() {}

  public static String slugify(String input) {
    if (input == null) {
      throw new IllegalArgumentException("Input cannot be null");
    }
    StringBuilder result = new StringBuilder();
    boolean lastWasHyphen = true;
    for (int i = 0; i < input.length(); i++) {
      char c = input.charAt(i);
      if (c >= 'A' && c <= 'Z') {
        c = (char) (c + 32);
      }
      if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
        result.append(c);
        lastWasHyphen = false;
      } else {
        if (!lastWasHyphen) {
          result.append('-');
          lastWasHyphen = true;
        }
      }
    }
    int length = result.length();
    if (length > 0 && result.charAt(length - 1) == '-') {
      result.setLength(length - 1);
    }
    return result.toString();
  }
}
