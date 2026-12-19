package io.github.hjunior29.utils;

public final class IsPalindrome {
  private IsPalindrome() {}

  public static boolean isPalindrome(String input) {
    if (input == null) {
      throw new IllegalArgumentException("Input string cannot be null.");
    }
    int length = input.codePointCount(0, input.length());
    if (length <= 1) {
      return true;
    }
    int left = 0;
    int right = length - 1;
    while (left < right) {
      int leftCodePoint = input.codePointAt(input.offsetByCodePoints(0, left));
      int rightCodePoint = input.codePointAt(input.offsetByCodePoints(0, right));
      if (leftCodePoint != rightCodePoint) {
        return false;
      }
      left++;
      right--;
    }
    return true;
  }
}
