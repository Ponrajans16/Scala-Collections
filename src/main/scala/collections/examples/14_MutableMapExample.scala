package collections.examples

import scala.collection.mutable

/** Demonstrates mutable.Map, mutable.HashMap, and mutable.LinkedHashMap
 *  mutable.HashMap        – fast O(1) lookup, no guaranteed order.
 *  mutable.LinkedHashMap  – preserves insertion order.
 */
object MutableMapExample {
  def main(args: Array[String]): Unit = {

  // ── mutable.Map (defaults to HashMap) ────────────────────────────────────
  val m = mutable.Map("one" -> 1, "two" -> 2, "three" -> 3)
  println(s"initial : $m")

  // Add / update
  m += ("four" -> 4)
  m.put("five", 5)
  m("two") = 22              // update existing key in-place
  m.update("three", 33)
  println(s"after adds   : $m")

  // Remove
  m -= "one"
  m.remove("five")
  println(s"after removes: $m")

  // Accessing
  println(s"get 'four'        : ${m.get("four")}")
  println(s"getOrElse 'six'   : ${m.getOrElse("six", -1)}")
  println(s"getOrElseUpdate   : ${m.getOrElseUpdate("six", 6)}")   // inserts if absent
  println(s"after getOrElseU  : $m")
  println(s"contains 'four'   : ${m.contains("four")}")
  println(s"keys              : ${m.keys.toList.sorted}")
  println(s"values            : ${m.values.toList.sorted}")

  // Iterate
  println("iterate:")
  m.foreach((k, v) => println(s"  $k -> $v"))

  // Transforming
  val doubled  = m.map((k, v) => k -> v * 2)
  val filtered = m.filter((_, v) => v > 5)
  println(s"doubled  : $doubled")
  println(s"filtered : $filtered")

  // ── mutable.HashMap ───────────────────────────────────────────────────────
  val hm = mutable.HashMap("x" -> 10, "y" -> 20)
  hm("z") = 30
  println(s"\nHashMap  : $hm")

  // ── mutable.LinkedHashMap (insertion-ordered) ─────────────────────────────
  val lhm = mutable.LinkedHashMap("a" -> 1, "b" -> 2, "c" -> 3)
  lhm += ("d" -> 4)
  lhm -= "a"
  println(s"LinkedHashMap (ordered): $lhm")

  // ── Converting to immutable ───────────────────────────────────────────────
  val immutable: Map[String, Int] = m.toMap
  println(s"immutable: $immutable")
  }
}

