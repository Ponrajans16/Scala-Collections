package collections.examples

/** Dedicated deep-dive into flatMap across all major collection types.
 *
 *  flatMap(f) = map(f) then flatten
 *  It applies f to every element (f returns a collection) then concatenates
 *  all the resulting collections into one flat result.
 */
object FlatMapExample {
  def main(args: Array[String]): Unit = {

  // ── 1. flatMap on List ────────────────────────────────────────────────────
  println("=== List flatMap ===")

  // Expand each number into itself and its square
  val expanded = List(1, 2, 3, 4).flatMap(n => List(n, n * n))
  println(s"expand (n, n²)   : $expanded")

  // Repeat each element n times
  val repeated = List(1, 2, 3).flatMap(n => List.fill(n)(n))
  println(s"fill n times     : $repeated")

  // Flatten nested lists
  val nested: List[List[Int]] = List(List(1, 2), List(3, 4), List(5))
  val flat1 = nested.flatMap(identity)   // same as .flatten
  println(s"flatten nested   : $flat1")

  // Extract optional values (removing None automatically)
  val mixed = List("1", "abc", "3", "xyz", "5")
  val ints  = mixed.flatMap(_.toIntOption)
  println(s"parse valid ints : $ints")

  // Tokenise sentences into words
  val sentences = List("Hello World", "Scala is Fun", "Learn Collections")
  val words     = sentences.flatMap(_.split(" "))
  println(s"tokenise         : $words")

  // ── 2. flatMap on Option ──────────────────────────────────────────────────
  println("\n=== Option flatMap ===")

  def findUser(id: Int): Option[String]     = if id > 0 then Some(s"User$id") else None
  def findEmail(u: String): Option[String]  = if u.startsWith("User") then Some(s"$u@mail.com") else None

  val email1 = findUser(1).flatMap(findEmail)
  val email2 = findUser(-1).flatMap(findEmail)
  println(s"found email  : $email1")
  println(s"missing email: $email2")

  // Chain multiple Options
  val result = Some("  42  ").flatMap(s => s.trim.toIntOption).flatMap(n => if n > 0 then Some(n * 2) else None)
  println(s"chain Some   : $result")

  // ── 3. flatMap on Either ──────────────────────────────────────────────────
  println("\n=== Either flatMap ===")

  def parseAge(s: String): Either[String, Int] =
    s.toIntOption.toRight(s"'$s' is not a number")

  def validateAge(n: Int): Either[String, Int] =
    if n >= 0 && n <= 150 then Right(n) else Left(s"Age $n is out of range")

  val age1 = parseAge("25").flatMap(validateAge)
  val age2 = parseAge("abc").flatMap(validateAge)
  val age3 = parseAge("200").flatMap(validateAge)
  println(s"valid age    : $age1")
  println(s"parse error  : $age2")
  println(s"range error  : $age3")

  // ── 4. flatMap on Try ─────────────────────────────────────────────────────
  println("\n=== Try flatMap ===")

  import scala.util.Try
  def readInt(s: String): Try[Int]      = Try(s.toInt)
  def safeSqrt(n: Int): Try[Double]     = Try { require(n >= 0); math.sqrt(n) }

  println(s"sqrt(16)     : ${readInt("16").flatMap(safeSqrt)}")
  println(s"sqrt(bad)    : ${readInt("bad").flatMap(safeSqrt)}")
  println(s"sqrt(-1)     : ${readInt("-1").flatMap(safeSqrt)}")

  // ── 5. flatMap on Vector ──────────────────────────────────────────────────
  println("\n=== Vector flatMap ===")

  val v = Vector(1, 2, 3)
  val vFlat = v.flatMap(n => Vector(n, -n))
  println(s"Vector flatMap: $vFlat")

  // ── 6. flatMap on Set ─────────────────────────────────────────────────────
  println("\n=== Set flatMap ===")

  val factors = Set(4, 6).flatMap(n => (1 to n).filter(n % _ == 0).toSet)
  println(s"all factors  : $factors")

  // ── 7. flatMap on Map (values) ────────────────────────────────────────────
  println("\n=== Map flatMap ===")

  val catalog = Map("fruits" -> List("apple","banana"), "vegs" -> List("carrot","pea"))
  val allItems = catalog.flatMap { (_, items) => items.map(_.toUpperCase) }
  println(s"all items    : $allItems")

  // ── 8. flatMap vs map + flatten ───────────────────────────────────────────
  println("\n=== flatMap == map + flatten ===")

  val via_flatMap = List(1, 2, 3).flatMap(n => List(n, n * 10))
  val via_map     = List(1, 2, 3).map(n => List(n, n * 10)).flatten
  println(s"flatMap : $via_flatMap")
  println(s"map+flat: $via_map")
  println(s"equal?  : ${via_flatMap == via_map}")

  // ── 9. for-comprehension is flatMap sugar ────────────────────────────────
  println("\n=== for-comprehension desugars to flatMap ===")

  val forResult    = for x <- List(1,2,3); y <- List(0,1) yield x + y
  val manualResult = List(1,2,3).flatMap(x => List(0,1).map(y => x + y))
  println(s"for    : $forResult")
  println(s"manual : $manualResult")
  println(s"equal? : ${forResult == manualResult}")
  }
}

