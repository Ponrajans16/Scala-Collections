package collections.examples

/** Demonstrates scala.collection.immutable.Map
 *  Immutable Map stores key-value pairs with unique keys.
 */
object MapExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val capitals = Map("France" -> "Paris", "Japan" -> "Tokyo", "India" -> "Delhi")
  val scores   = Map("Alice" -> 95, "Bob" -> 82, "Carol" -> 88)
  val empty    = Map.empty[String, Int]

  println(s"capitals : $capitals")
  println(s"scores   : $scores")

  // ── Accessing ─────────────────────────────────────────────────────────────
  println(s"France capital  : ${capitals("France")}")
  println(s"get UK          : ${capitals.get("UK")}")           // Option[String]
  println(s"getOrElse UK    : ${capitals.getOrElse("UK", "N/A")}")
  println(s"contains France : ${capitals.contains("France")}")
  println(s"keys            : ${capitals.keys.toList}")
  println(s"values          : ${capitals.values.toList}")

  // ── Adding / Removing ─────────────────────────────────────────────────────
  val added    = capitals + ("Germany" -> "Berlin")
  val addMany  = capitals ++ Map("Italy" -> "Rome", "Spain" -> "Madrid")
  val removed  = capitals - "Japan"
  val removeMa = capitals -- List("France", "India")

  println(s"added    : $added")
  println(s"addMany  : $addMany")
  println(s"removed  : $removed")
  println(s"removeMany: $removeMa")

  // ── Updating (returns new Map) ────────────────────────────────────────────
  val updated  = capitals.updated("India", "New Delhi")
  println(s"updated  : $updated")

  // ── Transforming ──────────────────────────────────────────────────────────
  val upperKeys = capitals.map((k, v) => k.toUpperCase -> v)
  val highScore = scores.filter((_, v) => v >= 88)
  val mapped    = scores.view.mapValues(_ + 5).toMap
  val grouped   = scores.groupBy((_, v) => if v >= 90 then "A" else "B")

  println(s"upperKeys  : $upperKeys")
  println(s"highScore  : $highScore")
  println(s"mapped+5   : $mapped")
  println(s"grouped    : $grouped")

  // ── Iterating ─────────────────────────────────────────────────────────────
  println("iterate:")
  for (country, city) <- capitals do println(s"  $country -> $city")

  // ── Folding / Aggregating ─────────────────────────────────────────────────
  val totalScore = scores.values.sum
  val maxScore   = scores.maxBy(_._2)
  println(s"total score : $totalScore")
  println(s"max score   : $maxScore")

  // ── Converting ────────────────────────────────────────────────────────────
  println(s"toList  : ${capitals.toList}")
  println(s"toSeq   : ${capitals.toSeq}")
  }
}

