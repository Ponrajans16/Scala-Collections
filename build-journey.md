# How the Scala-Collections Project Was Built — Journey, Issues & Lessons

---

## 1. PROJECT STRUCTURE OVERVIEW

```
Scala-Collections/
├── build.sbt                          ← SBT build (original)
├── build.gradle.kts                   ← Gradle build (added)
├── settings.gradle.kts
├── gradle.properties
├── gradlew / gradlew.bat              ← Gradle wrapper
├── gradle/wrapper/
│   └── gradle-wrapper.properties
└── src/main/scala/collections/examples/
    ├── 00_MainRunner.scala            ← runs all 30 examples
    ├── 01_ListExample.scala
    ├── 02_LazyListExample.scala
    │   ... (28 more files)
    └── 30_CollectExample.scala
```

---

## 2. HOW THE PROJECT WAS BUILT — STEP BY STEP

### Step 1 — Created 30 Separate Example Files
Each Scala collection got its own dedicated file under `src/main/scala/collections/examples/`.

| Range     | What was covered |
|-----------|-----------------|
| 01–08     | List, LazyList, Vector, ArraySeq, Array, ArrayBuffer, ListBuffer, Range |
| 09–14     | Set, SortedSet, MutableSet, Map, SortedMap, MutableMap |
| 15–20     | Queue, Stack+PriorityQueue, Iterator, View, Option, Transformations |
| 21–30     | Either, Try, Tuple, MutableSorted, String, ForComp, FlatMap, Fold, Zip, Collect |

### Step 2 — Created `00_MainRunner.scala`
A single entry point that calls `.main()` on every example object in order.

### Step 3 — Updated `build.sbt`
- Set `mainClass` to `MainRunner`
- Added `addCommandAlias` for each example (e.g. `sbt runList`)

### Step 4 — Created Gradle Build Files
- `settings.gradle.kts` — project name
- `build.gradle.kts` — full build script
- `gradle.properties` — JVM args
- Generated `gradlew` / `gradlew.bat` wrapper via `gradle wrapper`

---

## 3. ISSUES ENCOUNTERED & HOW EACH WAS FIXED

---

### ❌ Issue 1: Gradle 9 + Zinc + Scala 3.8.2 = `ClassLoaderCache` Error

**Error:**
```
java.lang.NoClassDefFoundError: sbt/internal/inc/classpath/ClassLoaderCache
  at ZincScalaCompilerFactory.<clinit>
```

**Root Cause:**
Gradle's built-in `scala` plugin uses its own bundled **Zinc incremental compiler**.
Zinc was compiled against an older version of SBT's internal API that included
`ClassLoaderCache`. Scala 3.8.2 shipped with an updated Zinc API where that class
was removed/relocated — causing a class-not-found crash at runtime.

**What was tried first:**
- Downgraded wrapper to Gradle 8.10.2 → same error (Zinc version mismatch persists)
- Tried removing the `zinc(...)` dependency → didn't resolve the compiler lookup

**Final Fix — Bypass Gradle's Zinc entirely:**
```kotlin
// Instead of: plugins { scala }
// We call dotc (Scala 3 compiler) directly as a JavaExec task

val compileScala by tasks.registering(JavaExec::class) {
    classpath   = scalaCompiler          // compiler JARs on JVM classpath
    mainClass.set("dotty.tools.dotc.Main") // invoke scalac directly
    doFirst {
        args("-classpath", scalaLibrary.asPath, "-d", outDir, *sourceFiles)
    }
}
```
✅ **Lesson:** Gradle's built-in Scala plugin lags behind Scala 3 releases.
For cutting-edge Scala versions, bypass Zinc and invoke `dotty.tools.dotc.Main` directly.

---

### ❌ Issue 2: Kotlin DSL Type Errors in `build.gradle.kts`

**Errors:**
```
Unresolved reference 'map'
Unresolved reference 'it'
Spread operator (*foo) cannot be applied to nullable type
```

