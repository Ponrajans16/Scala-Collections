package collections.examples

import scala.collection.immutable.Queue
import scala.collection.mutable

/** Demonstrates immutable Queue and mutable Queue (FIFO)
 *  Queue follows First-In-First-Out ordering.
 *  Immutable Queue uses a pair of lists for amortised O(1) enqueue/dequeue.
 */
object QueueExample {
  def main(args: Array[String]): Unit = {

  // ── Immutable Queue ───────────────────────────────────────────────────────
  println("=== Immutable Queue ===")
  val q1 = Queue(10, 20, 30)
  println(s"initial : $q1")

  // Enqueue (returns new Queue)
  val q2 = q1.enqueue(40)
  val q3 = q2.enqueueAll(List(50, 60))
  println(s"enqueue 40    : $q2")
  println(s"enqueueAll    : $q3")

  // Dequeue (returns (element, remainingQueue))
  val (first, rest) = q3.dequeue
  println(s"dequeue first : $first")
  println(s"remaining     : $rest")

  // Peek without removing
  println(s"front (head)  : ${q3.head}")
  println(s"front (front) : ${q3.front}")
  println(s"size          : ${q3.size}")
  println(s"isEmpty       : ${Queue.empty[Int].isEmpty}")

  // ── Mutable Queue ─────────────────────────────────────────────────────────
  println("\n=== Mutable Queue ===")
  val mq = mutable.Queue(1, 2, 3)
  println(s"initial : $mq")

  // Enqueue
  mq.enqueue(4)
  mq.enqueueAll(List(5, 6))
  println(s"after enqueue  : $mq")

  // Dequeue removes in-place
  val removed = mq.dequeue()
  println(s"dequeued : $removed")
  println(s"remaining: $mq")

  // Peek
  println(s"head   : ${mq.head}")
  println(s"front  : ${mq.front}")

  // Drain all
  print("drain all: ")
  while mq.nonEmpty do print(s"${mq.dequeue()} ")
  println()

  // ── Common operations ─────────────────────────────────────────────────────
  val qOps = mutable.Queue.from(1 to 6)
  println(s"\nmap    : ${qOps.map(_ * 10)}")
  println(s"filter : ${qOps.filter(_ % 2 == 0)}")
  }
}

