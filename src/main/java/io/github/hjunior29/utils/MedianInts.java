package io.github.hjunior29.utils;

import java.util.Arrays;

public final class MedianInts {
  private MedianInts() {}

  public static double medianInts(int[] values) {
    if (values == null || values.length == 0) {
      throw new IllegalArgumentException("Input array cannot be null or empty.");
    }
    int[] sorted = Arrays.copyOf(values, values.length);
    Arrays.sort(sorted);
    int middle = sorted.length / 2;
    if (sorted.length % 2 == 0) {
      return (sorted[middle - 1] + (double) sorted[middle]) / 2.0;
    } else {
      return (double) sorted[middle];
    }
  }
}
