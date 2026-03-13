package collections.examples

/** Main entry point – runs every collection example in sequence. */
object MainRunner {

  private val examples: List[(String, () => Unit)] = List(
    "01 List"                         -> (() => ListExample.main(Array.empty)),
    "02 LazyList"                     -> (() => LazyListExample.main(Array.empty)),
    "03 Vector"                       -> (() => VectorExample.main(Array.empty)),
    "04 ArraySeq"                     -> (() => ArraySeqExample.main(Array.empty)),
    "05 Array"                        -> (() => ArrayExample.main(Array.empty)),
    "06 ArrayBuffer"                  -> (() => ArrayBufferExample.main(Array.empty)),
    "07 ListBuffer"                   -> (() => ListBufferExample.main(Array.empty)),
    "08 Range"                        -> (() => RangeExample.main(Array.empty)),
    "09 Set"                          -> (() => SetExample.main(Array.empty)),
    "10 SortedSet / BitSet"           -> (() => SortedSetExample.main(Array.empty)),
    "11 Mutable Set"                  -> (() => MutableSetExample.main(Array.empty)),
    "12 Map"                          -> (() => MapExample.main(Array.empty)),
    "13 TreeMap / ListMap"            -> (() => SortedMapExample.main(Array.empty)),
    "14 Mutable Map"                  -> (() => MutableMapExample.main(Array.empty)),
    "15 Queue"                        -> (() => QueueExample.main(Array.empty)),
    "16 Stack & PriorityQueue"        -> (() => StackAndPriorityQueueExample.main(Array.empty)),
    "17 Iterator"                     -> (() => IteratorExample.main(Array.empty)),
    "18 View"                         -> (() => ViewExample.main(Array.empty)),
    "19 Option"                       -> (() => OptionExample.main(Array.empty)),
    "20 Transformations"              -> (() => TransformationsExample.main(Array.empty)),
    "21 Either"                       -> (() => EitherExample.main(Array.empty)),
    "22 Try"                          -> (() => TryExample.main(Array.empty)),
    "23 Tuple & Named Tuple"          -> (() => TupleExample.main(Array.empty)),
    "24 Mutable Sorted Collections"   -> (() => MutableSortedCollectionsExample.main(Array.empty)),
    "25 String as Collection"         -> (() => StringAsCollectionExample.main(Array.empty)),
    "26 For Comprehension"            -> (() => ForComprehensionExample.main(Array.empty)),
    "27 FlatMap"                      -> (() => FlatMapExample.main(Array.empty)),
    "28 Fold / Reduce / Scan"         -> (() => FoldReduceScanExample.main(Array.empty)),
    "29 Zip / Unzip"                  -> (() => ZipExample.main(Array.empty)),
    "30 Collect / CollectFirst"       -> (() => CollectExample.main(Array.empty))
  )

  def main(args: Array[String]): Unit = {
    val separator = "=" * 60
    examples.foreach { (title, run) =>
      println(s"\n$separator")
      println(s"  $title")
      println(separator)
      run()
    }
    println(s"\n$separator")
    println("  All examples complete.")
    println(separator)
  }
}



