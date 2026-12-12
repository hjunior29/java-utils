package io.github.hjunior29.utils;

public final class IsAscii {
  private IsAscii() {}

  public static boolean isAscii(String value) {
    if (value == null) {
      throw new IllegalArgumentException("Value cannot be null");
    }
    int length = value.length();
    for (int i = 0; i < length; i++) {
      char c = value.charAt(i);
      if (c > 127) {
        return false;
      }
    }
    return true;
  }
}
