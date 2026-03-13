# 📚 Scala Collections — Complete Examples

> **30 focused, runnable examples covering every major Scala 3 collection,
> operation, and functional type — built with Gradle (Kotlin DSL).**

---

## 🗂️ What's Inside

| # | File | Topic |
|---|------|-------|
| 01 | `ListExample` | Immutable linked list — prepend, map, filter, fold, zip |
| 02 | `LazyListExample` | Lazy / infinite streams, Fibonacci via `#::` |
| 03 | `VectorExample` | Immutable indexed sequence, O(1) random access |
| 04 | `ArraySeqExample` | Immutable array-backed sequence |
| 05 | `ArrayExample` | Mutable Java array, 2-D arrays, `quickSort` |
| 06 | `ArrayBufferExample` | Mutable resizable array (Scala's ArrayList) |
| 07 | `ListBufferExample` | Mutable list builder, O(1) prepend & append |
| 08 | `RangeExample` | `1 to 10`, steps, reverse, BigDecimal range |
| 09 | `SetExample` | Immutable Set — union, intersect, diff |
| 10 | `SortedSetExample` | TreeSet, SortedSet, BitSet, bitwise ops |
| 11 | `MutableSetExample` | `mutable.HashSet`, `LinkedHashSet` |
| 12 | `MapExample` | Immutable Map — groupBy, mapValues, iterate |
| 13 | `SortedMapExample` | TreeMap, ListMap, rangeFrom / rangeUntil |
| 14 | `MutableMapExample` | `mutable.HashMap`, `LinkedHashMap`, `getOrElseUpdate` |
| 15 | `QueueExample` | Immutable + mutable FIFO Queue |
| 16 | `StackAndPriorityQueueExample` | Stack (LIFO), max/min heap, custom ordering |
| 17 | `IteratorExample` | One-shot iteration, `BufferedIterator`, lazy transforms |
| 18 | `ViewExample` | Lazy views — no intermediate collections |
| 19 | `OptionExample` | `Some` / `None`, map, flatMap, for-comprehension |
| 20 | `TransformationsExample` | filter, partition, sliding, grouped, span |
| 21 | `EitherExample` | `Left` / `Right`, chain, fold, `partitionMap` |
| 22 | `TryExample` | `Success` / `Failure`, recover, toEither |
| 23 | `TupleExample` | Tuple2–4, destructuring, **named tuples** (Scala 3.7+) |
| 24 | `MutableSortedCollectionsExample` | `mutable.TreeSet`, `mutable.TreeMap` |
| 25 | `StringAsCollectionExample` | `String` as `Seq[Char]` — collect, groupBy, foldLeft |
| 26 | `ForComprehensionExample` | For-comps with List, Option, Either, Try, Map |
| 27 | `FlatMapExample` | Deep-dive: flatMap on List, Option, Either, Try, Set, Map |
| 28 | `FoldReduceScanExample` | foldLeft/Right, reduce, scan, word frequency |
| 29 | `ZipExample` | zip, zipAll, zipWithIndex, unzip, unzip3, lazyZip, transpose |
| 30 | `CollectExample` | collect, collectFirst, partitionMap, withFilter |

---

## 🚀 Quick Start

### Prerequisites
- Java 21+
- No SBT or Scala installation needed — Gradle downloads the compiler automatically

### Run all 30 examples at once
```bash
./gradlew run          # macOS / Linux
.\gradlew.bat run      # Windows
```

### Run a single example
```bash
.\gradlew.bat runList
.\gradlew.bat runFlatMap
.\gradlew.bat runEither
.\gradlew.bat runFoldReduce
```

<details>
<summary>📋 All available run tasks</summary>

```
runList            runLazyList        runVector
runArraySeq        runArray           runArrayBuffer
runListBuffer      runRange           runSet
runSortedSet       runMutableSet      runMap
runSortedMap       runMutableMap      runQueue
runStackPQ         runIterator        runView
runOption          runTransformations runEither
runTry             runTuple           runMutableSorted
runString          runForComp         runFlatMap
runFoldReduce      runZip             runCollect
```
</details>

### Compile only
```bash
.\gradlew.bat compileScala
```

---

## 🛠️ Build Setup

| Tool | Version |
|------|---------|
| Scala | 3.8.2 |
| Gradle | 9.2.1 (wrapper included) |
| Java | 21+ |

### How the Gradle build works

Gradle's built-in `scala` plugin uses **Zinc**, which is incompatible with
Scala 3.8.2. This project bypasses Zinc entirely and invokes the Scala 3
compiler (`dotty.tools.dotc.Main`) directly as a `JavaExec` task — making it
compatible with any Gradle version without plugin version constraints.

```kotlin
// build.gradle.kts (simplified)
val compileScala by tasks.registering(JavaExec::class) {
    classpath = scalaCompiler               // Scala 3 compiler JARs
    mainClass.set("dotty.tools.dotc.Main") // invoke dotc directly
    doFirst {
        args("-classpath", scalaLibrary.asPath, "-d", outDir, *sourceFiles)
    }
}
```

> No SBT or standalone `scalac` installation required.
> Gradle downloads the compiler from Maven Central on first build.

---

## 📁 Project Structure

```
Scala-Collections/
├── build.gradle.kts                        ← Gradle build (Kotlin DSL)
├── build.sbt                               ← SBT build (alternative)
├── settings.gradle.kts
├── gradle/wrapper/                         ← Gradle wrapper (no install needed)
├── src/
│   └── main/scala/collections/examples/
│       ├── 00_MainRunner.scala             ← runs all examples
│       ├── 01_ListExample.scala
│       ├── 02_LazyListExample.scala
│       └── ...  (30 files total)
├── README.md
└── build-journey.md                        ← build decisions & lessons learnt
```

---

## 📖 Learning Goals

After going through these examples you will understand:

- ✅ The difference between **immutable** and **mutable** collections
- ✅ When to choose `List` vs `Vector` vs `ArrayBuffer`
- ✅ How `LazyList` and `View` avoid unnecessary computation
- ✅ How `Option`, `Either`, and `Try` replace null and exceptions
- ✅ How `flatMap`, `fold`, `scan`, `collect`, and `zip` work internally
- ✅ How **for-comprehensions** desugar to `map` / `flatMap` / `withFilter`
- ✅ Scala 3 features: **named tuples**, `given`/`using` for custom orderings

---

## 📝 Notes

- All examples use **Scala 3.8.2** syntax (`def main`, `given`, `using`, etc.)
- No third-party libraries — only the Scala 3 standard library
- Each file is self-contained and can be read or run independently
- See [`build-journey.md`](build-journey.md) for a detailed write-up of every
  build issue encountered and the lessons learnt

---

## 📄 License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

You are free to use, copy, modify, and distribute this code for any purpose
(personal, educational, or commercial) as long as you include the original
copyright notice.

