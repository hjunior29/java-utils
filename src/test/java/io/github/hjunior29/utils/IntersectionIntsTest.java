package io.github.hjunior29.utils;

import java.util.Arrays;

public class IntersectionIntsTest {
  public static void main(String[] args) {
    testNormalIntersection();
    testEmptyInputs();
    testNoIntersection();
    testDuplicates();
    System.out.println("All IntersectionInts tests passed successfully.");
  }

  private static void testNormalIntersection() {
    int[] first = {1, 2, 3, 4, 5};
    int[] second = {3, 1, 6, 5, 8};
    int[] expected = {1, 3, 5};
    int[] actual = IntersectionInts.intersectionInts(first, second);
    if (!Arrays.equals(expected, actual)) {
      throw new AssertionError(
          "Expected " + Arrays.toString(expected) + " but got " + Arrays.toString(actual));
    }
  }

  private static void testEmptyInputs() {
    int[] first = {};
    int[] second = {1, 2, 3};
    int[] expected = {};
    int[] actual = IntersectionInts.intersectionInts(first, second);
    if (!Arrays.equals(expected, actual)) {
      throw new AssertionError("Expected empty array for empty first input");
    }
    int[] third = {1, 2, 3};
    int[] fourth = {};
    int[] actual2 = IntersectionInts.intersectionInts(third, fourth);
    if (!Arrays.equals(expected, actual2)) {
      throw new AssertionError("Expected empty array for empty second input");
    }
  }

  private static void testNoIntersection() {
    int[] first = {1, 2, 3};
    int[] second = {4, 5, 6};
    int[] expected = {};
    int[] actual = IntersectionInts.intersectionInts(first, second);
    if (!Arrays.equals(expected, actual)) {
      throw new AssertionError("Expected no intersection elements");
    }
  }

  private static void testDuplicates() {
    int[] first = {1, 2, 2, 3, 1};
    int[] second = {2, 3, 3, 9};
    int[] expected = {2, 3};
    int[] actual = IntersectionInts.intersectionInts(first, second);
    if (!Arrays.equals(expected, actual)) {
      throw new AssertionError(
          "Expected " + Arrays.toString(expected) + " but got " + Arrays.toString(actual));
    }
  }
}
