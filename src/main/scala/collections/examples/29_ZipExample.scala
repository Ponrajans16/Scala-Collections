package collections.examples

/** Dedicated deep-dive: zip, unzip, zipWithIndex, zipAll, lazyZip, unzip3
 *
 *  zip          – pair up two collections element-by-element
 *  unzip        – split a collection of pairs into two collections
 *  zipWithIndex – attach a 0-based index to every element
 *  zipAll       – zip with a fill value for the shorter collection
 *  lazyZip      – multi-collection lazy zip (enables filter on multiple seqs)
 */
object ZipExample {
  def main(args: Array[String]): Unit = {

  // ── zip ───────────────────────────────────────────────────────────────────
  println("=== zip ===")
  val names  = List("Alice", "Bob", "Carol")
  val scores = List(95, 82, 88)
  val langs  = Vector("Scala", "Java", "Python")

  val zipped = names.zip(scores)
  println(s"zip List+List   : $zipped")
  println(s"zip List+Vector : ${names.zip(langs)}")

  // Shorter collection determines length
  val short = List(1, 2).zip(List("a", "b", "c"))
  println(s"zip (shorter)   : $short")

  // ── Using zipped pairs ────────────────────────────────────────────────────
  val report = names.zip(scores).map((n, s) => s"$n scored $s")
  println(s"report          : $report")

  val total = names.zip(scores).foldLeft(0)((acc, t) => acc + t._2)
  println(s"total score     : $total")

  // ── zipWithIndex ─────────────────────────────────────────────────────────
  println("\n=== zipWithIndex ===")
  val indexed = names.zipWithIndex
  println(s"indexed         : $indexed")

  // Numbered list output
  indexed.foreach((name, i) => println(s"  ${i+1}. $name"))

  // Filter by index (keep even-indexed elements)
  val evenIdx = langs.zipWithIndex.filter(_._2 % 2 == 0).map(_._1)
  println(s"even indices    : $evenIdx")

  // ── zipAll ────────────────────────────────────────────────────────────────
  println("\n=== zipAll ===")
  val a = List(1, 2, 3, 4, 5)
  val b = List("a", "b", "c")
  val zAll = a.zipAll(b, 0, "?")      // (thisElem default, thatElem default)
  println(s"zipAll          : $zAll")

  val zAll2 = b.zipAll(a, "?", 0)
  println(s"zipAll reversed : $zAll2")

  // ── unzip ─────────────────────────────────────────────────────────────────
  println("\n=== unzip ===")
  val pairs: List[(String, Int)]  = List(("Alice",95), ("Bob",82), ("Carol",88))
  val (nameList, scoreList)        = pairs.unzip
  println(s"unzipped names  : $nameList")
  println(s"unzipped scores : $scoreList")

  // Round-trip
  val roundTrip = nameList.zip(scoreList)
  println(s"re-zipped       : $roundTrip")

  // ── unzip3 ────────────────────────────────────────────────────────────────
  println("\n=== unzip3 ===")
  val triples = List(("Alice",95,true), ("Bob",82,false), ("Carol",88,true))
  val (ns, ss, as) = triples.unzip3
  println(s"names   : $ns")
  println(s"scores  : $ss")
  println(s"active  : $as")

  // ── lazyZip ───────────────────────────────────────────────────────────────
  println("\n=== lazyZip ===")
  val xs = List(1, 2, 3, 4, 5)
  val ys = List(10, 20, 30, 40, 50)
  val zs = List(100, 200, 300, 400, 500)

  // lazyZip two sequences then map
  val sums2 = xs.lazyZip(ys).map(_ + _)
  println(s"lazyZip 2 sums  : $sums2")

  // lazyZip three sequences
  val sums3 = xs.lazyZip(ys).lazyZip(zs).map(_ + _ + _)
  println(s"lazyZip 3 sums  : $sums3")

  // lazyZip with filter (not possible with plain zip)
  val filtered = xs.lazyZip(ys).filter((x, y) => x + y > 30)
  println(s"lazyZip filter  : $filtered")

  // ── Practical: matrix transpose using zip ─────────────────────────────────
  println("\n=== matrix transpose ===")
  val matrix = List(
    List(1, 2, 3),
    List(4, 5, 6),
    List(7, 8, 9)
  )
  val transposed = matrix.transpose
  transposed.foreach(row => println(s"  $row"))

  // ── zip to merge two Maps ─────────────────────────────────────────────────
  println("\n=== merge maps via zip ===")
  val map1 = Map("a" -> 1, "b" -> 2)
  val map2 = Map("a" -> 10, "b" -> 20, "c" -> 30)
  val merged = (map1.toList ++ map2.toList)
    .groupBy(_._1)
    .map((k, vs) => k -> vs.map(_._2).sum)
  println(s"merged          : $merged")
  }
}

