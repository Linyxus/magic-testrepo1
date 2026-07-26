package magic

/** The marker that carries a function's specification.
  *
  * `spec` stands in for a language feature magic does not have yet. In magic, the sentence
  * describing what a function is for belongs to the function itself rather than to a comment beside
  * it: the string is the contract, the code below it is the implementation, and keeping the two
  * saying the same thing is athame's job.
  *
  * Until the language grows the feature, this is an ordinary inline def that erases to nothing, so
  * a spec is free at runtime and the code around it stays plain Scala. Being `inline` is also what
  * keeps the compiler quiet: a bare string sitting in statement position would be flagged as a pure
  * expression that does nothing, which is exactly what this is.
  *
  * The convention is one `spec` per definition, written as the first statement of its body and
  * always a single string literal. A body of `???` under a spec is a function that has been
  * described and not yet written; a body with no spec above it is code nobody has described.
  */
inline def spec(description: String): Unit = ()
