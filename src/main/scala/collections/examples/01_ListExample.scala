package collections.examples

/** Demonstrates scala.collection.immutable.List
 *  List is a singly-linked, immutable sequence optimised for head/tail operations.
 */
object ListExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val fruits = List("apple", "banana", "cherry")
  val nums   = 1 :: 2 :: 3 :: Nil          // cons-cell syntax
  val empty  = List.empty[Int]
  val filled = List.fill(4)("*")            // List(*, *, *, *)

  println(s"fruits  : $fruits")
  println(s"nums    : $nums")
  println(s"filled  : $filled")

  // ── Accessing ─────────────────────────────────────────────────────────────
  println(s"head    : ${fruits.head}")
  println(s"last    : ${fruits.last}")
  println(s"tail    : ${fruits.tail}")
  println(s"index 1 : ${fruits(1)}")
  println(s"take 2  : ${fruits.take(2)}")
  println(s"drop 1  : ${fruits.drop(1)}")

  // ── Transforming ──────────────────────────────────────────────────────────
  val upper   = fruits.map(_.toUpperCase)
  val lengths = fruits.map(_.length)
  val long    = fruits.filter(_.length > 5)
  val flat    = List(List(1, 2), List(3, 4)).flatten
  val flatMap = nums.flatMap(n => List(n, n * 10))

  println(s"upper   : $upper")
  println(s"lengths : $lengths")
  println(s"long    : $long")
  println(s"flatten : $flat")
  println(s"flatMap : $flatMap")

  // ── Aggregating ───────────────────────────────────────────────────────────
  println(s"sum     : ${nums.sum}")
  println(s"max     : ${nums.max}")
  println(s"foldLeft: ${nums.foldLeft(0)(_ + _)}")
  println(s"reduce  : ${nums.reduce(_ + _)}")
  println(s"mkString: ${fruits.mkString(", ")}")

  // ── Searching ─────────────────────────────────────────────────────────────
  println(s"find >2 : ${nums.find(_ > 2)}")
  println(s"contains: ${fruits.contains("banana")}")
  println(s"exists  : ${fruits.exists(_.startsWith("c"))}")
  println(s"forall  : ${nums.forall(_ > 0)}")

  // ── Sorting & Grouping ────────────────────────────────────────────────────
  val sorted  = List(3, 1, 4, 1, 5).sorted
  val grouped = nums.groupBy(_ % 2 == 0)
  val zipped  = fruits.zip(nums)

  println(s"sorted  : $sorted")
  println(s"groupBy : $grouped")
  println(s"zip     : $zipped")

  // ── Prepend / Append ──────────────────────────────────────────────────────
  val prepended = "mango" :: fruits
  val appended  = fruits :+ "date"
  val concat    = fruits ++ List("elderberry")

  println(s"prepend : $prepended")
  println(s"append  : $appended")
  println(s"concat  : $concat")
  }
}

