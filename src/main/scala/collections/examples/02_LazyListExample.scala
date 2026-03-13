package collections.examples

/** Demonstrates scala.collection.immutable.LazyList
 *  LazyList evaluates elements lazily (on demand) and memoises them.
 *  Ideal for potentially-infinite or expensive sequences.
 */
object LazyListExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val naturals: LazyList[Int] = LazyList.from(1)         // infinite stream
  val evens   : LazyList[Int] = LazyList.iterate(2)(_ + 2)
  val finite  : LazyList[Int] = LazyList(10, 20, 30)

  // Laziness: nothing is evaluated beyond the first element yet
  println(s"finite         : $finite")

  // ── Taking / slicing ──────────────────────────────────────────────────────
  println(s"first 5 naturals: ${naturals.take(5).toList}")
  println(s"first 5 evens   : ${evens.take(5).toList}")

  // ── Transformations stay lazy ─────────────────────────────────────────────
  val squares = naturals.map(n => n * n)
  println(s"first 6 squares : ${squares.take(6).toList}")

  val divisBy3 = naturals.filter(_ % 3 == 0)
  println(s"first 5 div by 3: ${divisBy3.take(5).toList}")

  // ── flatMap ───────────────────────────────────────────────────────────────
  val pairs = naturals.take(3).flatMap(n => LazyList(n, n * 100)).toList
  println(s"flatMap pairs   : $pairs")

  // ── Fibonacci via zipWith ─────────────────────────────────────────────────
  lazy val fibs: LazyList[BigInt] =
    BigInt(0) #:: BigInt(1) #:: fibs.zip(fibs.tail).map(_ + _)
  println(s"first 10 fibs   : ${fibs.take(10).toList}")

  // ── Standard collection ops ───────────────────────────────────────────────
  println(s"finite head     : ${finite.head}")
  println(s"finite size     : ${finite.size}")
  println(s"finite contains : ${finite.contains(20)}")
  }
}

