ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.8.2"

lazy val root = (project in file("."))
  .settings(
    name             := "Scala-Collections",
    organization     := "collections.examples",
    Compile / mainClass := Some("collections.examples.MainRunner"),

    // Convenience aliases: sbt runList, sbt runVector, etc.
    addCommandAlias("runAll",              "runMain collections.examples.MainRunner"),
    addCommandAlias("runList",             "runMain collections.examples.ListExample"),
    addCommandAlias("runLazyList",         "runMain collections.examples.LazyListExample"),
    addCommandAlias("runVector",           "runMain collections.examples.VectorExample"),
    addCommandAlias("runArraySeq",         "runMain collections.examples.ArraySeqExample"),
    addCommandAlias("runArray",            "runMain collections.examples.ArrayExample"),
    addCommandAlias("runArrayBuffer",      "runMain collections.examples.ArrayBufferExample"),
    addCommandAlias("runListBuffer",       "runMain collections.examples.ListBufferExample"),
    addCommandAlias("runRange",            "runMain collections.examples.RangeExample"),
    addCommandAlias("runSet",              "runMain collections.examples.SetExample"),
    addCommandAlias("runSortedSet",        "runMain collections.examples.SortedSetExample"),
    addCommandAlias("runMutableSet",       "runMain collections.examples.MutableSetExample"),
    addCommandAlias("runMap",              "runMain collections.examples.MapExample"),
    addCommandAlias("runSortedMap",        "runMain collections.examples.SortedMapExample"),
    addCommandAlias("runMutableMap",       "runMain collections.examples.MutableMapExample"),
    addCommandAlias("runQueue",            "runMain collections.examples.QueueExample"),
    addCommandAlias("runStackPQ",          "runMain collections.examples.StackAndPriorityQueueExample"),
    addCommandAlias("runIterator",         "runMain collections.examples.IteratorExample"),
    addCommandAlias("runView",             "runMain collections.examples.ViewExample"),
    addCommandAlias("runOption",           "runMain collections.examples.OptionExample"),
    addCommandAlias("runTransformations",  "runMain collections.examples.TransformationsExample"),
    addCommandAlias("runEither",           "runMain collections.examples.EitherExample"),
    addCommandAlias("runTry",              "runMain collections.examples.TryExample"),
    addCommandAlias("runTuple",            "runMain collections.examples.TupleExample"),
    addCommandAlias("runMutableSorted",    "runMain collections.examples.MutableSortedCollectionsExample"),
    addCommandAlias("runString",           "runMain collections.examples.StringAsCollectionExample"),
    addCommandAlias("runForComp",          "runMain collections.examples.ForComprehensionExample"),
    addCommandAlias("runFlatMap",          "runMain collections.examples.FlatMapExample"),
    addCommandAlias("runFoldReduce",       "runMain collections.examples.FoldReduceScanExample"),
    addCommandAlias("runZip",              "runMain collections.examples.ZipExample"),
    addCommandAlias("runCollect",          "runMain collections.examples.CollectExample")
  )
