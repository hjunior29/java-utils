package io.github.hjunior29.utils;

public final class IsSortedInts {

  private IsSortedInts() {
    throw new UnsupportedOperationException("Utility class");
  }

  public static boolean isSortedInts(int[] sequence) {
    if (sequence == null) {
      throw new IllegalArgumentException("Sequence cannot be null");
    }

    for (int i = 1; i < sequence.length; i++) {
      if (sequence[i] < sequence[i - 1]) {
        return false;
      }
    }

    return true;
  }
}
