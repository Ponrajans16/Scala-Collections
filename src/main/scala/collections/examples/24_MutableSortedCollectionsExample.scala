package collections.examples

import scala.collection.mutable

/** Demonstrates mutable.TreeSet and mutable.TreeMap
 *  Mutable sorted collections backed by a red-black tree.
 *  Elements/keys stay sorted automatically after every mutation.
 */
object MutableSortedCollectionsExample {
  def main(args: Array[String]): Unit = {

  // ── mutable.TreeSet ───────────────────────────────────────────────────────
  println("=== mutable.TreeSet ===")
  val ts = mutable.TreeSet(5, 1, 8, 3, 7)
  println(s"initial (sorted): $ts")

  ts += 4
  ts.addAll(Seq(2, 6))
  println(s"after add 4,2,6 : $ts")

  ts -= 3
  ts.remove(7)
  println(s"after remove 3,7: $ts")

  println(s"head (min): ${ts.head}")
  println(s"last (max): ${ts.last}")
  println(s"range 3-6 : ${ts.range(3, 7)}")

  // Iterate in sorted order
  print("iterate: ")
  ts.foreach(v => print(s"$v "))
  println()

  // Custom ordering
  val descTs = mutable.TreeSet(5, 1, 8)(using Ordering[Int].reverse)
  descTs += 3
  println(s"desc order: $descTs")

  // Set operations
  val a = mutable.TreeSet(1, 2, 3, 4)
  val b = mutable.TreeSet(3, 4, 5, 6)
  println(s"union    : ${a | b}")
  println(s"intersect: ${a & b}")
  println(s"diff     : ${a &~ b}")

  // ── mutable.TreeMap ───────────────────────────────────────────────────────
  println("\n=== mutable.TreeMap ===")
  val tm = mutable.TreeMap("banana" -> 2, "apple" -> 5, "cherry" -> 1)
  println(s"initial (sorted): $tm")

  tm += ("date" -> 3)
  tm.put("elderberry", 7)
  tm("apple") = 99               // update in-place
  println(s"after adds/update: $tm")

  tm -= "cherry"
  tm.remove("date")
  println(s"after removes   : $tm")

  println(s"head     : ${tm.head}")
  println(s"last     : ${tm.last}")
  println(s"from 'b' : ${tm.range("b", "e")}")

  // Iterate in key order
  println("iterate:")
  tm.foreach((k, v) => println(s"  $k -> $v"))

  // Keys / values
  println(s"keys  : ${tm.keys.toList}")
  println(s"values: ${tm.values.toList}")

  // Converting to immutable
  val immutableTm: scala.collection.immutable.TreeMap[String, Int] =
    scala.collection.immutable.TreeMap.from(tm)
  println(s"immutable: $immutableTm")
  }
}

