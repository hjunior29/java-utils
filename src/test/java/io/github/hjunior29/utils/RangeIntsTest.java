package io.github.hjunior29.utils;

import java.util.List;

public class RangeIntsTest {
  public static void main(String[] args) {
    testNormalRange();
    testEmptyRange();
    testInvalidStep();
    System.out.println("All tests passed successfully.");
  }

  private static void testNormalRange() {
    List<Integer> result = RangeInts.rangeInts(1, 10, 2);
    if (result.size() != 5) {
      throw new AssertionError("Unexpected size");
    }
    if (result.get(0) != 1
        || result.get(1) != 3
        || result.get(2) != 5
        || result.get(3) != 7
        || result.get(4) != 9) {
      throw new AssertionError("Unexpected values in range");
    }
  }

  private static void testEmptyRange() {
    List<Integer> result = RangeInts.rangeInts(5, 5, 1);
    if (!result.isEmpty()) {
      throw new AssertionError("Range should be empty when start equals end");
    }
    List<Integer> resultReversed = RangeInts.rangeInts(10, 1, 2);
    if (!resultReversed.isEmpty()) {
      throw new AssertionError("Range should be empty when start is greater than end");
    }
  }

  private static void testInvalidStep() {
    boolean thrown = false;
    try {
      RangeInts.rangeInts(1, 10, 0);
    } catch (IllegalArgumentException e) {
      thrown = true;
    }
    if (!thrown) {
      throw new AssertionError("Expected IllegalArgumentException for zero step");
    }
    thrown = false;
    try {
      RangeInts.rangeInts(1, 10, -5);
    } catch (IllegalArgumentException e) {
      thrown = true;
    }
    if (!thrown) {
      throw new AssertionError("Expected IllegalArgumentException for negative step");
    }
  }
}
