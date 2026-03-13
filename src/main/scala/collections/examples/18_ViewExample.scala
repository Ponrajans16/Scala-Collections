package collections.examples

/** Demonstrates collection Views
 *  A View is a lazy wrapper around a collection.
 *  Transformations (map, filter …) are NOT applied until the view is forced.
 *  Useful for avoiding unnecessary intermediate collections.
 */
object ViewExample {
  def main(args: Array[String]): Unit = {

  // ── Creating a view ───────────────────────────────────────────────────────
  val list = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
  val view = list.view             // no computation yet

  // ── Lazy transformations ──────────────────────────────────────────────────
  val lazyPipeline = list.view
    .filter(_ % 2 == 0)           // even numbers
    .map(_ * 10)                   // multiply
    .take(3)                       // take first 3

  // Force the view to execute all steps at once
  println(s"view forced to List  : ${lazyPipeline.toList}")
  println(s"view forced to Vector: ${lazyPipeline.toVector}")

  // ── No intermediate collections ───────────────────────────────────────────
  // Eager: creates three intermediate Lists
  val eager = list.filter(_ % 2 == 0).map(_ * 10).take(3)
  // Lazy: only one pass, one output List
  val lazy_ = list.view.filter(_ % 2 == 0).map(_ * 10).take(3).toList
  println(s"eager: $eager")
  println(s"lazy : $lazy_")

  // ── View on Vector ────────────────────────────────────────────────────────
  val vec = Vector.tabulate(100)(i => i + 1)
  val result = vec.view.filter(_ % 3 == 0).map(_ * 2).take(5).toList
  println(s"every 3rd x2 (first 5): $result")

  // ── View on Array (mutable view) ──────────────────────────────────────────
  val arr   = Array(10, 20, 30, 40, 50)
  val arrView = arr.view.slice(1, 4)   // view over indices 1,2,3
  println(s"array view slice: ${arrView.toList}")

  // ── View on Map ───────────────────────────────────────────────────────────
  val map = Map("a" -> 1, "b" -> 2, "c" -> 3, "d" -> 4)
  val mapView = map.view.filterKeys(k => k > "b").mapValues(_ * 100)
  println(s"map view forced : ${mapView.toMap}")

  // ── view vs iterator ──────────────────────────────────────────────────────
  // A view can be re-used (materialise multiple times); an iterator is one-shot
  println(s"reuse view 1: ${lazyPipeline.toList}")
  println(s"reuse view 2: ${lazyPipeline.toList}")  // works fine
  }
}

