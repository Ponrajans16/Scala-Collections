package collections.examples

/** Demonstrates Array (backed by Java array)
 *  Array is mutable, has O(1) random access, and is specialised for primitives.
 *  Use Array when you need raw performance or Java interop.
 */
object ArrayExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val nums   = Array(1, 2, 3, 4, 5)
  val names  = Array("Alice", "Bob", "Charlie")
  val zeroes = Array.ofDim[Int](5)          // [0, 0, 0, 0, 0]
  val filled = Array.fill(3)("scala")
  val range  = Array.range(10, 16)          // [10, 11, 12, 13, 14, 15]
  val tab    = Array.tabulate(5)(i => i * i)

  println(s"nums   : ${nums.mkString("[", ", ", "]")}")
  println(s"names  : ${names.mkString("[", ", ", "]")}")
  println(s"filled : ${filled.mkString("[", ", ", "]")}")
  println(s"range  : ${range.mkString("[", ", ", "]")}")
  println(s"tabular: ${tab.mkString("[", ", ", "]")}")

  // ── Accessing & Mutating ──────────────────────────────────────────────────
  println(s"index 0: ${nums(0)}")
  println(s"length : ${nums.length}")

  nums(0) = 100           // in-place mutation
  println(s"after mutation: ${nums.mkString("[", ", ", "]")}")

  // ── 2D Array ──────────────────────────────────────────────────────────────
  val matrix = Array.ofDim[Int](3, 3)
  for i <- 0 until 3; j <- 0 until 3 do matrix(i)(j) = i * 3 + j
  println("2D matrix:")
  matrix.foreach(row => println("  " + row.mkString("[", ", ", "]")))

  // ── Common operations ─────────────────────────────────────────────────────
  val doubled  = nums.map(_ * 2)
  val evens    = nums.filter(_ % 2 == 0)
  val sorted   = Array(5, 3, 8, 1).sorted
  val contains = nums.contains(100)    // true (after mutation above)

  println(s"doubled  : ${doubled.mkString("[", ", ", "]")}")
  println(s"evens    : ${evens.mkString("[", ", ", "]")}")
  println(s"sorted   : ${sorted.mkString("[", ", ", "]")}")
  println(s"contains : $contains")

  // ── Aggregation ───────────────────────────────────────────────────────────
  println(s"sum      : ${nums.sum}")
  println(s"max      : ${nums.max}")
  println(s"foldLeft : ${Array(1, 2, 3, 4, 5).foldLeft(0)(_ + _)}")

  // ── Sorting in-place ──────────────────────────────────────────────────────
  val arr = Array(9, 3, 7, 1)
  scala.util.Sorting.quickSort(arr)
  println(s"quickSort: ${arr.mkString("[", ", ", "]")}")
  }
}

