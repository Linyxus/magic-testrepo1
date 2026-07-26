# testrepo1

A playground for [athame](../athame), the tool that keeps a function's natural-language
specification and its implementation in sync. This is the sort of repository athame is pointed at:
a small Scala.js project whose functions carry their specs as prose, left on purpose in every state
a sync engine has to cope with — agreeing, unwritten, undescribed, and disagreeing.

magic, the language athame serves, does not exist yet, so a spec here is written with a stand-in
that is ordinary Scala: `magic.spec("...")`, an inline def that erases at compile time, placed as
the first statement of a function's body. It is defined, with the convention it stands for, in
[src/main/scala/magic/Spec.scala](src/main/scala/magic/Spec.scala). One spec per definition, always
a single string literal, and what it says is the contract.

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

The disagreement is one sentence long. `clamp`'s spec ends with "An empty interval, one where lo is
greater than hi, yields lo", while the implementation, `math.min(hi, math.max(x, lo))`, yields `hi`
in that case. The rest of the spec is true, and spec and code agree completely whenever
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
