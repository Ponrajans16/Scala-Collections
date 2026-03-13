package collections.examples

/** Demonstrates Tuples (Tuple1 – Tuple4) and named tuples (Scala 3)
 *  A Tuple groups a fixed number of values, each with its own type.
 *  Tuples are immutable and support structural decomposition.
 */
object TupleExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val pair:   (Int, String)        = (1, "Scala")
  val triple: (String, Int, Boolean) = ("Alice", 30, true)
  val quad:   (Int, Int, Int, Int) = (10, 20, 30, 40)

  println(s"pair   : $pair")
  println(s"triple : $triple")
  println(s"quad   : $quad")

  // ── Accessing elements ────────────────────────────────────────────────────
  println(s"pair._1  : ${pair._1}")
  println(s"pair._2  : ${pair._2}")
  println(s"triple._3: ${triple._3}")

  // ── Destructuring / pattern match ────────────────────────────────────────
  val (id, name) = pair
  println(s"destructured id=$id  name=$name")

  val (user, age, active) = triple
  println(s"destructured user=$user  age=$age  active=$active")

  // ── Tuples in a List ──────────────────────────────────────────────────────
  val people = List(("Alice", 30), ("Bob", 25), ("Carol", 35))
  people.foreach { (n, a) => println(s"  $n is $a years old") }

  // ── map over a list of tuples ─────────────────────────────────────────────
  val greetings = people.map { (n, _) => s"Hello, $n!" }
  println(s"greetings: $greetings")

  // ── sortBy tuple field ────────────────────────────────────────────────────
  val byAge   = people.sortBy(_._2)
  val byName  = people.sortBy(_._1)
  println(s"by age  : $byAge")
  println(s"by name : $byName")

  // ── Tuple as Map entry ────────────────────────────────────────────────────
  val mapFromTuples: Map[String, Int] = Map.from(people.map((n, a) => n -> a))
  println(s"map from tuples: $mapFromTuples")

  // ── Swap a Tuple2 ─────────────────────────────────────────────────────────
  val swapped = pair.swap
  println(s"pair swapped: $swapped")

  // ── Tuple.fromArray / Tuple.fromIArray ────────────────────────────────────
  val t = Tuple.fromArray(Array(1, 2, 3))
  println(s"fromArray: $t")

  // ── Named tuples (Scala 3.7+) ─────────────────────────────────────────────
  type Point = (x: Int, y: Int)
  val p: Point = (x = 10, y = 20)
  println(s"\nNamed tuple point : $p")
  println(s"point.x           : ${p.x}")
  println(s"point.y           : ${p.y}")

  type Person = (name: String, age: Int, active: Boolean)
  val alice: Person = (name = "Alice", age = 30, active = true)
  println(s"Named person      : $alice")
  println(s"alice.name        : ${alice.name}")
  println(s"alice.age         : ${alice.age}")

  // Named tuple in a list
  val staff: List[Person] = List(
    (name = "Bob",   age = 25, active = true),
    (name = "Carol", age = 35, active = false)
  )
  val activeStaff = staff.filter(_.active).map(_.name)
  println(s"Active staff      : $activeStaff")
  }
}

