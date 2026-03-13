package collections.examples

import scala.collection.mutable

/** Demonstrates mutable.Stack (LIFO) and mutable.PriorityQueue (heap)
 *  Stack         – Last-In-First-Out. push to top, pop from top.
 *  PriorityQueue – Elements dequeued in priority order (max by default).
 */
object StackAndPriorityQueueExample {
  def main(args: Array[String]): Unit = {

  // ── Mutable Stack ─────────────────────────────────────────────────────────
  println("=== Mutable Stack ===")
  val stack = mutable.Stack[String]()

  // Push elements
  stack.push("first")
  stack.push("second")
  stack.push("third")
  stack.pushAll(List("fourth", "fifth"))
  println(s"after pushes : $stack")

  // Peek top without removing
  println(s"top (head) : ${stack.head}")

  // Pop removes from top (LIFO)
  println(s"pop: ${stack.pop()}")
  println(s"pop: ${stack.pop()}")
  println(s"remaining  : $stack")

  // Iterate (top to bottom)
  print("iterate: ")
  stack.foreach(e => print(s"$e "))
  println()

  // ── PriorityQueue (max-heap by default) ───────────────────────────────────
  println("\n=== Mutable PriorityQueue (max-heap) ===")
  val pq = mutable.PriorityQueue(3, 1, 4, 1, 5, 9, 2, 6)
  println(s"initial (heap order): $pq")
  println(s"head (max)           : ${pq.head}")

  print("dequeue order: ")
  while pq.nonEmpty do print(s"${pq.dequeue()} ")
  println()

  // ── PriorityQueue with custom ordering (min-heap) ─────────────────────────
  println("\n=== Mutable PriorityQueue (min-heap) ===")
  val minPq = mutable.PriorityQueue(3, 1, 4, 1, 5)(using Ordering[Int].reverse)
  println(s"head (min): ${minPq.head}")

  print("min-heap order: ")
  while minPq.nonEmpty do print(s"${minPq.dequeue()} ")
  println()

  // ── PriorityQueue with case class ────────────────────────────────────────
  println("\n=== PriorityQueue with Task priority ===")
  case class Task(name: String, priority: Int)
  given Ordering[Task] = Ordering.by(_.priority)

  val tasks = mutable.PriorityQueue(
    Task("low",    1),
    Task("high",   9),
    Task("medium", 5),
    Task("urgent", 10)
  )
  print("tasks by priority: ")
  while tasks.nonEmpty do print(s"${tasks.dequeue().name} ")
  println()
  }
}

