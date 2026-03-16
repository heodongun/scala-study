Scala 3 — Book

This section provides a look at Scala variables and data types.

## Two types of variables

When you create a new variable in Scala, you declare whether the variable is immutable or mutable:

| Variable Type | Description |
| --- | --- |
| `val` | Creates an *immutable* variable—like `final` in Java. You should always create a variable with `val`, unless there’s a reason you need a mutable variable. |
| `var` | Creates a *mutable* variable, and should only be used when a variable’s contents will change over time. |

These examples show how to create `val` and `var` variables:

```scala
// immutable
val a = 0

// mutable
var b = 1
```

In an application, a `val` can’t be reassigned. You’ll cause a compiler error if you try to reassign one:

```scala
val msg = "Hello, world"
msg = "Aloha"   // "reassignment to val" error; this won’t compile
```

Conversely, a `var` can be reassigned:

```scala
var msg = "Hello, world"
msg = "Aloha"   // this compiles because a var can be reassigned
```

## Declaring variable types

When you create a variable you can explicitly declare its type, or let the compiler infer the type:

```scala
val x: Int = 1   // explicit
val x = 1        // implicit; the compiler infers the type
```

The second form is known as *type inference*, and it’s a great way to help keep this type of code concise. The Scala compiler can usually infer the data type for you, as shown in the output of these REPL examples:

```scala
scala> val x = 1
val x: Int = 1

scala> val s = "a string"
val s: String = a string

scala> val nums = List(1, 2, 3)
val nums: List[Int] = List(1, 2, 3)
```

You can always explicitly declare a variable’s type if you prefer, but in simple assignments like these it isn’t necessary:

```scala
val x: Int = 1
val s: String = "a string"
val p: Person = Person("Richard")
```

Notice that with this approach, the code feels more verbose than necessary.

## Built-in data types

Scala comes with the standard numeric data types you’d expect, and they’re all full-blown instances of classes. In Scala, everything is an object.

These examples show how to declare variables of the numeric types:

```scala
val b: Byte = 1
val i: Int = 1
val l: Long = 1
val s: Short = 1
val d: Double = 2.0
val f: Float = 3.0
```

Because `Int` and `Double` are the default numeric types, you typically create them without explicitly declaring the data type:

```scala
val i = 123   // defaults to Int
val j = 1.0   // defaults to Double
```

In your code you can also append the characters `L`, `D`, and `F` (and their lowercase equivalents) to numbers to specify that they are `Long`, `Double`, or `Float` values:

```scala
val x = 1_000L   // val x: Long = 1000
val y = 2.2D     // val y: Double = 2.2
val z = 3.3F     // val z: Float = 3.3
```

When you need really large numbers, use the `BigInt` and `BigDecimal` types:

```scala
var a = BigInt(1_234_567_890_987_654_321L)
var b = BigDecimal(123_456.789)
```

Where `Double` and `Float` are approximate decimal numbers, `BigDecimal` is used for precise arithmetic.

Scala also has `String` and `Char` data types:

```scala
val name = "Bill"   // String
val c = 'a'         // Char
```

### Strings

Scala strings are similar to Java strings, but they have two great additional features:

- They support string interpolation
- It’s easy to create multiline strings

#### String interpolation

String interpolation provides a very readable way to use variables inside strings. For instance, given these three variables:

```scala
val firstName = "John"
val mi = 'C'
val lastName = "Doe"
```

You can combine those variables in a string like this:

```scala
println(s"Name: $firstName $mi $lastName")   // "Name: John C Doe"
```

Just precede the string with the letter `s`, and then put a `$` symbol before your variable names inside the string.

To embed arbitrary expressions inside a string, enclose them in curly braces:

```scala
println(s"2 + 2 = ${2 + 2}")   // prints "2 + 2 = 4"

val x = -1
println(s"x.abs = ${x.abs}")   // prints "x.abs = 1"
```

The `s` that you place before the string is just one possible interpolator. If you use an `f` instead of an `s`, you can use `printf` -style formatting syntax in the string. Furthermore, a string interpolator is just a special method and it is possible to define your own. For instance, some database libraries define the very powerful `sql` interpolator.

