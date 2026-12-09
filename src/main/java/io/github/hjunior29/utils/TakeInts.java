package io.github.hjunior29.utils;

public final class TakeInts {
  private TakeInts() {}

  public static int[] takeInts(int[] input, int n) {
    if (input == null) {
      throw new IllegalArgumentException("Input array cannot be null");
    }
    if (n < 0) {
      throw new IllegalArgumentException("N cannot be negative");
    }
    int limit = Math.min(n, input.length);
    int[] result = new int[limit];
    for (int i = 0; i < limit; i++) {
      result[i] = input[i];
    }
    return result;
  }
}
