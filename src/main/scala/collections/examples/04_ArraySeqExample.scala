package collections.examples

/** Demonstrates scala.collection.immutable.ArraySeq
 *  ArraySeq is an immutable, array-backed indexed sequence.
 *  It combines the random-access speed of Array with immutability.
 */
object ArraySeqExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val scores  = scala.collection.immutable.ArraySeq(95, 80, 73, 88, 65)
  val words   = scala.collection.immutable.ArraySeq("hello", "world", "scala")
  val filled  = scala.collection.immutable.ArraySeq.fill(4)("x")

  println(s"scores : $scores")
  println(s"words  : $words")
  println(s"filled : $filled")

  // ── Accessing ─────────────────────────────────────────────────────────────
  println(s"index 0   : ${scores(0)}")
  println(s"head      : ${scores.head}")
  println(s"last      : ${scores.last}")
  println(s"length    : ${scores.length}")

  // ── Updating (returns a new ArraySeq) ────────────────────────────────────
  val updated = scores.updated(2, 99)
  println(s"updated   : $updated")
  println(s"original  : $scores")

  // ── Transformations ───────────────────────────────────────────────────────
  val passed  = scores.filter(_ >= 75)
  val doubled = scores.map(_ * 2)
  val sorted  = scores.sorted
  val desc    = scores.sortWith(_ > _)

  println(s"passed    : $passed")
  println(s"doubled   : $doubled")
  println(s"sorted asc: $sorted")
  println(s"sorted dsc: $desc")

  // ── Aggregation ───────────────────────────────────────────────────────────
  println(s"sum       : ${scores.sum}")
  println(s"max       : ${scores.max}")
  println(s"min       : ${scores.min}")
  println(s"average   : ${scores.sum.toDouble / scores.length}")

  // ── Interop with Array ────────────────────────────────────────────────────
  val arr: Array[Int] = scores.toArray
  arr(0) = 999           // Array is mutable; ArraySeq is not
  println(s"array[0] mutated: ${arr(0)}")
  println(s"arraySeq[0] safe: ${scores(0)}")  // still 95
  }
}

