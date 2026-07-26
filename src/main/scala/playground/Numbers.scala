package playground

import language.experimental.magic

/** Small integer routines: greatest common divisors, clamping to an interval, factorization, and
  * the Fibonacci sequence.
  */
object Numbers:

  def gcd(a: Int, b: Int): Int =
    '''spec
    The greatest common divisor of `a` and `b`, by Euclid's algorithm.
    The result is never negative, and gcd(0, 0) is 0.
    '''
    if b == 0 then math.abs(a) else gcd(b, a % b)

  def clamp(x: Int, lo: Int, hi: Int): Int =
    '''spec
    `x` moved into the interval [`lo`, `hi`]: `lo` when `x` is below `lo`, `hi` when `x` is
    above `hi`, and `x` itself otherwise.
    An empty interval, one where `lo` is greater than `hi`, yields `lo`.
    '''
    math.min(hi, math.max(x, lo))

  def primeFactors(n: Int): List[Int] =
    '''spec
    The prime factors of `n` in non-decreasing order, each repeated as often as it divides `n`.
    For `n` below 2 the list is empty.
    '''
    ???

  def fibonacci(n: Int): BigInt =
    '''spec
    The `n`th Fibonacci number: fibonacci(0) is 0, fibonacci(1) is 1, and every later one is
    the sum of the two before it.
    `n` is required to be non-negative.
    '''
    ???
