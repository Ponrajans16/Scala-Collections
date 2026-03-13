package collections.examples

/** Demonstrates String as a collection (String implements Seq[Char])
 *  All standard Seq operations work on String in Scala.
 */
object StringAsCollectionExample {
  def main(args: Array[String]): Unit = {

  val s = "Hello, Scala!"

  // ── Treating String like a Seq[Char] ──────────────────────────────────────
  println(s"length     : ${s.length}")
  println(s"head       : ${s.head}")
  println(s"last       : ${s.last}")
  println(s"charAt 7   : ${s.charAt(7)}")
  println(s"apply(7)   : ${s(7)}")

  // ── Iterating ─────────────────────────────────────────────────────────────
  print("chars: ")
  s.take(5).foreach(c => print(s"$c "))
  println()

  // ── filter / filterNot ────────────────────────────────────────────────────
  val lettersOnly = s.filter(_.isLetter)
  val noVowels    = s.filterNot("aeiouAEIOU".contains(_))
  println(s"letters only: $lettersOnly")
  println(s"no vowels   : $noVowels")

  // ── map ───────────────────────────────────────────────────────────────────
  val upperChars: String = s.map(_.toUpper)
  val digits:     String = "a1b2c3".map(c => if c.isDigit then c else '_')
  println(s"toUpper    : $upperChars")
  println(s"digits     : $digits")

  // ── flatMap ───────────────────────────────────────────────────────────────
  val repeated: String = "abc".flatMap(c => s"$c$c")  // "aabbcc"
  println(s"flatMap    : $repeated")

  // ── groupBy ───────────────────────────────────────────────────────────────
  val grouped = "programming".groupBy(identity).map((k, v) => k -> v.length)
  println(s"char freq  : ${grouped.toList.sortBy(_._1)}")

  // ── sorted / distinct ─────────────────────────────────────────────────────
  val sortedChars = "scala".sorted
  val distinct    = "mississippi".distinct
  println(s"sorted     : $sortedChars")
  println(s"distinct   : $distinct")

  // ── take / drop / slice ───────────────────────────────────────────────────
  println(s"take 5     : ${s.take(5)}")
  println(s"drop 7     : ${s.drop(7)}")
  println(s"slice 7-12 : ${s.slice(7, 12)}")

  // ── contains / startsWith / endsWith ─────────────────────────────────────
  println(s"contains   : ${s.contains("Scala")}")
  println(s"startsWith : ${s.startsWith("Hello")}")
  println(s"endsWith   : ${s.endsWith("!")}")

  // ── split and mkString ────────────────────────────────────────────────────
  val csv    = "one,two,three,four"
  val parts  = csv.split(",").toList
  val joined = parts.mkString(" | ")
  println(s"split     : $parts")
  println(s"mkString  : $joined")

  // ── zip with another collection ───────────────────────────────────────────
  val zipped = "abc".zip(List(1, 2, 3))
  println(s"zip       : $zipped")

  // ── count ─────────────────────────────────────────────────────────────────
  val vowelCount = s.count("aeiouAEIOU".contains(_))
  println(s"vowels    : $vowelCount")

  // ── foldLeft to reverse a string ─────────────────────────────────────────
  val reversed = s.foldLeft("")((acc, c) => c +: acc)
  println(s"reversed  : $reversed")

  // ── collect (partial function on Char) ───────────────────────────────────
  val digits2: String = "a1b2c3d4".collect { case c if c.isDigit => c }
  println(s"collect digits: $digits2")
  }
}

