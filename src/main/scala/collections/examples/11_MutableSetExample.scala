package collections.examples

import scala.collection.mutable

/** Demonstrates mutable Sets: HashSet and LinkedHashSet
 *  mutable.HashSet    – O(1) add/remove, no guaranteed order.
 *  mutable.LinkedHashSet – preserves insertion order.
 */
object MutableSetExample {
  def main(args: Array[String]): Unit = {

  // ── mutable.HashSet ───────────────────────────────────────────────────────
  val hs = mutable.HashSet(10, 20, 30)
  println(s"HashSet initial    : $hs")

  hs += 40               // add single
  hs.addAll(Seq(50, 60)) // add multiple
  hs -= 20               // remove
  println(s"HashSet after ops  : $hs")

  hs.add(70)
  hs.remove(10)
  println(s"HashSet add/remove : $hs")

  println(s"contains 30 : ${hs.contains(30)}")
  println(s"size        : ${hs.size}")

  // Iterate
  print("HashSet iterate: ")
  hs.foreach(v => print(s"$v "))
  println()

  // ── mutable.LinkedHashSet (preserves insertion order) ────────────────────
  val lhs = mutable.LinkedHashSet("first", "second", "third")
  lhs += "fourth"
  lhs -= "second"
  println(s"\nLinkedHashSet (ordered): $lhs")

  // ── Set operations ────────────────────────────────────────────────────────
  val s1 = mutable.HashSet(1, 2, 3, 4)
  val s2 = mutable.HashSet(3, 4, 5, 6)
  println(s"\nunion     : ${s1 | s2}")
  println(s"intersect : ${s1 & s2}")
  println(s"diff      : ${s1 &~ s2}")

  // ── Transformations ───────────────────────────────────────────────────────
  val doubled  = s1.map(_ * 2)
  val filtered = s1.filter(_ > 2)
  println(s"\ndoubled  : $doubled")
  println(s"filtered : $filtered")

  // ── Converting to immutable ───────────────────────────────────────────────
  val immutable: Set[Int] = s1.toSet
  println(s"immutable: $immutable")
  }
}

