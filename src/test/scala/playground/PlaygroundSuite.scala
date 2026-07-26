package playground

/** Tests for the routines that are finished enough to have expectations. */
class PlaygroundSuite extends munit.FunSuite:

  test("gcd divides both arguments and comes back non-negative") {
    assertEquals(Numbers.gcd(84, 132), 12)
    assertEquals(Numbers.gcd(7, 0), 7)
    assertEquals(Numbers.gcd(0, 0), 0)
    assertEquals(Numbers.gcd(-8, 12), 4)
  }

  test("wordCount counts maximal runs of non-whitespace") {
    assertEquals(Text.wordCount("one two three"), 3)
    assertEquals(Text.wordCount("  ragged\n  spacing  "), 2)
    assertEquals(Text.wordCount("   "), 0)
    assertEquals(Text.wordCount(""), 0)
  }
