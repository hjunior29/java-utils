package io.github.hjunior29.utils;

import java.util.Arrays;

public class TakeIntsTest {
  public static void main(String[] args) {
    testTakeNormal();
    testTakeZero();
    testTakeMoreThanLength();
    testTakeEmpty();
    testNegativeNThrows();
    testNullInputThrows();
    System.out.println("All TakeIntsTest tests passed successfully.");
  }

  private static void testTakeNormal() {
    int[] input = {10, 20, 30, 40, 50};
    int[] result = TakeInts.takeInts(input, 3);
    int[] expected = {10, 20, 30};
    if (!Arrays.equals(result, expected)) {
      throw new AssertionError("Expected [10, 20, 30] but got " + Arrays.toString(result));
    }
    if (input[0] != 10 || input[1] != 20 || input[2] != 30 || input[3] != 40 || input[4] != 50) {
      throw new AssertionError("Input array was mutated");
    }
  }

  private static void testTakeZero() {
    int[] input = {1, 2, 3};
    int[] result = TakeInts.takeInts(input, 0);
    int[] expected = {};
    if (!Arrays.equals(result, expected)) {
      throw new AssertionError("Expected empty array but got " + Arrays.toString(result));
    }
  }

  private static void testTakeMoreThanLength() {
    int[] input = {5, 6};
    int[] result = TakeInts.takeInts(input, 5);
    int[] expected = {5, 6};
    if (!Arrays.equals(result, expected)) {
      throw new AssertionError("Expected [5, 6] but got " + Arrays.toString(result));
    }
  }

  private static void testTakeEmpty() {
    int[] input = {};
    int[] result = TakeInts.takeInts(input, 2);
    int[] expected = {};
    if (!Arrays.equals(result, expected)) {
      throw new AssertionError("Expected empty array but got " + Arrays.toString(result));
    }
  }

  private static void testNegativeNThrows() {
    int[] input = {1, 2, 3};
    boolean thrown = false;
    try {
      TakeInts.takeInts(input, -1);
    } catch (IllegalArgumentException e) {
      thrown = true;
    }
    if (!thrown) {
      throw new AssertionError("Expected IllegalArgumentException for negative N");
    }
  }

  private static void testNullInputThrows() {
    boolean thrown = false;
    try {
      TakeInts.takeInts(null, 2);
    } catch (IllegalArgumentException e) {
      thrown = true;
    }
    if (!thrown) {
      throw new AssertionError("Expected IllegalArgumentException for null input");
    }
  }
}
