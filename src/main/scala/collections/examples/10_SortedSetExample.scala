package collections.examples

import scala.collection.immutable.{BitSet, SortedSet, TreeSet}

/** Demonstrates TreeSet, SortedSet, and BitSet
 *  TreeSet  – sorted, balanced BST, O(log n) ops.
 *  SortedSet– trait; TreeSet is its default implementation.
 *  BitSet   – compact set of non-negative integers stored as bits.
 */
object SortedSetExample {
  def main(args: Array[String]): Unit = {

  // ── TreeSet ───────────────────────────────────────────────────────────────
  val ts = TreeSet(5, 1, 8, 3, 7, 2)
  println(s"TreeSet (auto sorted): $ts")
  println(s"head (smallest)      : ${ts.head}")
  println(s"last (largest)       : ${ts.last}")
  println(s"range 3 to 7         : ${ts.rangeFrom(3).rangeTo(7)}")

  // Custom ordering (reverse)
  val reverseTs = TreeSet(5, 1, 8, 3)(using Ordering[Int].reverse)
  println(s"TreeSet (desc)       : $reverseTs")

  // Adding / removing
  val added   = ts + 4
  val removed = ts - 3
  println(s"added 4  : $added")
  println(s"removed 3: $removed")

  // ── SortedSet with Strings ────────────────────────────────────────────────
  val words: SortedSet[String] = TreeSet("banana", "apple", "cherry", "apricot")
  println(s"SortedSet strings    : $words")
  println(s"from 'b'             : ${words.rangeFrom("b")}")

  // ── Set operations still work ─────────────────────────────────────────────
  val a = TreeSet(1, 2, 3, 4)
  val b = TreeSet(3, 4, 5, 6)
  println(s"union     : ${a | b}")
  println(s"intersect : ${a & b}")
  println(s"diff      : ${a &~ b}")

  // ── BitSet ────────────────────────────────────────────────────────────────
  val bs = BitSet(1, 3, 5, 7, 100)
  println(s"\nBitSet              : $bs")
  println(s"contains 5          : ${bs.contains(5)}")
  println(s"contains 4          : ${bs.contains(4)}")
  println(s"added 50            : ${bs + 50}")
  println(s"removed 1           : ${bs - 1}")

  // Bitwise operations on BitSets
  val bs2 = BitSet(3, 5, 9)
  println(s"BitSet OR            : ${bs | bs2}")
  println(s"BitSet AND           : ${bs & bs2}")
  println(s"BitSet XOR           : ${bs ^ bs2}")
  }
}

