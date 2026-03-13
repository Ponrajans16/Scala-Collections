package collections.examples

/** Dedicated deep-dive: fold, reduce, scan and their variants.
 *
 *  foldLeft / foldRight  – aggregate with an explicit seed value
 *  reduceLeft / reduce   – aggregate without a seed (collection must be non-empty)
 *  scanLeft / scanRight  – like fold but keeps every intermediate result
 */
object FoldReduceScanExample {
  def main(args: Array[String]): Unit = {

  val nums = List(1, 2, 3, 4, 5)

  // ══════════════════════════════════════════════════════════════════
  //  FOLD
  // ══════════════════════════════════════════════════════════════════
  println("=== foldLeft ===")

  // foldLeft processes elements left → right
  val sum     = nums.foldLeft(0)(_ + _)
  val product = nums.foldLeft(1)(_ * _)
  val concat  = nums.foldLeft("")((acc, n) => acc + n.toString)
  println(s"sum        : $sum")
  println(s"product    : $product")
  println(s"concat str : $concat")

  // Build a reversed list with foldLeft
  val reversed = nums.foldLeft(List.empty[Int])((acc, n) => n :: acc)
  println(s"reverse    : $reversed")

  // Count elements with foldLeft
  val countEven = nums.foldLeft(0)((acc, n) => if n % 2 == 0 then acc + 1 else acc)
  println(s"count even : $countEven")

  // Running maximum
  val runningMax = nums.foldLeft(Int.MinValue)(_ max _)
  println(s"max        : $runningMax")

  println("\n=== foldRight ===")
  // foldRight processes right → left (different for non-commutative ops)
  val sumR    = nums.foldRight(0)(_ + _)
  val concatR = nums.foldRight("")((n, acc) => n.toString + acc)
  val listR   = nums.foldRight(List.empty[Int])(_ :: _)  // identity copy
  println(s"sum        : $sumR")
  println(s"concat str : $concatR")
  println(s"list copy  : $listR")

  // ── fold (order not guaranteed – use only with associative ops) ───────────
  println("\n=== fold (parallel-safe) ===")
  val foldSum = nums.fold(0)(_ + _)
  println(s"fold sum   : $foldSum")

  // ── foldLeft vs foldRight with subtraction (non-commutative) ─────────────
  println("\n=== foldLeft vs foldRight difference ===")
  val fl = nums.foldLeft(0)(_ - _)    // ((((0-1)-2)-3)-4)-5 = -15
  val fr = nums.foldRight(0)(_ - _)   // 1-(2-(3-(4-(5-0)))) = 3
  println(s"foldLeft  0 - ... : $fl")
  println(s"foldRight ... - 0 : $fr")

  // ══════════════════════════════════════════════════════════════════
  //  REDUCE
  // ══════════════════════════════════════════════════════════════════
  println("\n=== reduce ===")

  val reduceSum     = nums.reduce(_ + _)
  val reduceMax     = nums.reduce(_ max _)
  val reduceConcat  = List("a", "b", "c").reduce(_ + _)
  println(s"reduce sum    : $reduceSum")
  println(s"reduce max    : $reduceMax")
  println(s"reduce concat : $reduceConcat")

  // reduceLeft / reduceRight (explicit direction)
  val rl = nums.reduceLeft(_ - _)     // (((1-2)-3)-4)-5 = -13
  val rr = nums.reduceRight(_ - _)    // 1-(2-(3-(4-5))) = 3
  println(s"reduceLeft  - : $rl")
  println(s"reduceRight - : $rr")

  // reduceOption – safe version, returns None for empty collection
  val safe  = nums.reduceOption(_ + _)
  val empty = List.empty[Int].reduceOption(_ + _)
  println(s"reduceOption nums : $safe")
  println(s"reduceOption Nil  : $empty")

  // ══════════════════════════════════════════════════════════════════
  //  SCAN
  // ══════════════════════════════════════════════════════════════════
  println("\n=== scanLeft ===")

  // Running totals (prefix sums)
  val runningSum  = nums.scanLeft(0)(_ + _)
  val runningProd = nums.scanLeft(1)(_ * _)
  println(s"prefix sums   : $runningSum")
  println(s"prefix prods  : $runningProd")

  // Running max
  val runningMax2 = nums.scanLeft(Int.MinValue)(_ max _)
  println(s"running max   : $runningMax2")

  // Build cumulative list
  val cumulative = List("a","b","c","d").scanLeft("")(_ + _)
  println(s"cumulative    : $cumulative")

  println("\n=== scanRight ===")

  val suffixSums = nums.scanRight(0)(_ + _)
  println(s"suffix sums   : $suffixSums")

  // ── Practical: word frequency using foldLeft ──────────────────────────────
  println("\n=== Word frequency with foldLeft ===")
  val text  = "the cat sat on the mat the cat"
  val freq  = text.split(" ").foldLeft(Map.empty[String, Int]) { (acc, word) =>
    acc.updated(word, acc.getOrElse(word, 0) + 1)
  }
  freq.toList.sortBy(-_._2).foreach((w, c) => println(s"  $w -> $c"))
  }
}

