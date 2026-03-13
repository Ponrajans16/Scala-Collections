package collections.examples

/** Demonstrates Option as a collection
 *  Option[A] is either Some(a) or None — a safe container for nullable values.
 *  It supports the same map/filter/flatMap/foreach operations as collections.
 */
object OptionExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val some: Option[String] = Some("Scala")
  val none: Option[String] = None
  val fromNull: Option[String] = Option(null)     // becomes None
  val fromValue: Option[Int]   = Option(42)       // Some(42)

  println(s"some       : $some")
  println(s"none       : $none")
  println(s"fromNull   : $fromNull")
  println(s"fromValue  : $fromValue")

  // ── Checking ──────────────────────────────────────────────────────────────
  println(s"isDefined  : ${some.isDefined}")
  println(s"isEmpty    : ${none.isEmpty}")
  println(s"nonEmpty   : ${some.nonEmpty}")

  // ── Extracting safely ─────────────────────────────────────────────────────
  println(s"get            : ${some.get}")             // throws if None — avoid
  println(s"getOrElse      : ${none.getOrElse("N/A")}")
  println(s"orElse         : ${none.orElse(Some("fallback"))}")
  println(s"orNull         : ${none.orNull}")

  // ── Transforming (map / flatMap / filter) ─────────────────────────────────
  val upper  = some.map(_.toUpperCase)
  val length = some.map(_.length)
  val noShort = some.filter(_.length > 10)        // None (length <= 10)
  val nested: Option[Option[Int]] = Some(Some(99))
  val flat   = nested.flatten                     // Some(99)

  println(s"map upper  : $upper")
  println(s"map length : $length")
  println(s"filter     : $noShort")
  println(s"flatten    : $flat")

  // ── flatMap for chaining optional operations ─────────────────────────────
  val users = Map("alice" -> "alice@example.com", "bob" -> "bob@example.com")
  def findUser(name: String): Option[String]  = users.get(name)
  def extractDomain(email: String): Option[String] =
    email.split("@").lastOption

  val domain = findUser("alice").flatMap(extractDomain)
  println(s"alice domain       : $domain")
  println(s"unknown domain     : ${findUser("zara").flatMap(extractDomain)}")

  // ── foreach (runs side effect only if Some) ───────────────────────────────
  some.foreach(v => println(s"foreach Some  : $v"))
  none.foreach(v => println(s"foreach None  : $v"))   // never prints

  // ── fold ─────────────────────────────────────────────────────────────────
  val result = some.fold("nothing")(v => s"got: $v")
  println(s"fold : $result")

  // ── Pattern matching ──────────────────────────────────────────────────────
  def greet(opt: Option[String]): String = opt match
    case Some(name) => s"Hello, $name!"
    case None       => "Hello, stranger!"

  println(greet(some))
  println(greet(none))

  // ── Option in for-comprehension ───────────────────────────────────────────
  val a: Option[Int] = Some(10)
  val b: Option[Int] = Some(20)
  val c: Option[Int] = None

  val sum1 = for x <- a; y <- b yield x + y    // Some(30)
  val sum2 = for x <- a; y <- c yield x + y    // None

  println(s"for Some + Some : $sum1")
  println(s"for Some + None : $sum2")
  }
}