#### Multiline strings

Multiline strings are created by including the string inside three double-quotes:

```scala
val quote = """The essence of Scala:
               Fusion of functional and object-oriented
               programming in a typed setting."""
```

> For more details on string interpolators and multiline strings, see the [“First Look at Types” chapter](https://docs.scala-lang.org/scala3/book/first-look-at-types.html).

[← **previous**](https://docs.scala-lang.org/scala3/book/taste-repl.html) [**next** →](https://docs.scala-lang.org/scala3/book/taste-control-structures.html)

### Contributors to this page:

##### Contents

- [Introduction](https://docs.scala-lang.org/scala3/book/introduction.html)
- [Scala Features](https://docs.scala-lang.org/scala3/book/scala-features.html)
- [Why Scala 3?](https://docs.scala-lang.org/scala3/book/why-scala-3.html)
- [A Taste of Scala](https://docs.scala-lang.org/scala3/book/taste-intro.html)
- [Hello, World!](https://docs.scala-lang.org/scala3/book/taste-hello-world.html)
- [The REPL](https://docs.scala-lang.org/scala3/book/taste-repl.html)
- [Variables and Data Types](https://docs.scala-lang.org/scala3/book/taste-vars-data-types.html)
- [Control Structures](https://docs.scala-lang.org/scala3/book/taste-control-structures.html)
- [Domain Modeling](https://docs.scala-lang.org/scala3/book/taste-modeling.html)
- [Methods](https://docs.scala-lang.org/scala3/book/taste-methods.html)
- [First-Class Functions](https://docs.scala-lang.org/scala3/book/taste-functions.html)
- [Singleton Objects](https://docs.scala-lang.org/scala3/book/taste-objects.html)
- [Collections](https://docs.scala-lang.org/scala3/book/taste-collections.html)
- [Contextual Abstractions](https://docs.scala-lang.org/scala3/book/taste-contextual-abstractions.html)
- [Toplevel Definitions](https://docs.scala-lang.org/scala3/book/taste-toplevel-definitions.html)
- [Summary](https://docs.scala-lang.org/scala3/book/taste-summary.html)
- [A First Look at Types](https://docs.scala-lang.org/scala3/book/first-look-at-types.html)
- [String Interpolation](https://docs.scala-lang.org/scala3/book/string-interpolation.html)
- [Control Structures](https://docs.scala-lang.org/scala3/book/control-structures.html)
- [Domain Modeling](https://docs.scala-lang.org/scala3/book/domain-modeling-intro.html)
- [Tools](https://docs.scala-lang.org/scala3/book/domain-modeling-tools.html)
- [OOP Modeling](https://docs.scala-lang.org/scala3/book/domain-modeling-oop.html)
- [FP Modeling](https://docs.scala-lang.org/scala3/book/domain-modeling-fp.html)
- [Methods](https://docs.scala-lang.org/scala3/book/methods-intro.html)
- [Method Features](https://docs.scala-lang.org/scala3/book/methods-most.html)
- [Main Methods in Scala 3](https://docs.scala-lang.org/scala3/book/methods-main-methods.html)
- [Summary](https://docs.scala-lang.org/scala3/book/methods-summary.html)
- [Functions](https://docs.scala-lang.org/scala3/book/fun-intro.html)
- [Anonymous Functions](https://docs.scala-lang.org/scala3/book/fun-anonymous-functions.html)
- [Function Variables](https://docs.scala-lang.org/scala3/book/fun-function-variables.html)
- [Partial Functions](https://docs.scala-lang.org/scala3/book/fun-partial-functions.html)
- [Eta-Expansion](https://docs.scala-lang.org/scala3/book/fun-eta-expansion.html)
- [Higher-Order Functions](https://docs.scala-lang.org/scala3/book/fun-hofs.html)
- [Write Your Own map Method](https://docs.scala-lang.org/scala3/book/fun-write-map-function.html)
- [Creating a Method That Returns a Function](https://docs.scala-lang.org/scala3/book/fun-write-method-returns-function.html)
- [Summary](https://docs.scala-lang.org/scala3/book/fun-summary.html)
- [Packaging and Imports](https://docs.scala-lang.org/scala3/book/packaging-imports.html)
- [Scala Collections](https://docs.scala-lang.org/scala3/book/collections-intro.html)
- [Collections Types](https://docs.scala-lang.org/scala3/book/collections-classes.html)
- [Collections Methods](https://docs.scala-lang.org/scala3/book/collections-methods.html)
- [Summary](https://docs.scala-lang.org/scala3/book/collections-summary.html)
- [Functional Programming](https://docs.scala-lang.org/scala3/book/fp-intro.html)
- [What is Functional Programming?](https://docs.scala-lang.org/scala3/book/fp-what-is-fp.html)
- [Immutable Values](https://docs.scala-lang.org/scala3/book/fp-immutable-values.html)
- [Pure Functions](https://docs.scala-lang.org/scala3/book/fp-pure-functions.html)
- [Functions Are Values](https://docs.scala-lang.org/scala3/book/fp-functions-are-values.html)
- [Functional Error Handling](https://docs.scala-lang.org/scala3/book/fp-functional-error-handling.html)
- [Summary](https://docs.scala-lang.org/scala3/book/fp-summary.html)
- [Types and the Type System](https://docs.scala-lang.org/scala3/book/types-introduction.html)
- [Inferred Types](https://docs.scala-lang.org/scala3/book/types-inferred.html)
- [Generics](https://docs.scala-lang.org/scala3/book/types-generics.html)
- [Intersection Types](https://docs.scala-lang.org/scala3/book/types-intersection.html)
- [Union Types](https://docs.scala-lang.org/scala3/book/types-union.html)
- [Algebraic Data Types](https://docs.scala-lang.org/scala3/book/types-adts-gadts.html)
- [Variance](https://docs.scala-lang.org/scala3/book/types-variance.html)
- [Opaque Types](https://docs.scala-lang.org/scala3/book/types-opaque-types.html)
- [Structural Types](https://docs.scala-lang.org/scala3/book/types-structural.html)
- [Dependent Function Types](https://docs.scala-lang.org/scala3/book/types-dependent-function.html)
- [Other Types](https://docs.scala-lang.org/scala3/book/types-others.html)
- [Contextual Abstractions](https://docs.scala-lang.org/scala3/book/ca-contextual-abstractions-intro.html)
- [Extension Methods](https://docs.scala-lang.org/scala3/book/ca-extension-methods.html)
- [Context Parameters](https://docs.scala-lang.org/scala3/book/ca-context-parameters.html)
- [Context Bounds](https://docs.scala-lang.org/scala3/book/ca-context-bounds.html)
- [Given Imports](https://docs.scala-lang.org/scala3/book/ca-given-imports.html)
- [Type Classes](https://docs.scala-lang.org/scala3/book/ca-type-classes.html)
- [Multiversal Equality](https://docs.scala-lang.org/scala3/book/ca-multiversal-equality.html)
- [Implicit Conversions](https://docs.scala-lang.org/scala3/book/ca-implicit-conversions.html)
- [Summary](https://docs.scala-lang.org/scala3/book/ca-summary.html)
- [Concurrency](https://docs.scala-lang.org/scala3/book/concurrency.html)
- [Scala Tools](https://docs.scala-lang.org/scala3/book/scala-tools.html)
- [Building and Testing Scala Projects with sbt](https://docs.scala-lang.org/scala3/book/tools-sbt.html)
- [Worksheets](https://docs.scala-lang.org/scala3/book/tools-worksheets.html)
- [Interacting with Java](https://docs.scala-lang.org/scala3/book/interacting-with-java.html)
- [Scala for Java Developers](https://docs.scala-lang.org/scala3/book/scala-for-java-devs.html)
- [Scala for JavaScript Developers](https://docs.scala-lang.org/scala3/book/scala-for-javascript-devs.html)
- [Scala for Python Developers](https://docs.scala-lang.org/scala3/book/scala-for-python-devs.html)
- [Where To Go Next](https://docs.scala-lang.org/scala3/book/where-next.html)

---

[Problem with this page?  
Please help us fix it!](https://github.com/scala/docs.scala-lang/blob/main/_overviews/scala3-book/taste-vars-data-types.md)