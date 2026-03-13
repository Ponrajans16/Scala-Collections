package collections.examples

import scala.collection.mutable.ListBuffer

/** Demonstrates scala.collection.mutable.ListBuffer
 *  ListBuffer is a mutable list with O(1) prepend and append.
 *  Commonly used to build an immutable List incrementally.
 */
object ListBufferExample {
  def main(args: Array[String]): Unit = {

  // ── Creating ──────────────────────────────────────────────────────────────
  val buf   = ListBuffer("scala", "java", "kotlin")
  val empty = ListBuffer.empty[Int]

  println(s"buf   : $buf")
  println(s"empty : $empty")

  // ── Adding elements ───────────────────────────────────────────────────────
  buf += "python"              // append
  buf.prepend("rust")          // prepend
  buf.append("go")             // same as +=
  buf.insert(2, "swift")       // insert at index
  buf ++= List("ruby", "c++")  // append another collection

  println(s"after adds : $buf")

  // ── Accessing ─────────────────────────────────────────────────────────────
  println(s"index 0 : ${buf(0)}")
  println(s"head    : ${buf.head}")
  println(s"last    : ${buf.last}")
  println(s"size    : ${buf.size}")

  // ── Removing elements ─────────────────────────────────────────────────────
  buf -= "ruby"               // remove by value
  buf.remove(0)               // remove by index
  println(s"after removes: $buf")

  // ── Updating ──────────────────────────────────────────────────────────────
  buf(0) = "SCALA"
  println(s"after update : $buf")

  // ── Transformations ───────────────────────────────────────────────────────
  val upper  = buf.map(_.toUpperCase)
  val long   = buf.filter(_.length > 4)
  println(s"upper  : $upper")
  println(s"long   : $long")

  // ── Building an immutable List ────────────────────────────────────────────
  val builder = ListBuffer.empty[Int]
  for i <- 1 to 5 do builder += i * i
  val immutableList: List[Int] = builder.toList
  println(s"built list : $immutableList")

  // ── Converting ────────────────────────────────────────────────────────────
  println(s"toVector : ${buf.toVector}")
  println(s"toSeq    : ${buf.toSeq}")
  }
}

