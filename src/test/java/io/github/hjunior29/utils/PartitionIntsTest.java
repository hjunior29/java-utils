package io.github.hjunior29.utils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PartitionIntsTest {
  public static void main(String[] args) {
    testNullInput();
    testEmptyInput();
    testAllEvens();
    testAllOdds();
    testMixedPartition();
    testNegativeNumbers();
    System.out.println("All PartitionInts tests passed successfully.");
  }

  private static void testNullInput() {
    boolean thrown = false;
    try {
      PartitionInts.partitionInts(null);
    } catch (IllegalArgumentException e) {
      thrown = true;
    }
    if (!thrown) {
      throw new AssertionError("Expected IllegalArgumentException for null input");
    }
  }

  private static void testEmptyInput() {
    List<Integer> input = Collections.emptyList();
    List<List<Integer>> result = PartitionInts.partitionInts(input);
    if (result.size() != 2) {
      throw new AssertionError("Expected result to contain two lists");
    }
    if (!result.get(0).isEmpty()) {
      throw new AssertionError("Expected even list to be empty");
    }
    if (!result.get(1).isEmpty()) {
      throw new AssertionError("Expected odd list to be empty");
    }
  }

  private static void testAllEvens() {
    List<Integer> input = Arrays.asList(2, 4, 6, 8);
    List<List<Integer>> result = PartitionInts.partitionInts(input);
    List<Integer> evens = result.get(0);
    List<Integer> odds = result.get(1);
    if (!evens.equals(Arrays.asList(2, 4, 6, 8))) {
      throw new AssertionError("Even list mismatch: " + evens);
    }
    if (!odds.isEmpty()) {
      throw new AssertionError("Odd list should be empty: " + odds);
    }
  }

  private static void testAllOdds() {
    List<Integer> input = Arrays.asList(1, 3, 5, 7);
    List<List<Integer>> result = PartitionInts.partitionInts(input);
    List<Integer> evens = result.get(0);
    List<Integer> odds = result.get(1);
    if (!evens.isEmpty()) {
      throw new AssertionError("Even list should be empty: " + evens);
    }
    if (!odds.equals(Arrays.asList(1, 3, 5, 7))) {
      throw new AssertionError("Odd list mismatch: " + odds);
    }
  }

  private static void testMixedPartition() {
    List<Integer> input = Arrays.asList(1, 2, 3, 4, 5, 6);
    List<List<Integer>> result = PartitionInts.partitionInts(input);
    List<Integer> evens = result.get(0);
    List<Integer> odds = result.get(1);
    if (!evens.equals(Arrays.asList(2, 4, 6))) {
      throw new AssertionError("Even list mismatch: " + evens);
    }
    if (!odds.equals(Arrays.asList(1, 3, 5))) {
      throw new AssertionError("Odd list mismatch: " + odds);
    }
  }

  private static void testNegativeNumbers() {
    List<Integer> input = Arrays.asList(-3, -2, -1, 0, 1, 2);
    List<List<Integer>> result = PartitionInts.partitionInts(input);
    List<Integer> evens = result.get(0);
    List<Integer> odds = result.get(1);
    if (!evens.equals(Arrays.asList(-2, 0, 2))) {
      throw new AssertionError("Even list mismatch for negatives: " + evens);
    }
    if (!odds.equals(Arrays.asList(-3, -1, 1))) {
      throw new AssertionError("Odd list mismatch for negatives: " + odds);
    }
  }
}
