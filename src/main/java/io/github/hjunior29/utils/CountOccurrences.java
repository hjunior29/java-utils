package io.github.hjunior29.utils;

public final class CountOccurrences {
  private CountOccurrences() {}

  public static int countOccurrences(String text, String needle) {
    if (text == null || needle == null) {
      throw new IllegalArgumentException("Text and needle must not be null");
    }
    if (needle.isEmpty()) {
      return 0;
    }
    int count = 0;
    int index = 0;
    while (true) {
      int found = text.indexOf(needle, index);
      if (found == -1) {
        break;
      }
      count++;
      index = found + needle.length();
    }
    return count;
  }
}
