package collections.examples

/** Demonstrates for-comprehensions with every major collection type.
 *  A for-comprehension is syntactic sugar for map / flatMap / filter / foreach.
 */
object ForComprehensionExample {
  def main(args: Array[String]): Unit = {

  // ── Basic for-comprehension (maps to a List) ──────────────────────────────
  val squares = for n <- 1 to 5 yield n * n
  println(s"squares     : $squares")

  // ── With filter guard ─────────────────────────────────────────────────────
  val evens = for n <- 1 to 10 if n % 2 == 0 yield n
  println(s"evens       : $evens")

  // ── Nested generators (like flatMap) ─────────────────────────────────────
  val pairs = for
    x <- 1 to 3
    y <- 1 to 3
    if x != y
  yield (x, y)
  println(s"pairs (x≠y) : $pairs")

  // ── Cartesian product ─────────────────────────────────────────────────────
  val suits  = List("♠", "♥", "♦", "♣")
  val values = List("A", "K", "Q")
  val cards  = for s <- suits; v <- values yield s"$v$s"
  println(s"cards       : $cards")

  // ── With List ─────────────────────────────────────────────────────────────
  val words  = List("hello", "world", "scala")
  val upper  = for w <- words yield w.toUpperCase
  println(s"upper       : $upper")

  // ── With Option (short-circuits on None) ─────────────────────────────────
  val users = Map("alice" -> 30, "bob" -> 25)
  def findAge(name: String): Option[Int] = users.get(name)

  val ageResult1 = for age <- findAge("alice") yield s"Alice is $age"
  val ageResult2 = for age <- findAge("zara")  yield s"Zara is $age"
  println(s"\nOption Some : $ageResult1")
  println(s"Option None : $ageResult2")

  val combined = for
    a <- findAge("alice")
    b <- findAge("bob")
  yield a + b
  println(s"Option sum  : $combined")

  // ── With Either (stops at first Left) ────────────────────────────────────
  def parseInt(s: String): Either[String, Int] =
    s.toIntOption.toRight(s"Not a number: $s")

  val sumE1 = for x <- parseInt("10"); y <- parseInt("20") yield x + y
  val sumE2 = for x <- parseInt("10"); y <- parseInt("xx") yield x + y
  println(s"\nEither ok   : $sumE1")
  println(s"Either fail : $sumE2")

  // ── With Try ──────────────────────────────────────────────────────────────
  import scala.util.Try
  val tryResult = for
    a <- Try("5".toInt)
    b <- Try("3".toInt)
  yield a * b
  println(s"\nTry result  : $tryResult")

  // ── With Set ──────────────────────────────────────────────────────────────
  val setResult = for n <- Set(1, 2, 3); m <- Set(10, 20) yield n * m
  println(s"\nSet result  : $setResult")

  // ── With Map (iterates key-value pairs) ──────────────────────────────────
  val scores   = Map("Alice" -> 90, "Bob" -> 75, "Carol" -> 88)
  val passing  = for (name, score) <- scores if score >= 80 yield name
  println(s"passing     : $passing")

  // ── val definitions inside for ───────────────────────────────────────────
  val processed = for
    n   <- 1 to 5
    sq   = n * n       // local val — no new generator
    if sq > 5
  yield (n, sq)
  println(s"\nval defs    : $processed")

  // ── foreach (no yield = side effects) ────────────────────────────────────
  print("foreach     : ")
  for n <- 1 to 5 do print(s"$n ")
  println()

  // ── Desugaring: for is just map + flatMap + filter ────────────────────────
  val forResult    = for x <- List(1,2,3); y <- List(10,20) if y > 10 yield x * y
  val manualResult = List(1,2,3).flatMap(x => List(10,20).filter(_ > 10).map(y => x * y))
  println(s"\nfor         : $forResult")
  println(s"manual      : $manualResult")
  println(s"equivalent  : ${forResult == manualResult}")
  }
}

