package collections.examples

import scala.util.{Failure, Success, Try}

/** Demonstrates scala.util.Try[T]
 *  Try wraps a computation that may throw an exception.
 *  Success(value) if the computation succeeds, Failure(exception) if it throws.
 */
object TryExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val success: Try[Int]    = Try(42)
  val failure: Try[Int]    = Try(throw new RuntimeException("Oops!"))
  val divOk:   Try[Int]    = Try(10 / 2)
  val divFail: Try[Int]    = Try(10 / 0)

  println(s"success   : $success")
  println(s"failure   : $failure")
  println(s"divOk     : $divOk")
  println(s"divFail   : $divFail")
  println(s"isSuccess : ${success.isSuccess}")
  println(s"isFailure : ${failure.isFailure}")

  // ── Safe parsing using Try ────────────────────────────────────────────────
  def parseInt(s: String): Try[Int] = Try(s.toInt)

  println(s"\nparseInt(\"42\")  : ${parseInt("42")}")
  println(s"parseInt(\"abc\") : ${parseInt("abc")}")

  // ── map (transforms Success, skips Failure) ───────────────────────────────
  val doubled   = success.map(_ * 2)
  val unchanged = failure.map(_ * 2)
  println(s"\nsuccess.map *2  : $doubled")
  println(s"failure.map *2  : $unchanged")

  // ── flatMap (chaining Try operations) ────────────────────────────────────
  def safeDivide(a: Int, b: Int): Try[Double] = Try(a.toDouble / b)

  val chain1 = parseInt("20").flatMap(n => safeDivide(n, 4))
  val chain2 = parseInt("xyz").flatMap(n => safeDivide(n, 4))
  val chain3 = parseInt("20").flatMap(n => safeDivide(n, 0))
  println(s"\nchain 20/4      : $chain1")
  println(s"chain xyz/4     : $chain2")
  println(s"chain 20/0      : $chain3")

  // ── for-comprehension with Try ────────────────────────────────────────────
  val result = for
    a <- parseInt("10")
    b <- parseInt("5")
    c <- safeDivide(a, b)
  yield c * 100

  println(s"\nfor comp result : $result")

  // ── Pattern matching ──────────────────────────────────────────────────────
  def describe(t: Try[Int]): String = t match
    case Success(v) => s"Got value: $v"
    case Failure(e) => s"Got error: ${e.getMessage}"

  println(s"\ndescribe success: ${describe(success)}")
  println(s"describe failure: ${describe(failure)}")

  // ── recover / recoverWith ─────────────────────────────────────────────────
  val recovered = failure.recover { case _: RuntimeException => -1 }
  println(s"\nrecover         : $recovered")

  val recoveredWith = parseInt("abc").recoverWith {
    case _: NumberFormatException => Try(0)
  }
  println(s"recoverWith     : $recoveredWith")

  // ── getOrElse / orElse ────────────────────────────────────────────────────
  println(s"\ngetOrElse ok    : ${success.getOrElse(-1)}")
  println(s"getOrElse fail  : ${failure.getOrElse(-1)}")
  println(s"orElse fail     : ${failure.orElse(Try(999))}")

  // ── toOption / toEither ───────────────────────────────────────────────────
  println(s"\ntoOption success: ${success.toOption}")
  println(s"toOption failure: ${failure.toOption}")
  println(s"toEither success: ${success.toEither}")
  println(s"toEither failure: ${failure.toEither}")

  // ── Collecting successes from a list ─────────────────────────────────────
  val inputs = List("1", "two", "3", "four", "5")
  val tries  = inputs.map(parseInt)
  val successes = tries.collect { case Success(n) => n }
  val failures  = tries.collect { case Failure(e) => e.getMessage }
  println(s"\nsuccesses : $successes")
  println(s"failures  : $failures")
  }
}

