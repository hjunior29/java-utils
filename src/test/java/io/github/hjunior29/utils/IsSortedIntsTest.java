package io.github.hjunior29.utils;

public class IsSortedIntsTest {

  public static void main(String[] args) {
    testNullSequence();
    testEmptySequence();
    testSingleElementSequence();
    testSortedSequences();
    testUnsortedSequences();
    System.out.println("All IsSortedInts tests passed successfully.");
  }

  private static void testNullSequence() {
    boolean threw = false;
    try {
      IsSortedInts.isSortedInts(null);
    } catch (IllegalArgumentException e) {
      threw = true;
    }
    if (!threw) {
      throw new AssertionError("Expected IllegalArgumentException for null sequence.");
    }
  }

  private static void testEmptySequence() {
    boolean result = IsSortedInts.isSortedInts(new int[] {});
    if (!result) {
      throw new AssertionError("Empty sequence should be considered sorted.");
    }
  }

  private static void testSingleElementSequence() {
    boolean result = IsSortedInts.isSortedInts(new int[] {42});
    if (!result) {
      throw new AssertionError("Single-element sequence should be considered sorted.");
    }
  }

  private static void testSortedSequences() {
    if (!IsSortedInts.isSortedInts(new int[] {1, 2, 3, 4, 5})) {
      throw new AssertionError("Strictly increasing sequence should be sorted.");
    }

    if (!IsSortedInts.isSortedInts(new int[] {1, 2, 2, 3, 3})) {
      throw new AssertionError("Nondecreasing sequence with duplicates should be sorted.");
    }

    if (!IsSortedInts.isSortedInts(new int[] {5, 5, 5, 5})) {
      throw new AssertionError("Constant sequence should be sorted.");
    }
  }

  private static void testUnsortedSequences() {
    if (IsSortedInts.isSortedInts(new int[] {1, 3, 2, 4})) {
      throw new AssertionError("Sequence with a dip should not be sorted.");
    }

    if (IsSortedInts.isSortedInts(new int[] {5, 4, 3, 2, 1})) {
      throw new AssertionError("Strictly decreasing sequence should not be sorted.");
    }
  }
}
