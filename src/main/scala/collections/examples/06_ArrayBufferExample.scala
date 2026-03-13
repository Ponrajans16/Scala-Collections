package collections.examples

import scala.collection.mutable.ArrayBuffer

/** Demonstrates scala.collection.mutable.ArrayBuffer
 *  ArrayBuffer is the go-to mutable, resizable, indexed sequence.
 *  Think of it as Scala's ArrayList.
 */
object ArrayBufferExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val buf = ArrayBuffer(1, 2, 3)
  val empty: ArrayBuffer[String] = ArrayBuffer.empty
  val filled = ArrayBuffer.fill(4)(0)

  println(s"buf    : $buf")
  println(s"empty  : $empty")
  println(s"filled : $filled")

  // ── Adding elements ───────────────────────────────────────────────────────
  buf += 4               // append single
  buf.addAll(Seq(5, 6))  // append multiple
  buf.append(7)          // same as +=
  buf.prepend(0)         // add at front
  buf.insert(2, 99)      // insert at index 2

  println(s"after adds : $buf")

  // ── Accessing ─────────────────────────────────────────────────────────────
  println(s"index 0 : ${buf(0)}")
  println(s"length  : ${buf.length}")

  // ── Removing elements ─────────────────────────────────────────────────────
  buf.remove(2)          // remove element at index 2
  buf -= 99              // remove first occurrence of 99 (if still present)
  println(s"after removes: $buf")

  // ── Updating in-place ─────────────────────────────────────────────────────
  buf(0) = 1000
  println(s"after update : $buf")

  // ── Transformations (non-destructive) ────────────────────────────────────
  val doubled = buf.map(_ * 2)
  val positives = buf.filter(_ > 0)
  println(s"doubled   : $doubled")
  println(s"positives : $positives")

  // ── Converting ────────────────────────────────────────────────────────────
  val toList   = buf.toList
  val toVector = buf.toVector
  val toArray  = buf.toArray
  println(s"toList   : $toList")
  println(s"toVector : $toVector")
  println(s"toArray  : ${toArray.mkString("[", ", ", "]")}")

  // ── Sorting (in-place) ────────────────────────────────────────────────────
  val sortBuf = ArrayBuffer(5, 3, 9, 1)
  val sorted  = sortBuf.sorted           // returns a new sorted sequence
  println(s"sorted : $sorted")
  }
}

