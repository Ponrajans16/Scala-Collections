package collections.examples

/** Demonstrates Range and NumericRange
 *  Range is a lazy, memory-efficient sequence of evenly-spaced integers.
 */
object RangeExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val inclusive = 1 to 10          // 1,2,...,10  (inclusive)
  val exclusive = 1 until 10       // 1,2,...,9   (exclusive end)
  val step3     = 0 to 20 by 3     // 0,3,6,9,12,15,18
  val countdown = 10 to 1 by -1   // 10,9,...,1
  val chars     = 'a' to 'f'      // a,b,c,d,e,f

  println(s"inclusive : ${inclusive.toList}")
  println(s"exclusive : ${exclusive.toList}")
  println(s"step3     : ${step3.toList}")
  println(s"countdown : ${countdown.toList}")
  println(s"chars     : ${chars.toList}")

  // ── Properties ────────────────────────────────────────────────────────────
  println(s"length   : ${inclusive.length}")
  println(s"start    : ${inclusive.start}")
  println(s"end      : ${inclusive.end}")
  println(s"step     : ${step3.step}")
  println(s"isEmpty  : ${(5 until 5).isEmpty}")

  // ── Accessing ─────────────────────────────────────────────────────────────
  println(s"index 4  : ${inclusive(4)}")
  println(s"head     : ${inclusive.head}")
  println(s"last     : ${inclusive.last}")
  println(s"contains : ${inclusive.contains(7)}")

  // ── Transformations ───────────────────────────────────────────────────────
  val squared  = (1 to 5).map(n => n * n).toList
  val evens    = (1 to 10).filter(_ % 2 == 0).toList
  val sumRange = (1 to 100).sum          // Gauss: 5050

  println(s"squared  : $squared")
  println(s"evens    : $evens")
  println(s"sum 1-100: $sumRange")

  // ── Converting ────────────────────────────────────────────────────────────
  println(s"toList   : ${(1 to 5).toList}")
  println(s"toVector : ${(1 to 5).toVector}")
  println(s"toArray  : ${(1 to 5).toArray.mkString("[", ", ", "]")}")

  // ── Lazy numeric range (BigDecimal) ──────────────────────────────────────
  val decimal = BigDecimal("0.0") to BigDecimal("1.0") by BigDecimal("0.25")
  println(s"decimal  : ${decimal.toList}")

  // ── Using range in a for loop ────────────────────────────────────────────
  print("for loop : ")
  for i <- 1 to 5 do print(s"$i ")
  println()
  }
}

