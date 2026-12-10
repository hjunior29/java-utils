package io.github.hjunior29.utils;

public final class HammingDistance {
  private HammingDistance() {}

  public static int hammingDistance(String left, String right) {
    if (left == null || right == null) {
      throw new IllegalArgumentException("Arguments cannot be null");
    }
    int[] leftCodePoints = left.codePoints().toArray();
    int[] rightCodePoints = right.codePoints().toArray();
    if (leftCodePoints.length != rightCodePoints.length) {
      throw new IllegalArgumentException("Strings must have equal length");
    }
    int distance = 0;
    for (int i = 0; i < leftCodePoints.length; i++) {
      if (leftCodePoints[i] != rightCodePoints[i]) {
        distance++;
      }
    }
    return distance;
  }
}
