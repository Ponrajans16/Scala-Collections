package collections.examples

/** Demonstrates Iterator
 *  An Iterator is a one-shot, stateful pointer over a sequence.
 *  Once an element is consumed it is gone — iterators are NOT reusable.
 */
object IteratorExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val it1 = Iterator(10, 20, 30, 40, 50)
  val it2 = Iterator.from(1)            // infinite iterator from 1
  val it3 = Iterator.continually("!")   // infinite repetition
  val it4 = Iterator.range(1, 6)        // 1 to 5

  // ── Consuming with next / hasNext ─────────────────────────────────────────
  println(s"hasNext: ${it1.hasNext}")
  println(s"next   : ${it1.next()}")
  println(s"next   : ${it1.next()}")
  println(s"remaining toList: ${it1.toList}")  // consumes the rest

  // ── Infinite iterators (must limit!) ─────────────────────────────────────
  println(s"first 5 from 1     : ${it2.take(5).toList}")
  println(s"first 3 '!'        : ${it3.take(3).toList}")
  println(s"range 1-5          : ${it4.toList}")

  // ── Transformations (lazy — no work until consumed) ───────────────────────
  val evens  = Iterator.from(1).filter(_ % 2 == 0).take(5).toList
  val mapped = Iterator.from(1).map(_ * 3).take(5).toList
  println(s"first 5 even       : $evens")
  println(s"first 5 * 3        : $mapped")

  // ── flatMap ───────────────────────────────────────────────────────────────
  val flat = Iterator(1, 2, 3).flatMap(n => Iterator(n, n * 10)).toList
  println(s"flatMap            : $flat")

  // ── zip ───────────────────────────────────────────────────────────────────
  val zipped = Iterator("a", "b", "c").zip(Iterator(1, 2, 3)).toList
  println(s"zipped             : $zipped")

  // ── foreach ───────────────────────────────────────────────────────────────
  print("foreach: ")
  Iterator("x", "y", "z").foreach(v => print(s"$v "))
  println()

  // ── Collecting into a container ───────────────────────────────────────────
  val collected: List[Int]   = Iterator(5, 3, 9).toList
  val buffered : scala.collection.BufferedIterator[Int] = Iterator(1, 2, 3).buffered
  println(s"buffered.head      : ${buffered.head}")   // peek without consuming
  println(s"buffered.next      : ${buffered.next()}")
  println(s"collected          : $collected")
  }
}