**Root Cause:**
Inside a `doFirst { }` block, `this` is the `Task` — not the `Project`.
So `fileTree()` is not directly available; it must be called as `project.fileTree()`.
Also, `ConfigurableFileTree.include()` returns `PatternFilterable` (no `.files`),
so the configure-block form must be used to retain the `ConfigurableFileTree` type.

**Fix:**
```kotlin
// ❌ Wrong
val files = fileTree(srcDir).include("**/*.scala").map { it.absolutePath }

// ✅ Correct
val files: List<String> = project.fileTree(srcDir) {
    include("**/*.scala")
}.files.map { it.absolutePath }

// ❌ Wrong (spread on nullable)
args("-d", outDir, *sourceFiles.toTypedArray())

// ✅ Correct (build list first, then pass)
val allArgs = mutableListOf("-d", outDir.absolutePath)
allArgs.addAll(sourceFiles)
args(allArgs)
```
✅ **Lesson:** In Gradle Kotlin DSL `doFirst` blocks, always use `project.fileTree()`,
and prefer `mutableListOf + addAll` over spread operator for dynamic argument lists.

---

### ❌ Issue 3: PowerShell `-replace` Parsed as Two Arguments

**What happened:**
Tried to bulk-convert all files from `extends App` to `def main` using PowerShell:
```powershell
$list.Add($line -replace 'extends App \{', '{')  # ❌ WRONG
```
PowerShell parsed `, '{'` as a **second argument** to `.Add()` (since it uses
comma-separated arguments), causing a `MethodException: argument count: 2`.

**Effect:** The object declaration line was silently dropped from every file.

**Fix:**
```powershell
$replaced = $line -replace 'extends App \{', '{'   # assign first
$list.Add($replaced)                                # then add ✅
```
✅ **Lesson:** In PowerShell, **never** put a `-replace` expression directly
inside a method call argument. Assign to a variable first.

---

### ❌ Issue 4: Literal `` `n `` Instead of Real Newline in Source Files

**What happened:**
A PowerShell single-quoted replacement string used `` `n `` expecting a newline:
```powershell
$raw -replace 'extends App \{', 'extends AnyRef {`n  def main...'
# ❌ In single quotes, `n is LITERAL — not a newline!
```
Every file got a literal backtick-n character in the source code, making it
invalid Scala.

**Fix:**
Used `String.Replace()` with `[char]96` (backtick) to find the literal character,
and `` "`r`n" `` (double-quoted) for a real newline:
```powershell
$backtick = [char]96
$search   = "extends AnyRef {" + $backtick + "n  def main..."
$content.Replace($search, "{" + "`r`n" + "  def main...")  # ✅
```
✅ **Lesson:** PowerShell single-quoted strings are **fully literal** — no escape
sequences. Use double-quoted strings when you need `` `n `` (newline), `` `t `` (tab), etc.

---

### ❌ Issue 5: UTF-8 BOM Written to Files

**What happened:**
`[System.Text.Encoding]::UTF8` in .NET Framework (PowerShell 5.1) is
`UTF-8 WITH BOM`. Writing files with it produced a `\uFEFF` byte-order-mark
at the start, which Scala's compiler rejects:
```
illegal character '\ufeff'
```

**Fix:**
```powershell
# ❌ Writes UTF-8 WITH BOM
[System.IO.File]::WriteAllText($path, $content, [System.Text.Encoding]::UTF8)

