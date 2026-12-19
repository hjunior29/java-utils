package io.github.hjunior29.utils;

public class IsPalindromeTest {
  public static void main(String[] args) {
    testNullInput();
    testEmptyAndSingleCharacter();
    testValidPalindromes();
    testNonPalindromes();
    testUnicodePalindromes();
    System.out.println("All IsPalindromeTest cases passed successfully.");
  }

  private static void testNullInput() {
    boolean exceptionThrown = false;
    try {
      IsPalindrome.isPalindrome(null);
    } catch (IllegalArgumentException e) {
      exceptionThrown = true;
    }
    if (!exceptionThrown) {
      throw new AssertionError("Expected IllegalArgumentException for null input.");
    }
  }

  private static void testEmptyAndSingleCharacter() {
    if (!IsPalindrome.isPalindrome("")) {
      throw new AssertionError("Empty string should be a palindrome.");
    }
    if (!IsPalindrome.isPalindrome("a")) {
      throw new AssertionError("Single character string should be a palindrome.");
    }
    if (!IsPalindrome.isPalindrome("\uD83D\uDE00")) {
      throw new AssertionError("Single surrogate pair should be a palindrome.");
    }
  }

  private static void testValidPalindromes() {
    if (!IsPalindrome.isPalindrome("aba")) {
      throw new AssertionError("Expected 'aba' to be a palindrome.");
    }
    if (!IsPalindrome.isPalindrome("racecar")) {
      throw new AssertionError("Expected 'racecar' to be a palindrome.");
    }
    if (IsPalindrome.isPalindrome("A man a plan a canal Panama")) {
      throw new AssertionError(
          "Expected exact case-sensitive 'A man a plan a canal Panama' not to be a palindrome.");
    }
    if (IsPalindrome.isPalindrome("Level")) {
      throw new AssertionError("Expected exact case-sensitive 'Level' not to be a palindrome.");
    }
    if (!IsPalindrome.isPalindrome("level")) {
      throw new AssertionError("Expected 'level' to be a palindrome.");
    }
  }

  private static void testNonPalindromes() {
    if (IsPalindrome.isPalindrome("abca")) {
      throw new AssertionError("Expected 'abca' not to be a palindrome.");
    }
    if (IsPalindrome.isPalindrome("hello")) {
      throw new AssertionError("Expected 'hello' not to be a palindrome.");
    }
  }

  private static void testUnicodePalindromes() {
    String emojiPalindrome = "\uD83D\uDE00\uD83D\uDE01\uD83D\uDE00";
    if (!IsPalindrome.isPalindrome(emojiPalindrome)) {
      throw new AssertionError("Expected emoji sequence to be a palindrome.");
    }
    String nonEmojiPalindrome = "\uD83D\uDE00\uD83D\uDE01";
    if (IsPalindrome.isPalindrome(nonEmojiPalindrome)) {
      throw new AssertionError("Expected unequal emoji sequence not to be a palindrome.");
    }
  }
}
