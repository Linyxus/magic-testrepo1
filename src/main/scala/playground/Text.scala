package playground

import language.experimental.magic

/** Small string routines: counting the words in a string, casing it as a title, and reducing it to
  * a slug or to initials.
  */
object Text:

  def wordCount(text: String): Int =
    '''spec
    The number of words in `text`, a word being a maximal run of characters that are not
    whitespace.
    Text that is empty or all whitespace has no words.
    '''
    text.split("\\s+").count(_.nonEmpty)

  def slugify(title: String): String =
    val hyphenated = title.toLowerCase.map(c => if c.isLetterOrDigit then c else '-')
    hyphenated.split("-+").filter(_.nonEmpty).mkString("-")

  def titleCase(text: String): String =
    '''spec
    `text` with the first letter of every word in upper case and the rest of the word in lower
    case.
    The whitespace between words is left exactly as it was.
    '''
    ???

  def initials(name: String): String =
    '''spec
    The first character of each word in `name`, in upper case and joined with nothing between
    them, so that ada lovelace gives AL.
    '''
    ???
