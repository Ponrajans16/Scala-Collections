package collections.examples

/** Demonstrates scala.util.Either[L, R]
 *  Either represents a value of one of two possible types.
 *  By convention: Right = success value, Left = error/failure value.
 */
object EitherExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val right: Either[String, Int] = Right(42)
  val left:  Either[String, Int] = Left("Something went wrong")

  println(s"right       : $right")
  println(s"left        : $left")
  println(s"isRight     : ${right.isRight}")
  println(s"isLeft      : ${left.isLeft}")

  // ── Safe division returning Either ───────────────────────────────────────
  def divide(a: Int, b: Int): Either[String, Double] =
    if b == 0 then Left("Division by zero")
    else Right(a.toDouble / b)

  println(s"\ndivide(10,2): ${divide(10, 2)}")
  println(s"divide(10,0): ${divide(10, 0)}")

  // ── map (only transforms the Right side) ─────────────────────────────────
  val doubled = right.map(_ * 2)
  val unchanged = left.map(_ * 2)          // Left passes through untouched
  println(s"\nright.map *2   : $doubled")
  println(s"left.map *2    : $unchanged")

  // ── left.map (transforms the Left side) ──────────────────────────────────
  val errorUpper = left.left.map(_.toUpperCase)
  println(s"left.left.map  : $errorUpper")

  // ── flatMap (chaining Either operations) ─────────────────────────────────
  def parseInt(s: String): Either[String, Int] =
    s.toIntOption.toRight(s"'$s' is not a valid integer")

  def safeSquareRoot(n: Int): Either[String, Double] =
    if n < 0 then Left(s"Cannot take sqrt of negative $n")
    else Right(math.sqrt(n))

  val chain1 = parseInt("25").flatMap(safeSquareRoot)
  val chain2 = parseInt("abc").flatMap(safeSquareRoot)
  val chain3 = parseInt("-4").flatMap(safeSquareRoot)
  println(s"\nparse+sqrt(25) : $chain1")
  println(s"parse+sqrt(abc): $chain2")
  println(s"parse+sqrt(-4) : $chain3")

  // ── for-comprehension with Either ────────────────────────────────────────
  val result = for
    a <- parseInt("10")
    b <- parseInt("5")
    c <- divide(a, b).map(_.toInt)
  yield a + b + c

  println(s"\nfor comprehension: $result")

  // ── Pattern matching ──────────────────────────────────────────────────────
  def describe(e: Either[String, Int]): String = e match
    case Right(n) => s"Success: $n"
    case Left(msg) => s"Error: $msg"

  println(s"\ndescribe right  : ${describe(right)}")
  println(s"describe left   : ${describe(left)}")

  // ── fold (handle both sides at once) ─────────────────────────────────────
  val folded = right.fold(err => s"Error: $err", n => s"Value: $n")
  println(s"\nfold right      : $folded")
  println(s"fold left       : ${left.fold(err => s"Error: $err", n => s"Value: $n")}")

  // ── getOrElse / orElse ────────────────────────────────────────────────────
  println(s"\ngetOrElse right : ${right.getOrElse(-1)}")
  println(s"getOrElse left  : ${left.getOrElse(-1)}")
  println(s"orElse left     : ${left.orElse(Right(0))}")

  // ── toOption ──────────────────────────────────────────────────────────────
  println(s"\ntoOption right  : ${right.toOption}")
  println(s"toOption left   : ${left.toOption}")

  // ── Collecting only Rights from a list ───────────────────────────────────
  val results: List[Either[String, Int]] =
    List("1", "two", "3", "four", "5").map(parseInt)
  val (errors, successes) = results.partitionMap(identity)
  println(s"\nerrors    : $errors")
  println(s"successes : $successes")
  }
}

