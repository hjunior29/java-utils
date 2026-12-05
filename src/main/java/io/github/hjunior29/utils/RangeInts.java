package io.github.hjunior29.utils;

import java.util.ArrayList;
import java.util.List;

public final class RangeInts {
  private RangeInts() {}

  public static List<Integer> rangeInts(int start, int end, int step) {
    if (step <= 0) {
      throw new IllegalArgumentException("Step must be positive");
    }
    List<Integer> result = new ArrayList<>();
    if (start < end) {
      int current = start;
      while (current < end) {
        result.add(current);
        current += step;
      }
    }
    return result;
  }
}
