package io.github.hjunior29.utils;

public class IsPowerOfTwoTest {
  public static void main(String[] args) {
    if (IsPowerOfTwo.isPowerOfTwo(1) != true) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(2) != true) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(4) != true) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(1024) != true) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(3) != false) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(5) != false) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(0) != false) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(-1) != false) {
      throw new AssertionError();
    }
    if (IsPowerOfTwo.isPowerOfTwo(-1024) != false) {
      throw new AssertionError();
    }
  }
}
