plugins {
    application
    base
}

repositories {
    mavenCentral()
}

val scalaVersion = "3.8.2"

// ── Separate configurations so Gradle resolves all transitive JARs ───────────
val scalaCompiler: Configuration by configurations.creating {
    isTransitive = true
}
val scalaLibrary: Configuration by configurations.creating {
    isTransitive = true
}

dependencies {
    // Compiler (with all its transitive deps) – used as the JVM classpath for scalac
    scalaCompiler("org.scala-lang:scala3-compiler_3:$scalaVersion")
    // Library – on the runtime classpath of compiled code
    scalaLibrary("org.scala-lang:scala3-library_3:$scalaVersion")
    // Also expose library to any Java/Gradle tasks that inspect runtimeClasspath
    implementation("org.scala-lang:scala3-library_3:$scalaVersion")
}

// ── Directories ───────────────────────────────────────────────────────────────
val mainSrcDir  = file("src/main/scala")
val mainOutDir  = layout.buildDirectory.dir("classes/scala/main")

// ── compileScala – calls dotty.tools.dotc.Main directly ──────────────────────
val compileScala by tasks.registering(JavaExec::class) {
    group       = "build"
    description = "Compile all Scala 3 main sources with dotc"

    // Run the compiler JAR (+ its transitive deps) on the JVM classpath
    classpath   = scalaCompiler
    mainClass.set("dotty.tools.dotc.Main")

    inputs.dir(mainSrcDir)
    outputs.dir(mainOutDir)

    doFirst {
        val outDir = mainOutDir.get().asFile
        outDir.mkdirs()

        val sourceFiles: List<String> = project.fileTree(mainSrcDir) {
            include("**/*.scala")
        }.files.map { it.absolutePath }

        if (sourceFiles.isEmpty())
            throw GradleException("No .scala files found under $mainSrcDir")

        val allArgs = mutableListOf(
            "-deprecation", "-feature", "-unchecked",
            "-classpath", scalaLibrary.asPath,
            "-d", outDir.absolutePath
        )
        allArgs.addAll(sourceFiles)
        args(allArgs)
    }
}

tasks.named("classes")  { dependsOn(compileScala) }
tasks.named("assemble") { dependsOn(compileScala) }

// ── application plugin wiring ─────────────────────────────────────────────────
application {
    mainClass.set("collections.examples.MainRunner")
}

// run / per-example tasks need compiled classes + scala library on the classpath
fun javaExecClasspath(): FileCollection =
    files(mainOutDir) + scalaLibrary

tasks.named<JavaExec>("run") {
    dependsOn(compileScala)
    classpath = javaExecClasspath()
}

// ── Per-example Gradle tasks ──────────────────────────────────────────────────
val exampleMainClasses = mapOf(
    "runList"            to "collections.examples.ListExample",
    "runLazyList"        to "collections.examples.LazyListExample",
    "runVector"          to "collections.examples.VectorExample",
    "runArraySeq"        to "collections.examples.ArraySeqExample",
    "runArray"           to "collections.examples.ArrayExample",
    "runArrayBuffer"     to "collections.examples.ArrayBufferExample",
    "runListBuffer"      to "collections.examples.ListBufferExample",
    "runRange"           to "collections.examples.RangeExample",
    "runSet"             to "collections.examples.SetExample",
    "runSortedSet"       to "collections.examples.SortedSetExample",
    "runMutableSet"      to "collections.examples.MutableSetExample",
    "runMap"             to "collections.examples.MapExample",
    "runSortedMap"       to "collections.examples.SortedMapExample",
    "runMutableMap"      to "collections.examples.MutableMapExample",
    "runQueue"           to "collections.examples.QueueExample",
    "runStackPQ"         to "collections.examples.StackAndPriorityQueueExample",
    "runIterator"        to "collections.examples.IteratorExample",
    "runView"            to "collections.examples.ViewExample",
    "runOption"          to "collections.examples.OptionExample",
    "runTransformations" to "collections.examples.TransformationsExample",
    "runEither"          to "collections.examples.EitherExample",
    "runTry"             to "collections.examples.TryExample",
    "runTuple"           to "collections.examples.TupleExample",
    "runMutableSorted"   to "collections.examples.MutableSortedCollectionsExample",
    "runString"          to "collections.examples.StringAsCollectionExample",
    "runForComp"         to "collections.examples.ForComprehensionExample",
    "runFlatMap"         to "collections.examples.FlatMapExample",
    "runFoldReduce"      to "collections.examples.FoldReduceScanExample",
    "runZip"             to "collections.examples.ZipExample",
    "runCollect"         to "collections.examples.CollectExample"
)

exampleMainClasses.forEach { (taskName, fqcn) ->
    tasks.register<JavaExec>(taskName) {
        group       = "examples"
        description = "Run $fqcn"
        dependsOn(compileScala)
        classpath   = javaExecClasspath()
        mainClass.set(fqcn)
    }
}

