# testrepo1

A playground for [athame](https://github.com/Linyxus/athame), the tool that keeps a function's natural-language
specification and its implementation in sync. This is the sort of repository athame is pointed at:
a small Scala.js project whose functions carry their specs as prose, left on purpose in every state
a sync engine has to cope with — agreeing, unwritten, undescribed, and disagreeing.

## Spec strings

The specs here are the real feature:
[spec strings](https://github.com/dotty-staging/dotty/blob/05ad6978ec3231d8c7954a15e6e075a8645cad20/docs/_docs/reference/experimental/spec-strings.md),
experimental in Scala 3 and enabled by `import language.experimental.magic` — magic being "modular
agent interface code". A spec string comes after a signature and before the body it describes:

```scala
def gcd(a: Int, b: Int): Int =
  '''spec
  The greatest common divisor of `a` and `b`, by Euclid's algorithm.
  The result is never negative, and gcd(0, 0) is 0.
  '''
  if b == 0 then math.abs(a) else gcd(b, a % b)
```

The block is markdown, and backticked code in it is soft-interpolated: `a` and `b` are the
parameters themselves, parsed and type-checked rather than quoted, so they follow a rename. The
block erases — it expands to `()` and has no runtime meaning.

The import marks every definition in its file `@experimental`, and that propagates to whatever
calls them, so this project compiles in experimental mode: `scalacOptions += "-experimental"` in
`build.sbt`. Without the flag, every file that so much as calls spec-carrying code — `Main.scala`
and the test suite here — would need the language import itself, whether or not it writes a spec of
its own.

A spec string says what a function is for; the code below it is how. Keeping the two saying the same
thing is the part the language leaves open: spec strings, the feature doc says, "require tooling
that invokes coding agents at certain points to achieve the synchronization between spec and code".
athame is that tooling, and this repository is where you point it.

## Toolchain

Spec strings only exist on the nightlies, so `build.sbt` pins one, with the `scala-lang nightlies`
resolver because nightlies are not published to Maven Central:

```scala
ThisBuild / scalaVersion := "3.10.0-RC1-bin-20260726-a036a3a-NIGHTLY"
```

Nightlies advance daily. To move to a newer one, take the latest version from
[maven-metadata.xml](https://repo.scala-lang.org/artifactory/maven-nightlies/org/scala-lang/scala3-compiler_3/)
and put it in `build.sbt`.

## Inventory

Two files hold the content: [Numbers.scala](src/main/scala/playground/Numbers.scala) and
[Text.scala](src/main/scala/playground/Text.scala).

| Function | File | State |
| --- | --- | --- |
| `gcd` | Numbers.scala | in sync |
| `clamp` | Numbers.scala | spec and implementation disagree (see below) |
| `primeFactors` | Numbers.scala | specified, unimplemented (`???`) |
| `fibonacci` | Numbers.scala | specified, unimplemented (`???`) |
| `wordCount` | Text.scala | in sync |
| `slugify` | Text.scala | implemented, unspecified |
| `titleCase` | Text.scala | specified, unimplemented (`???`) |
| `initials` | Text.scala | specified, unimplemented (`???`) |

The disagreement is one sentence long. `clamp`'s spec ends with "An empty interval, one where `lo`
is greater than `hi`, yields `lo`.", while the implementation, `math.min(hi, math.max(x, lo))`,
yields `hi` in that case. The rest of the spec is true, and spec and code agree completely whenever
`lo <= hi`. Which side is wrong, the sentence or the code, is for you to decide.

Nothing here is concealed — this table gives the whole game away, so that setting up a discovery
exercise (hand the repo to a model, ask it what is out of sync) is yours to arrange rather than
mine to pre-empt.

## How to play

Build athame's binary once, from the athame checkout:

```
sbt packageBinary   # writes dist/ame
```

Then, from this directory:

```
ame sync begin      # opens a generation, recording the snapshot you are starting from
                    # ...now implement one of the ??? bodies, or settle the clamp disagreement
ame sync commit     # closes it, recording the snapshot you ended at
ame sync diff       # what has changed since the last completed generation
ame sync list       # generations, oldest first
ame sync log        # generation details, newest first
```

`ame sync abort` discards the open generation instead of closing it. Snapshots live under
`refs/ame/snapshots/`, outside `refs/heads/`, so none of this disturbs your branches, your index, or
your working tree.

For MCP clients, `ame serve` offers the same operations as tools over stdio, or over Streamable HTTP
with `--http`. It takes no repository argument: the server fixes its repository at startup and acts
on the one it was started in, so start it here.

## Building

```
sbt test   # the suite is green as shipped; nothing in it calls a ??? body
sbt run    # prints a line each from gcd, clamp, and the string routines
```

The first build downloads the nightly toolchain, so give it a few minutes; later builds are quick.
