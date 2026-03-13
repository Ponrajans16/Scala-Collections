package collections.examples

/** Demonstrates common collection transformation operations
 *  These work uniformly across List, Vector, Set, Map, Array, etc.
 */
object TransformationsExample {
  def main(args: Array[String]): Unit = {

  val nums  = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
  val words = List("scala", "is", "a", "powerful", "language")

  // ── map ───────────────────────────────────────────────────────────────────
  println(s"map *2      : ${nums.map(_ * 2)}")
  println(s"map upper   : ${words.map(_.toUpperCase)}")

  // ── filter / filterNot ────────────────────────────────────────────────────
  println(s"filter even : ${nums.filter(_ % 2 == 0)}")
  println(s"filterNot   : ${nums.filterNot(_ % 2 == 0)}")
  println(s"partition   : ${nums.partition(_ % 2 == 0)}")  // (evens, odds)

  // ── flatMap ───────────────────────────────────────────────────────────────
  println(s"flatMap     : ${List(1,2,3).flatMap(n => List(n, n*10))}")
  println(s"flatten     : ${List(List(1,2), List(3,4)).flatten}")

  // ── fold / reduce ─────────────────────────────────────────────────────────
  println(s"foldLeft sum : ${nums.foldLeft(0)(_ + _)}")
  println(s"foldRight    : ${nums.foldRight(0)(_ + _)}")
  println(s"reduce *     : ${nums.reduce(_ * _)}")
  println(s"scanLeft     : ${nums.take(5).scanLeft(0)(_ + _)}")  // running totals

  // ── groupBy ───────────────────────────────────────────────────────────────
  val grouped = nums.groupBy(_ % 3)
  println(s"groupBy %3   : $grouped")
  val byLength = words.groupBy(_.length)
  println(s"groupBy len  : $byLength")

  // ── sortBy / sortWith ─────────────────────────────────────────────────────
  println(s"sortBy length: ${words.sortBy(_.length)}")
  println(s"sortWith desc: ${nums.sortWith(_ > _)}")

  // ── take / drop / slice ───────────────────────────────────────────────────
  println(s"take 3       : ${nums.take(3)}")
  println(s"drop 3       : ${nums.drop(3)}")
  println(s"slice 2-5    : ${nums.slice(2, 5)}")
  println(s"takeWhile <5 : ${nums.takeWhile(_ < 5)}")
  println(s"dropWhile <5 : ${nums.dropWhile(_ < 5)}")

  // ── zip / unzip / zipWithIndex ────────────────────────────────────────────
  val zipped  = List("a","b","c").zip(List(1,2,3))
  val indexed = words.zipWithIndex
  val (lefts, rights) = zipped.unzip
  println(s"zip          : $zipped")
  println(s"zipWithIndex : $indexed")
  println(s"unzip left   : $lefts")
  println(s"unzip right  : $rights")

  // ── find / exists / forall / count ───────────────────────────────────────
  println(s"find > 5    : ${nums.find(_ > 5)}")
  println(s"exists > 9  : ${nums.exists(_ > 9)}")
  println(s"forall > 0  : ${nums.forall(_ > 0)}")
  println(s"count even  : ${nums.count(_ % 2 == 0)}")

  // ── distinct / deduplicate ────────────────────────────────────────────────
  println(s"distinct    : ${List(1,2,2,3,3,3).distinct}")
  println(s"toSet size  : ${List(1,2,2,3).toSet.size}")

  // ── collect (partial function) ───────────────────────────────────────────
  val mixed: List[Any] = List(1, "two", 3, "four", 5)
  val onlyInts = mixed.collect { case n: Int => n }
  println(s"collect ints: $onlyInts")

  // ── span / splitAt ───────────────────────────────────────────────────────
  println(s"span <5      : ${nums.span(_ < 5)}")
  println(s"splitAt 5    : ${nums.splitAt(5)}")

  // ── sliding / grouped ────────────────────────────────────────────────────
  println(s"sliding 3    : ${nums.take(6).sliding(3).toList}")
  println(s"grouped 3    : ${nums.take(6).grouped(3).toList}")
  }
}

