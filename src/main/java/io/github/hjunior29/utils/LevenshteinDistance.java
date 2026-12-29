package io.github.hjunior29.utils;

public final class LevenshteinDistance {
  private LevenshteinDistance() {}

  public static int levenshteinDistance(String source, String target) {
    if (source == null || target == null) {
      throw new IllegalArgumentException("Arguments cannot be null");
    }
    int[] sourceCodePoints = source.codePoints().toArray();
    int[] targetCodePoints = target.codePoints().toArray();
    int sourceLength = sourceCodePoints.length;
    int targetLength = targetCodePoints.length;
    if (sourceLength == 0) {
      return targetLength;
    }
    if (targetLength == 0) {
      return sourceLength;
    }
    int[] previousRow = new int[targetLength + 1];
    int[] currentRow = new int[targetLength + 1];
    for (int j = 0; j <= targetLength; j++) {
      previousRow[j] = j;
    }
    for (int i = 1; i <= sourceLength; i++) {
      currentRow[0] = i;
      int sourceCodePoint = sourceCodePoints[i - 1];
      for (int j = 1; j <= targetLength; j++) {
        int cost = (sourceCodePoint == targetCodePoints[j - 1]) ? 0 : 1;
        int deletionCost = previousRow[j] + 1;
        int insertionCost = currentRow[j - 1] + 1;
        int substitutionCost = previousRow[j - 1] + cost;
        int min = Math.min(deletionCost, insertionCost);
        currentRow[j] = Math.min(min, substitutionCost);
      }
      int[] temp = previousRow;
      previousRow = currentRow;
      currentRow = temp;
    }
    return previousRow[targetLength];
  }
}
