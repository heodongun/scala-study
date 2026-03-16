Scala 3 — Book

Implicit conversions are a powerful Scala feature that allows users to supply an argument of one type as if it were another type, to avoid boilerplate.

> Note that in Scala 2, implicit conversions were also used to provide additional members to closed classes (see [Implicit Classes](https://docs.scala-lang.org/overviews/core/implicit-classes.html)). In Scala 3, we recommend to address this use-case by defining [extension methods](https://docs.scala-lang.org/scala3/book/ca-extension-methods.html) instead of implicit conversions (although the standard library still relies on implicit conversions for historical reasons).

## Example

Consider for instance a method `findUserById` that takes a parameter of type `Long`:

```scala
def findUserById(id: Long): Option[User]
```

We omit the definition of the type `User` for the sake of brevity, it does not matter for our example.

In Scala, it is possible to call the method `findUserById` with an argument of type `Int` instead of the expected type `Long`, because the argument will be implicitly converted into the type `Long`:

```scala
val id: Int = 42
findUserById(id) // OK
```

This code does not fail to compile with an error like “type mismatch: expected `Long`, found `Int` ” because there is an implicit conversion that converts the argument `id` to a value of type `Long`.

## Detailed Explanation

This section describes how to define and use implicit conversions.

### Defining an Implicit Conversion

In Scala 2, an implicit conversion from type `S` to type `T` is defined by an [implicit class](https://docs.scala-lang.org/overviews/core/implicit-classes.html) `T` that takes a single constructor parameter of type `S`, an [implicit value](https://docs.scala-lang.org/scala3/book/ca-context-parameters.html) of function type `S => T`, or by an implicit method convertible to a value of that type.

For example, the following code defines an implicit conversion from `Int` to `Long`:

```scala
import scala.language.implicitConversions

implicit def int2long(x: Int): Long = x.toLong
```

This is an implicit method convertible to a value of type `Int => Long`.

See the section “Beware the Power of Implicit Conversions” below for an explanation of the clause `import scala.language.implicitConversions` at the beginning.

In Scala 3, an implicit conversion from type `S` to type `T` is defined by a [`given` instance](https://docs.scala-lang.org/scala3/book/ca-context-parameters.html) of type `scala.Conversion[S, T]`. For compatibility with Scala 2, it can also be defined by an implicit method (read more in the Scala 2 tab).

For example, this code defines an implicit conversion from `Int` to `Long`:

```scala
given int2long: Conversion[Int, Long] with
  def apply(x: Int): Long = x.toLong
```

Like other given definitions, implicit conversions can be anonymous:

```scala
given Conversion[Int, Long] with
  def apply(x: Int): Long = x.toLong
```

Using an alias, this can be expressed more concisely as:

```scala
given Conversion[Int, Long] = (x: Int) => x.toLong
```

### Using an Implicit Conversion

Implicit conversions are applied in two situations:

1. If an expression `e` is of type `S`, and `S` does not conform to the expression’s expected type `T`.
2. In a selection `e.m` with `e` of type `S`, if the selector `m` does not denote a member of `S` (to support Scala-2-style [extension methods](https://docs.scala-lang.org/scala3/book/ca-extension-methods.html)).

In the first case, a conversion `c` is searched for, which is applicable to `e` and whose result type conforms to `T`.

In our example above, when we pass the argument `id` of type `Int` to the method `findUserById`, the implicit conversion `int2long(id)` is inserted.

In the second case, a conversion `c` is searched for, which is applicable to `e` and whose result contains a member named `m`.

An example is to compare two strings `"foo" < "bar"`. In this case, `String` has no member `<`, so the implicit conversion `Predef.augmentString("foo") < "bar"` is inserted. (`scala.Predef` is automatically imported into all Scala programs.)

### How Are Implicit Conversions Brought Into Scope?

When the compiler searches for applicable conversions:

- first, it looks into the current lexical scope
	- implicit conversions defined in the current scope or the outer scopes
		- imported implicit conversions
		- implicit conversions imported by a wildcard import (Scala 2 only)
- then, it looks into the [companion objects](https://docs.scala-lang.org/scala3/book/domain-modeling-tools.html#companion-objects) *associated* with the argument type `S` or the expected type `T`. The companion objects associated with a type `X` are:
	- the companion object `X` itself
		- the companion objects associated with any of `X` ’s inherited types
		- the companion objects associated with any type argument in `X`
		- if `X` is an inner class, the outer objects in which it is embedded

For instance, consider an implicit conversion `fromStringToUser` defined in an object `Conversions`:

```scala
import scala.language.implicitConversions

object Conversions {
  implicit def fromStringToUser(name: String): User = User(name)
}
```

```scala
object Conversions:
  given fromStringToUser: Conversion[String, User] = (name: String) => User(name)
```

The following imports would equivalently bring the conversion into scope:

```scala
import Conversions.fromStringToUser
// or
import Conversions._
```

```scala
import Conversions.fromStringToUser
// or
import Conversions.given
// or
import Conversions.{given Conversion[String, User]}
```

Note that in Scala 3, a wildcard import (ie `import Conversions.*`) does not import given definitions.

In the introductory example, the conversion from `Int` to `Long` does not require an import because it is defined in the object `Int`, which is the companion object of the type `Int`.

Further reading: [Where does Scala look for implicits? (on Stackoverflow)](https://stackoverflow.com/a/5598107).

### Beware the Power of Implicit Conversions

[← **previous**](https://docs.scala-lang.org/scala3/book/ca-multiversal-equality.html) [**next** →](https://docs.scala-lang.org/scala3/book/ca-summary.html)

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
Please help us fix it!](https://github.com/scala/docs.scala-lang/blob/main/_overviews/scala3-book/ca-implicit-conversions.md)