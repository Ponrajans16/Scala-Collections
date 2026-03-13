package collections.examples

import scala.collection.immutable.{ListMap, TreeMap}

/** Demonstrates TreeMap and ListMap
 *  TreeMap  – sorted by key (red-black tree), O(log n).
 *  ListMap  – preserves insertion order, O(n) access (best for tiny maps).
 */
object SortedMapExample {
  def main(args: Array[String]): Unit = {

  // ── TreeMap ───────────────────────────────────────────────────────────────
  val tm = TreeMap("banana" -> 2, "apple" -> 5, "cherry" -> 1, "date" -> 3)
  println(s"TreeMap (sorted by key): $tm")
  println(s"first key              : ${tm.head}")
  println(s"last key               : ${tm.last}")
  println(s"from 'b'               : ${tm.rangeFrom("b")}")
  println(s"until 'c'              : ${tm.rangeUntil("c")}")
  println(s"range 'a' to 'c'       : ${tm.range("a", "c")}")

  // Custom ordering (reverse key)
  val revTm = TreeMap("b" -> 2, "a" -> 1, "c" -> 3)(using Ordering[String].reverse)
  println(s"TreeMap reversed keys  : $revTm")

  // Add / remove
  val added   = tm + ("elderberry" -> 7)
  val removed = tm - "apple"
  println(s"added    : $added")
  println(s"removed  : $removed")

  // Transformations
  val doubled = tm.map((k, v) => k -> v * 2)
  val filtered = tm.filter((_, v) => v > 2)
  println(s"doubled  : $doubled")
  println(s"filtered : $filtered")

  // ── ListMap ───────────────────────────────────────────────────────────────
  val lm = ListMap("first" -> 1, "second" -> 2, "third" -> 3)
  println(s"\nListMap (insertion order): $lm")
  println(s"get 'second'             : ${lm.get("second")}")

  val lmAdded   = lm + ("fourth" -> 4)
  val lmRemoved = lm - "first"
  println(s"lm added   : $lmAdded")
  println(s"lm removed : $lmRemoved")
  }
}

