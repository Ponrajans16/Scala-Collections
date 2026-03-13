package collections.examples

/** Demonstrates scala.collection.immutable.Set
 *  Immutable Set stores unique elements with no guaranteed order.
 */
object SetExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val fruits  = Set("apple", "banana", "cherry", "banana")  // duplicates removed
  val nums    = Set(1, 2, 3, 4, 5)
  val empty   = Set.empty[Int]

  println(s"fruits : $fruits")
  println(s"nums   : $nums")
  println(s"empty  : $empty")

  // ── Membership ────────────────────────────────────────────────────────────
  println(s"contains apple  : ${fruits.contains("apple")}")
  println(s"contains grape  : ${fruits("grape")}")  // apply = contains
  println(s"size            : ${fruits.size}")

  // ── Adding / Removing (returns new Set) ──────────────────────────────────
  val added   = fruits + "mango"
  val removed = fruits - "banana"
  val addMany = fruits ++ Set("kiwi", "peach")

  println(s"added   : $added")
  println(s"removed : $removed")
  println(s"addMany : $addMany")

  // ── Set operations ────────────────────────────────────────────────────────
  val a = Set(1, 2, 3, 4)
  val b = Set(3, 4, 5, 6)

  println(s"union       : ${a union b}")
  println(s"intersect   : ${a intersect b}")
  println(s"diff (a - b): ${a diff b}")
  println(s"diff (b - a): ${b diff a}")
  println(s"subsetOf    : ${Set(1,2) subsetOf a}")

  // ── Transformations ───────────────────────────────────────────────────────
  val doubled  = nums.map(_ * 2)
  val filtered = nums.filter(_ > 3)
  val flatMapped = nums.flatMap(n => Set(n, -n))

  println(s"doubled   : $doubled")
  println(s"filtered  : $filtered")
  println(s"flatMapped: $flatMapped")

  // ── Aggregation ───────────────────────────────────────────────────────────
  println(s"sum    : ${nums.sum}")
  println(s"max    : ${nums.max}")
  println(s"forall : ${nums.forall(_ > 0)}")
  println(s"exists : ${nums.exists(_ > 4)}")
  }
}

