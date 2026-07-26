import playground.{Numbers, Text}

/** Prints a few results from the routines that are finished, so that `sbt run` has something to
  * show and the project is known to link and execute.
  */
@main def run(): Unit =
  val title = "The Spec and the Implementation"
  println(s"gcd(84, 132) = ${Numbers.gcd(84, 132)}")
  println(s"clamp(42, 0, 10) = ${Numbers.clamp(42, 0, 10)}")
  println(s"\"$title\" is ${Text.wordCount(title)} words, and slugifies to ${Text.slugify(title)}")
