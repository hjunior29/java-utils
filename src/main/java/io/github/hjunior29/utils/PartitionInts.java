package io.github.hjunior29.utils;

import java.util.ArrayList;
import java.util.List;

public final class PartitionInts {
  private PartitionInts() {}

  public static List<List<Integer>> partitionInts(List<Integer> input) {
    if (input == null) {
      throw new IllegalArgumentException("Input list cannot be null");
    }
    List<Integer> evens = new ArrayList<>();
    List<Integer> odds = new ArrayList<>();
    for (Integer number : input) {
      if (number == null) {
        throw new IllegalArgumentException("Input list cannot contain null elements");
      }
      if (number % 2 == 0) {
        evens.add(number);
      } else {
        odds.add(number);
      }
    }
    List<List<Integer>> result = new ArrayList<>();
    result.add(evens);
    result.add(odds);
    return result;
  }
}
