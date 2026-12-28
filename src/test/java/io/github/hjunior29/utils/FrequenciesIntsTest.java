package io.github.hjunior29.utils;

import java.util.Map;

public final class FrequenciesIntsTest {
  private FrequenciesIntsTest() {}

  public static void main(String[] args) {
    testEmptyArray();
    testSingleElement();
    testMultipleElementsWithDuplicates();
    testNullArray();
    System.out.println("All tests passed successfully.");
  }

  private static void testEmptyArray() {
    int[] input = new int[] {};
    Map<Integer, Integer> result = FrequenciesInts.frequenciesInts(input);
    if (result == null || !result.isEmpty()) {
      throw new AssertionError("Test empty array failed.");
    }
  }

  private static void testSingleElement() {
    int[] input = new int[] {42};
    Map<Integer, Integer> result = FrequenciesInts.frequenciesInts(input);
    if (result == null || result.size() != 1 || result.get(42) == null || result.get(42) != 1) {
      throw new AssertionError("Test single element failed.");
    }
  }

  private static void testMultipleElementsWithDuplicates() {
    int[] input = new int[] {1, 2, 2, 3, 3, 3, 1};
    Map<Integer, Integer> result = FrequenciesInts.frequenciesInts(input);
    if (result == null || result.size() != 3) {
      throw new AssertionError("Test multiple elements size failed.");
    }
    if (result.get(1) != 2 || result.get(2) != 2 || result.get(3) != 3) {
      throw new AssertionError("Test multiple elements frequency counts failed.");
    }
  }

  private static void testNullArray() {
    boolean exceptionThrown = false;
    try {
      FrequenciesInts.frequenciesInts(null);
    } catch (IllegalArgumentException e) {
      exceptionThrown = true;
    }
    if (!exceptionThrown) {
      throw new AssertionError("Test null array expected IllegalArgumentException.");
    }
  }
}
