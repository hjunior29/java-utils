package io.github.hjunior29.utils;

import java.util.HashMap;
import java.util.Map;

public final class FrequenciesInts {
  private FrequenciesInts() {}

  public static Map<Integer, Integer> frequenciesInts(int[] values) {
    if (values == null) {
      throw new IllegalArgumentException("Values array cannot be null.");
    }
    Map<Integer, Integer> frequencies = new HashMap<>();
    for (int value : values) {
      frequencies.put(value, frequencies.getOrDefault(value, 0) + 1);
    }
    return frequencies;
  }
}
