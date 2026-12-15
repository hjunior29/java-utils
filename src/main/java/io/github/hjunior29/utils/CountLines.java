package io.github.hjunior29.utils;

public final class CountLines {
  private CountLines() {}

  public static int countLines(String text) {
    if (text == null) {
      throw new IllegalArgumentException("Text cannot be null");
    }
    if (text.isEmpty()) {
      return 0;
    }
    int lines = 1;
    for (int i = 0; i < text.length(); i++) {
      if (text.charAt(i) == '\n') {
        lines++;
      }
    }
    if (text.charAt(text.length() - 1) == '\n') {
      lines--;
    }
    return lines;
  }
}