# ✅ Writes UTF-8 WITHOUT BOM
$utf8NoBom = New-Object System.Text.UTF8Encoding $false
[System.IO.File]::WriteAllText($path, $content, $utf8NoBom)
```
✅ **Lesson:** In PowerShell 5.1 (Windows), always use
`New-Object System.Text.UTF8Encoding $false` when writing source files.
`[System.Text.Encoding]::UTF8` silently adds a BOM.

---

### ❌ Issue 6: `ReadAllText` Already Strips the BOM — `Substring(1)` Removed `p`

**What happened:**
When stripping BOM, the code did:
```powershell
$raw = [System.IO.File]::ReadAllText($path)   # BOM already stripped by reader!
if ($raw.StartsWith([char]0xFEFF)) {          # This was TRUE (BOM was in string)
    $raw = $raw.Substring(1)                  # ❌ Removed the 'p' from 'package'!
}
```
`ReadAllText` without explicit encoding uses the system default which on this
machine decoded the BOM as U+FEFF in the string, so `StartsWith` matched — but
`Substring(1)` cut the first real character (`p`) off every file.

**Fix:**
Used `ReadAllBytes` to read the raw bytes, decoded manually, then checked for
the actual UTF-8 BOM bytes (`0xEF 0xBB 0xBF`). Since the `p` was already gone,
the simpler fix was:
```powershell
if ($content.StartsWith("ackage ")) {
    [System.IO.File]::WriteAllText($path, "p" + $content, $utf8NoBom)
}
```
✅ **Lesson:** When manipulating source files in PowerShell, use
`ReadAllBytes + UTF8.GetString` for reliable raw access. Never rely on
`ReadAllText`'s BOM handling — it is inconsistent across .NET versions.

---

### ❌ Issue 7: Deprecation Warnings in Scala 3.8.0+

`extends App` was deprecated in Scala **3.8.0**. Several API usages were also flagged:

| Deprecated | Replacement |
|------------|------------|
| `extends App` | `object X { def main(args: Array[String]): Unit = { ... } }` |
| `buf += (a, b)` (varargs) | `buf.addAll(Seq(a, b))` |
| `.from("x")` on SortedSet/Map | `.rangeFrom("x")` |
| `.until("x")` on SortedMap | `.rangeUntil("x")` |
| `.mapValues(f)` | `.view.mapValues(f).toMap` |
| `BufferedIterator` | `scala.collection.BufferedIterator` |

✅ **Lesson:** Always compile with `-deprecation` flag during development.
Scala minor versions (3.x.y) can deprecate commonly-used APIs.
Check the migration guide when upgrading Scala versions.

---

## 4. FINAL BUILD APPROACH (What Works)

```kotlin
// build.gradle.kts — final working approach

val scalaCompiler: Configuration by configurations.creating  // Scala 3 compiler JARs
val scalaLibrary:  Configuration by configurations.creating  // Scala 3 library JARs

dependencies {
    scalaCompiler("org.scala-lang:scala3-compiler_3:3.8.2")
    scalaLibrary("org.scala-lang:scala3-library_3:3.8.2")
}

val compileScala by tasks.registering(JavaExec::class) {
    classpath = scalaCompiler                       // compiler runs on JVM CP
    mainClass.set("dotty.tools.dotc.Main")         // invoke dotc directly
    doFirst {
        val files = project.fileTree(mainSrcDir) { include("**/*.scala") }
                           .files.map { it.absolutePath }
        val allArgs = mutableListOf(
            "-classpath", scalaLibrary.asPath,
            "-d", mainOutDir.get().asFile.absolutePath
        )
        allArgs.addAll(files)
        args(allArgs)
    }
}
```

**Run commands:**
```powershell
.\gradlew.bat run            # Run all 30 examples
.\gradlew.bat compileScala   # Compile only
.\gradlew.bat runFlatMap     # Run a single example
.\gradlew.bat runList        # Run List example
```

---

## 5. KEY LESSONS SUMMARY

| # | Lesson |
|---|--------|
| 1 | **Gradle's built-in Scala plugin breaks with new Scala 3 versions** — bypass Zinc, call `dotty.tools.dotc.Main` directly |
| 2 | **Gradle Kotlin DSL `doFirst` blocks** — use `project.fileTree()`, not `fileTree()` |
| 3 | **PowerShell `.Add()` with inline `-replace`** — always assign to variable first |
| 4 | **PowerShell single-quoted strings** — `` `n `` is literal; use double-quoted for escapes |
| 5 | **PowerShell UTF-8 BOM** — use `New-Object System.Text.UTF8Encoding $false` |
| 6 | **PowerShell `ReadAllText` BOM handling** — use `ReadAllBytes` for reliable raw access |
| 7 | **Scala 3.8+ deprecations** — `extends App` is deprecated; use `def main` instead |
| 8 | **Always compile with `-deprecation -feature`** — catches issues early |

