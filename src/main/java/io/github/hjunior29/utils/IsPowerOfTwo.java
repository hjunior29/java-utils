package io.github.hjunior29.utils;

public final class IsPowerOfTwo {
  private IsPowerOfTwo() {}

  public static boolean isPowerOfTwo(int n) {
    if (n <= 0) {
      return false;
    }
    return (n & (n - 1)) == 0;
  }
}
