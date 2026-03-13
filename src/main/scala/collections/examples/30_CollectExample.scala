package collections.examples

/** Dedicated deep-dive: collect, collectFirst, partitionMap, and withFilter.
 *
 *  collect        – like map + filter using a PartialFunction
 *  collectFirst   – returns the first match wrapped in Option
 *  partitionMap   – splits a collection into two via Either
 *  withFilter     – lazy filter (no intermediate collection, used in for-comps)
 */
object CollectExample {
  def main(args: Array[String]): Unit = {

  // ══════════════════════════════════════════════════════════════════
  //  collect
  // ══════════════════════════════════════════════════════════════════
  println("=== collect ===")

  val mixed: List[Any] = List(1, "two", 3.0, "four", 5, true, 7)

  // Extract only integers
  val ints = mixed.collect { case n: Int => n }
  println(s"only Ints       : $ints")

  // Extract only strings and transform
  val strings = mixed.collect { case s: String => s.toUpperCase }
  println(s"only Strings    : $strings")

  // collect with a guard
  val bigInts = mixed.collect { case n: Int if n > 3 => n * 10 }
  println(s"Int > 3, *10    : $bigInts")

  // Equivalent to filter + map (but more concise and one-pass)
  val manual = mixed.filter(_.isInstanceOf[Int]).map(_.asInstanceOf[Int])
  println(s"filter+map equiv: $manual")
  println(s"same result?    : ${ints == manual}")

  // collect on a List of Options – unwrap Some values
  val opts: List[Option[Int]] = List(Some(1), None, Some(3), None, Some(5))
  val defined = opts.collect { case Some(n) => n }
  println(s"unwrap Some     : $defined")

  // collect on Map entries
  val scores = Map("Alice" -> 95, "Bob" -> 60, "Carol" -> 88, "Dave" -> 55)
  val passed = scores.collect { case (name, s) if s >= 70 => s"$name: $s" }
  println(s"passed          : $passed")

  // ── collect with sealed trait / case class ────────────────────────────────
  println("\n=== collect with ADT ===")

  sealed trait Shape
  case class Circle(radius: Double)          extends Shape
  case class Rectangle(width: Double, height: Double) extends Shape
  case class Triangle(base: Double, height: Double)   extends Shape

  val shapes: List[Shape] = List(
    Circle(5), Rectangle(4, 6), Circle(3), Triangle(3, 4), Rectangle(2, 8)
  )

  val circleAreas    = shapes.collect { case Circle(r)        => math.Pi * r * r }
  val rectPerimeters = shapes.collect { case Rectangle(w, h)  => 2 * (w + h) }
  println(s"circle areas     : ${circleAreas.map(a => f"$a%.2f")}")
  println(s"rect perimeters  : $rectPerimeters")

  // ══════════════════════════════════════════════════════════════════
  //  collectFirst
  // ══════════════════════════════════════════════════════════════════
  println("\n=== collectFirst ===")

  val firstInt    = mixed.collectFirst { case n: Int => n }
  val firstBigInt = mixed.collectFirst { case n: Int if n > 4 => n }
  val firstDouble = mixed.collectFirst { case d: Double => d }
  val noMatch     = mixed.collectFirst { case _: Long  => "long!" }

  println(s"first Int       : $firstInt")
  println(s"first Int > 4   : $firstBigInt")
  println(s"first Double    : $firstDouble")
  println(s"no match        : $noMatch")

  // ══════════════════════════════════════════════════════════════════
  //  partitionMap
  // ══════════════════════════════════════════════════════════════════
  println("\n=== partitionMap ===")

  // Split strings into parse-errors (Left) and valid ints (Right)
  def tryParse(s: String): Either[String, Int] =
    s.toIntOption.toRight(s"'$s' is not a number")

  val inputs = List("1", "abc", "3", "xyz", "5", "6", "!!")
  val (errors, successes) = inputs.partitionMap(tryParse)
  println(s"errors    : $errors")
  println(s"successes : $successes")

  // Split shapes into circles and non-circles
  val (circles, others) = shapes.partitionMap {
    case c: Circle => Left(c)
    case s         => Right(s)
  }
  println(s"circles   : $circles")
  println(s"others    : $others")

  // ══════════════════════════════════════════════════════════════════
  //  withFilter (lazy filter – no intermediate collection)
  // ══════════════════════════════════════════════════════════════════
  println("\n=== withFilter ===")

  // withFilter + map (one-pass, no intermediate filtered list)
  val result = List(1,2,3,4,5,6).withFilter(_ % 2 == 0).map(_ * 10)
  println(s"withFilter+map  : $result")

  // withFilter is what for-comprehension guards desugar to
  val forResult = for n <- List(1,2,3,4,5,6) if n % 2 == 0 yield n * 10
  println(s"for (equivalent): $forResult")
  println(s"same?           : ${result == forResult}")

  // withFilter + foreach (side effects on filtered elements)
  print("withFilter print: ")
  List(1,2,3,4,5).withFilter(_ > 3).foreach(n => print(s"$n "))
  println()
  }
}

