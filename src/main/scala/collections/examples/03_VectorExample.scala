package collections.examples

/** Demonstrates scala.collection.immutable.Vector
 *  Vector is an immutable indexed sequence with effectively O(1) random access.
 *  Prefer Vector over List when you need fast access at arbitrary indices.
 */
object VectorExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val colors  = Vector("red", "green", "blue")
  val nums    = Vector(10, 20, 30, 40, 50)
  val empty   = Vector.empty[String]
  val filled  = Vector.fill(3)(0)        // Vector(0, 0, 0)
  val tabular = Vector.tabulate(5)(i => i * i)  // squares

  println(s"colors  : $colors")
  println(s"nums    : $nums")
  println(s"filled  : $filled")
  println(s"tabular : $tabular")

  // ── Random access (O(1) effectively) ─────────────────────────────────────
  println(s"index 0 : ${colors(0)}")
  println(s"index 2 : ${colors(2)}")
  println(s"last    : ${nums.last}")

  // ── Functional updates (returns new Vector) ───────────────────────────────
  val updated = colors.updated(1, "yellow")
  println(s"updated : $updated")       // original unchanged
  println(s"original: $colors")

  // ── Append / Prepend ──────────────────────────────────────────────────────
  val appended  = colors :+ "purple"
  val prepended = "white" +: colors
  val concat    = colors ++ Vector("cyan", "magenta")

  println(s"appended : $appended")
  println(s"prepended: $prepended")
  println(s"concat   : $concat")

  // ── Slicing ───────────────────────────────────────────────────────────────
  println(s"take 2  : ${nums.take(2)}")
  println(s"drop 2  : ${nums.drop(2)}")
  println(s"slice   : ${nums.slice(1, 4)}")

  // ── Transformations ───────────────────────────────────────────────────────
  val doubled   = nums.map(_ * 2)
  val filtered  = nums.filter(_ > 25)
  val sorted    = Vector(5, 3, 8, 1).sorted
  val flattened = Vector(Vector(1, 2), Vector(3, 4)).flatten

  println(s"doubled  : $doubled")
  println(s"filtered : $filtered")
  println(s"sorted   : $sorted")
  println(s"flattened: $flattened")

  // ── Aggregation ───────────────────────────────────────────────────────────
  println(s"sum      : ${nums.sum}")
  println(s"max      : ${nums.max}")
  println(s"foldLeft : ${nums.foldLeft(0)(_ + _)}")
  }
}

