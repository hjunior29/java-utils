package io.github.hjunior29.utils;

public class LevenshteinDistanceTest {
  public static void main(String[] args) {
    testIdenticalStrings();
    testEmptyStrings();
    testSingleInsertDeleteSubstitute();
    testUnicodeCodePoints();
    testNullArguments();
    System.out.println("All LevenshteinDistance tests passed successfully.");
  }

  private static void testIdenticalStrings() {
    int result = LevenshteinDistance.levenshteinDistance("kitten", "kitten");
    if (result != 0) {
      throw new AssertionError("Expected distance 0 for identical strings, got " + result);
    }
  }

  private static void testEmptyStrings() {
    int result1 = LevenshteinDistance.levenshteinDistance("", "abc");
    if (result1 != 3) {
      throw new AssertionError("Expected distance 3 for empty source, got " + result1);
    }
    int result2 = LevenshteinDistance.levenshteinDistance("abc", "");
    if (result2 != 3) {
      throw new AssertionError("Expected distance 3 for empty target, got " + result2);
    }
    int result3 = LevenshteinDistance.levenshteinDistance("", "");
    if (result3 != 0) {
      throw new AssertionError("Expected distance 0 for two empty strings, got " + result3);
    }
  }

  private static void testSingleInsertDeleteSubstitute() {
    int distanceDelete = LevenshteinDistance.levenshteinDistance("sitting", "sittin");
    if (distanceDelete != 1) {
      throw new AssertionError("Expected distance 1 for deletion, got " + distanceDelete);
    }
    int distanceInsert = LevenshteinDistance.levenshteinDistance("sittin", "sitting");
    if (distanceInsert != 1) {
      throw new AssertionError("Expected distance 1 for insertion, got " + distanceInsert);
    }
    int distanceSubstitute = LevenshteinDistance.levenshteinDistance("kitten", "sitten");
    if (distanceSubstitute != 1) {
      throw new AssertionError("Expected distance 1 for substitution, got " + distanceSubstitute);
    }
  }

  private static void testUnicodeCodePoints() {
    int distance =
        LevenshteinDistance.levenshteinDistance(
            "\uD83D\uDE00\uD83D\uDE01", "\uD83D\uDE00\uD83D\uDE02");
    if (distance != 1) {
      throw new AssertionError("Expected distance 1 for surrogate pairs, got " + distance);
    }
  }

  private static void testNullArguments() {
    boolean caught = false;
    try {
      LevenshteinDistance.levenshteinDistance(null, "abc");
    } catch (IllegalArgumentException e) {
      caught = true;
    }
    if (!caught) {
      throw new AssertionError("Expected IllegalArgumentException for null source");
    }
    caught = false;
    try {
      LevenshteinDistance.levenshteinDistance("abc", null);
    } catch (IllegalArgumentException e) {
      caught = true;
    }
    if (!caught) {
      throw new AssertionError("Expected IllegalArgumentException for null target");
    }
  }
}
