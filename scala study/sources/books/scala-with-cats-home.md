## Preface

The aims of this book are two-fold: to introduce monads, functors, and other functional programming patterns as a way to structure program design, and to explain how these concepts are implemented in [Cats](http://typelevel.org/cats).

Monads, and related concepts, are the functional programming equivalent of object-oriented design patterns—architectural building blocks that turn up over and over again in code. They differ from object-oriented patterns in two main ways:

- they are formally, and thus precisely, defined; and
- they are extremely (extremely) general.

This generality means they can be difficult to understand. *Everyone* finds abstraction difficult. However, it is generality that allows concepts like monads to be applied in such a wide variety of situations.

In this book we aim to show the concepts in a number of different ways, to help you build a mental model of how they work and where they are appropriate. We have extended case studies, a simple graphical notation, many smaller examples, and of course the mathematical definitions. Between them we hope you’ll find something that works for you.

Ok, let’s get started!

## Versions

This book is written for Scala 2.12.3 and Cats 1.0.0. Here is a minimal `build.sbt` containing the relevant dependencies and settings [^1]:

```scala
scalaVersion := "2.12.3"

libraryDependencies +=
  "org.typelevel" %% "cats-core" % "1.0.0"

scalacOptions ++= Seq(
  "-Xfatal-warnings",
  "-Ypartial-unification"
)
```

### Template Projects

For convenience, we have created a Giter8 template to get you started. To clone the template type the following:

```bash
$ sbt new underscoreio/cats-seed.g8
```

This will generate a sandbox project with Cats as a dependency. See the generated `README.md` for instructions on how to run the sample code and/or start an interactive Scala console.

The `cats-seed` template is as minimal as it gets. If you’d prefer a more batteries-included starting point, check out Typelevel’s `sbt-catalysts` template:

```bash
$ sbt new typelevel/sbt-catalysts.g8
```

This will generate a project with a suite of library dependencies and compiler plugins, together with templates for unit tests and [tut-enabled](https://github.com/tpolecat/tut) documentation. See the project pages for [catalysts](https://github.com/typelevel/catalysts) and [sbt-catalysts](https://github.com/typelevel/sbt-catalysts) for more information.

## Conventions Used in This Book

This book contains a lot of technical information and program code. We use the following typographical conventions to reduce ambiguity and highlight important concepts:

### Typographical Conventions

New terms and phrases are introduced in *italics*. After their initial introduction they are written in normal roman font.

Terms from program code, filenames, and file contents, are written in `monospace font`. Note that we do not distinguish between singular and plural forms. For example, we might write `String` or `Strings` to refer to `java.lang.String`.

References to external resources are written as [hyperlinks](https://underscore.io/). References to API documentation are written using a combination of hyperlinks and monospace font, for example: [`scala.Option`](http://www.scala-lang.org/api/current/scala/Option.html).

### Source Code

Source code blocks are written as follows. Syntax is highlighted appropriately where applicable:

```scala
object MyApp extends App {
  println("Hello world!") // Print a fine message to the user!
}
```

Most code passes through [tut](https://github.com/tpolecat/tut) to ensure it compiles. tut uses the Scala console behind the scenes, so we sometimes show console-style output as comments:

```scala
"Hello Cats!".toUpperCase
// res0: String = HELLO CATS!
```

### Callout Boxes

We use two types of *callout box* to highlight particular content:

Tip callouts indicate handy summaries, recipes, or best practices.

Advanced callouts provide additional information on corner cases or underlying mechanisms. Feel free to skip these on your first read-through—come back to them later for extra information.

## Acknowledgements

We’d like to thank our colleagues at Underscore, our friends at Typelevel, and everyone who helped contribute to this book. Special thanks to Jenny Clements for her fantastic artwork and Richard Dallaway for his proof reading expertise. Here is an alphabetical list of contributors:

Alessandro Marrella, Cody Koeninger, Connie Chen, Conor Fennell, Dani Rey, Daniela Sfregola, Danielle Ashley, David Castillo, David Piggott, Denis Zjukow, Dennis Hunziker, Deokhwan Kim, Edd Steel, Evgeny Veretennikov, Francis Devereux, Ghislain Vaillant, Gregor Ihmor, Henk-Jan Meijer, Janne Pelkonen, Jason Scott, Javier Arrieta, Jenny Clements, Jérémie Jost, Joachim Hofer, Jonathon Ferguson, Lance Paine, Leif Wickland, ltbs, Marc Prud’hommeaux, Martin Carolan, mizuno, Mr-SD, Narayan Iyer, Niccolo’ Paravanti, niqdev, Noor Nashid, Pablo Francisco Pérez Hidalgo, Pawel Jurczenko, Phil Derome, Philip Schwarz, Riccardo Sirigu, Richard Dallaway, Robert Stoll, Rodney Jacobsen, Rodrigo B. de Oliveira, Rud Wangrungarun, Seoh Char, Sergio Magnacco, Tim McIver, Toby Weston, Victor Osolovskiy, and Yinka Erinle.

If you spot an error or potential improvement, please raise an issue or submit a PR on the book’s [Github page](https://github.com/underscoreio/advanced-scala).

### Backers

We’d also like to extend very special thanks to our backers—fine people who helped fund the development of the book by buying a copy before we released it as open source. This book wouldn’t exist without you:

A battle-hardened technologist, Aaron Pritzlaff, Abhishek Srivastava, Aleksey “Daron” Terekhin, Algolia, Allen George (@allenageorge), Andrew Johnson, Andrew Kerr, Andy Dwelly, Anler, anthony@dribble.ai, Aravindh Sridaran, Araxis Ltd, ArtemK, Arthur Kushka (@arhelmus), Artur Zhurat, Arturas Smorgun, Attila Mravik, Axel Gschaider, Bamboo Le, bamine, Barry Kern, Ben Darfler (@bdarfler), Ben Letton, Benjamin Neil, Benoit Hericher, Bernt Andreas Langøien, Bill Leck, Blaze K, Boniface Kabaso, Brian Wongchaowart, Bryan Dragon, @cannedprimates, Ceschiatti (@6qat), Chris Gojlo, Chris Phelps, @CliffRedmond, Cody Koeninger, Constantin Gonciulea, Dadepo Aderemi, Damir Vandic, Damon Rolfs, Dan Todor, Daniel Arndt, Daniela Sfregola, David Greco, David Poltorak, Dennis Hunziker, Dennis Vriend, Derek Morr, Dimitrios Liapis, Don McNamara, Doug Clinton, Doug Lindholm (dlindhol), Edgar Mueller, Edward J Renauer Jr, Emiliano Martinez, esthom, Etienne Peiniau, Fede Silva, Filipe Azevedo, Franck Rasolo, Gary Coady, George Ball, Gerald Loeffler, Integrational, Giles Taylor, Guilherme Dantas (@gamsd), Harish Hurchurn, Hisham Ismail, Iurii Susuk, Ivan (SkyWriter) Kasatenko, Ivano Pagano, Jacob Baumbach, James Morris, Jan Vincent Liwanag, Javier Gonzalez, Jeff Gentry, Joel Chovanec, Jon Bates, Jorge Aliss (@jaliss), Juan Macias (@1macias1), Juan Ortega, Juan Pablo Romero Méndez, Jungsun Kim, Kaushik Chakraborty (@kaychaks), Keith Mannock, Ken Hoffman, Kevin Esler, Kevin Kyyro, kgillies, Klaus Rehm, Kostas Skourtis, Lance Linder, Liang, Guang Hua, Loïc Girault, Luke Tebbs, Makis A, Malcolm Robbins, Mansur Ashraf (@mansur\_ashraf), Marcel Lüthi, Marek Prochera @hicolour, Marianudo (Mariano Navas), Mark Eibes, Mark van Rensburg, Martijn Blankestijn, Martin Studer, Matthew Edwards, Matthew Pflueger, mauropalsgraaf, mbarak, Mehitabel, Michael Pigg, Mikael Moghadam, Mike Gehard (@mikegehard), MonadicBind, arjun.mukherjee@gmail.com, Stephen Arbogast, Narayan Iyer, @natewave, Netanel Rabinowitz, Nick Peterson, Nicolas Sitbon, Oier Blasco Linares, Oliver Daff, Oliver Schrenk, Olly Shaw, P Villela, pandaforme, Patrick Garrity, Pawel Wlodarski from JUG Lodz, @peel, Peter Perhac, Phil Glover, Philipp Leser-Wolf, Rachel Bowyer, Radu Gancea (@radusw), Rajit Singh, Ramin Alidousti, Raymond Tay, Riccardo Sirigu, Richard (Yin-Wu) Chuo, Rob Vermazeren, Robert “Kemichal” Andersson, Robin Taylor (@badgermind), Rongcui Dong, Rui Morais, Rupert Bates, Rustem Suniev, Sanjiv Sahayam, Shane Delmore, Stefan Plantikow, Sundy Wiliam Yaputra, Tal Pressman, Tamas Neltz, theLXK, Tim Pigden, Tobias Lutz, Tom Duhourq, @tomzalt, Utz Westermann, Vadym Shalts, Val Akkapeddi, Vasanth Loka, Vladimir Bacvanski, Vladimir Bystrov aka udav\_pit, William Benton, Wojciech Langiewicz, Yann Ollivier (@ya2o), Yoshiro Naito, zero323, and zeronone.

## 1 Introduction

Cats contains a wide variety of functional programming tools and allows developers to pick and choose the ones we want to use. The majority of these tools are delivered in the form of *type classes* that we can apply to existing Scala types.

Type classes are a programming pattern originating in Haskell [^2]. They allow us to extend existing libraries with new functionality, without using traditional inheritance, and without altering the original library source code.

In this chapter we will refresh our memory of type classes from Underscore’s [Essential Scala](http://underscore.io/books/essential-scala) book, and take a first look at the Cats codebase. We will look at two example type classes— `Show` and `Eq` —using them to identify patterns that lay the foundations for the rest of the book.

We’ll finish by tying type classes back into algebraic data types, pattern matching, value classes, and type aliases, presenting a structured approach to functional programming in Scala.

## 1.1 Anatomy of a Type Class

There are three important components to the type class pattern: the *type class* itself, *instances* for particular types, and the *interface* methods that we expose to users.

### 1.1.1 The Type Class

A *type class* is an interface or API that represents some functionality we want to implement. In Cats a type class is represented by a trait with at least one type parameter. For example, we can represent generic “serialize to JSON” behaviour as follows:

```scala
// Define a very simple JSON AST
sealed trait Json
final case class JsObject(get: Map[String, Json]) extends Json
final case class JsString(get: String) extends Json
final case class JsNumber(get: Double) extends Json
case object JsNull extends Json

// The "serialize to JSON" behaviour is encoded in this trait
trait JsonWriter[A] {
  def write(value: A): Json
}
```

`JsonWriter` is our type class in this example, with `Json` and its subtypes providing supporting code.

### 1.1.2 Type Class Instances

The *instances* of a type class provide implementations for the types we care about, including types from the Scala standard library and types from our domain model.

In Scala we define instances by creating concrete implementations of the type class and tagging them with the `implicit` keyword:

```scala
final case class Person(name: String, email: String)

object JsonWriterInstances {
  implicit val stringWriter: JsonWriter[String] =
    new JsonWriter[String] {
      def write(value: String): Json =
        JsString(value)
    }

  implicit val personWriter: JsonWriter[Person] =
    new JsonWriter[Person] {
      def write(value: Person): Json =
        JsObject(Map(
          "name" -> JsString(value.name),
          "email" -> JsString(value.email)
        ))
    }

  // etc...
}
```

### 1.1.3 Type Class Interfaces

A type class *interface* is any functionality we expose to users. Interfaces are generic methods that accept instances of the type class as implicit parameters.

There are two common ways of specifying an interface: *Interface Objects* and *Interface Syntax*.

**Interface Objects**

The simplest way of creating an interface is to place methods in a singleton object:

```scala
object Json {
  def toJson[A](value: A)(implicit w: JsonWriter[A]): Json =
    w.write(value)
}
```

To use this object, we import any type class instances we care about and call the relevant method:

```scala
import JsonWriterInstances._

Json.toJson(Person("Dave", "dave@example.com"))
// res4: Json = JsObject(Map(name -> JsString(Dave), email -> JsString(dave@example.com)))
```

The compiler spots that we’ve called the `toJson` method without providing the implicit parameters. It tries to fix this by searching for type class instances of the relevant types and inserting them at the call site:

```scala
Json.toJson(Person("Dave", "dave@example.com"))(personWriter)
```

**Interface Syntax**

We can alternatively use *extension methods* to extend existing types with interface methods [^3]. Cats refers to this as *“syntax”* for the type class:

```scala
object JsonSyntax {
  implicit class JsonWriterOps[A](value: A) {
    def toJson(implicit w: JsonWriter[A]): Json =
      w.write(value)
  }
}
```

We use interface syntax by importing it alongside the instances for the types we need:

```scala
import JsonWriterInstances._
import JsonSyntax._

Person("Dave", "dave@example.com").toJson
// res6: Json = JsObject(Map(name -> JsString(Dave), email -> JsString(dave@example.com)))
```

Again, the compiler searches for candidates for the implicit parameters and fills them in for us:

```scala
Person("Dave", "dave@example.com").toJson(personWriter)
```

**The *implicitly* Method**

The Scala standard library provides a generic type class interface called `implicitly`. Its definition is very simple:

```scala
def implicitly[A](implicit value: A): A =
  value
```

We can use `implicitly` to summon any value from implicit scope. We provide the type we want and `implicitly` does the rest:

```scala
import JsonWriterInstances._
// import JsonWriterInstances._

implicitly[JsonWriter[String]]
// res8: JsonWriter[String] = JsonWriterInstances$$anon$1@38563298
```

Most type classes in Cats provide other means to summon instances. However, `implicitly` is a good fallback for debugging purposes. We can insert a call to `implicitly` within the general flow of our code to ensure the compiler can find an instance of a type class and ensure that there are no ambiguous implicit errors.

## 1.2 Working with Implicits

Working with type classes in Scala means working with implicit values and implicit parameters. There are a few rules we need to know to do this effectively.

### 1.2.1 Packaging Implicits

In a curious quirk of the language, any definitions marked `implicit` in Scala must be placed inside an object or trait rather than at the top level. In the example above we packaged our type class instances in an object called `JsonWriterInstances`. We could equally have placed them in a companion object to `JsonWriter`. Placing instances in a companion object to the type class has special significance in Scala because it plays into something called *implicit scope*.

### 1.2.2 Implicit Scope

As we saw above, the compiler searches for candidate type class instances by type. For example, in the following expression it will look for an instance of type `JsonWriter[String]`:

```scala
Json.toJson("A string!")
```

The compiler searches for candidate instances in the *implicit scope* at the call site, which roughly consists of:

- local or inherited definitions;
- imported definitions;
- definitions in the companion object of the type class or the parameter type (in this case `JsonWriter` or `String`).

Definitions are only included in implicit scope if they are tagged with the `implicit` keyword. Furthermore, if the compiler sees multiple candidate definitions, it fails with an *ambiguous implicit values* error:

```scala
implicit val writer1: JsonWriter[String] =
  JsonWriterInstances.stringWriter

implicit val writer2: JsonWriter[String] =
  JsonWriterInstances.stringWriter

Json.toJson("A string")
// <console>:23: error: ambiguous implicit values:
//  both value stringWriter in object JsonWriterInstances of type => JsonWriter[String]
//  and value writer1 of type => JsonWriter[String]
//  match expected type JsonWriter[String]
//          Json.toJson("A string")
//                     ^
```

The precise rules of implicit resolution are more complex than this, but the complexity is largely irrelevant for this book [^4]. For our purposes, we can package type class instances in roughly four ways:

1. by placing them in an object such as `JsonWriterInstances`;
2. by placing them in a trait;
3. by placing them in the companion object of the type class;
4. by placing them in the companion object of the parameter type.

With option 1 we bring instances into scope by `importing` them. With option 2 we bring them into scope with inheritance. With options 3 and 4, instances are *always* in implicit scope, regardless of where we try to use them.

### 1.2.3 Recursive Implicit Resolution

The power of type classes and implicits lies in the compiler’s ability to *combine* implicit definitions when searching for candidate instances.

Earlier we insinuated that all type class instances are `implicit vals`. This was a simplification. We can actually define instances in two ways:

1. by defining concrete instances as `implicit vals` of the required type [^5];
2. by defining `implicit` methods to construct instances from other type class instances.

Why would we construct instances from other instances? As a motivational example, consider defining a `JsonWriter` for `Options`. We would need a `JsonWriter[Option[A]]` for every `A` we care about in our application. We could try to brute force the problem by creating a library of `implicit vals`:

```scala
implicit val optionIntWriter: JsonWriter[Option[Int]] =
  ???

implicit val optionPersonWriter: JsonWriter[Option[Person]] =
  ???

// and so on...
```

However, this approach clearly doesn’t scale. We end up requiring two `implicit vals` for every type `A` in our application: one for `A` and one for `Option[A]`.

Fortunately, we can abstract the code for handling `Option[A]` into a common constructor based on the instance for `A`:

- if the option is `Some(aValue)`, write `aValue` using the writer for `A`;
- if the option is `None`, return `JsNull`.

Here is the same code written out as an `implicit def`:

```scala
implicit def optionWriter[A]
    (implicit writer: JsonWriter[A]): JsonWriter[Option[A]] =
  new JsonWriter[Option[A]] {
    def write(option: Option[A]): Json =
      option match {
        case Some(aValue) => writer.write(aValue)
        case None         => JsNull
      }
  }
```

This method *constructs* a `JsonWriter` for `Option[A]` by relying on an implicit parameter to fill in the `A` -specific functionality. When the compiler sees an expression like this:

```scala
Json.toJson(Option("A string"))
```

it searches for an implicit `JsonWriter[Option[String]]`. It finds the implicit method for `JsonWriter[Option[A]]`:

```scala
Json.toJson(Option("A string"))(optionWriter[String])
```

and recursively searches for a `JsonWriter[String]` to use as the parameter to `optionWriter`:

```scala
Json.toJson(Option("A string"))(optionWriter(stringWriter))
```

In this way, implicit resolution becomes a search through the space of possible combinations of implicit definitions, to find a combination that summons a type class instance of the correct overall type.

*Implicit Conversions*

When you create a type class instance constructor using an `implicit def`, be sure to mark the parameters to the method as `implicit` parameters. Without this keyword, the compiler won’t be able to fill in the parameters during implicit resolution.

`implicit` methods with non- `implicit` parameters form a different Scala pattern called an *implicit conversion*. This is also different from the previous section on `Interface Syntax`, because in that case the `JsonWriter` is an implicit class with `extension methods`. Implicit conversion is an older programming pattern that is frowned upon in modern Scala code. Fortunately, the compiler will warn you when you do this. You have to manually enable implicit conversions by importing `scala.language.implicitConversions` in your file:

```scala
implicit def optionWriter[A]
    (writer: JsonWriter[A]): JsonWriter[Option[A]] =
  ???
// <console>:18: warning: implicit conversion method optionWriter should be enabled
// by making the implicit value scala.language.implicitConversions visible.
// This can be achieved by adding the import clause 'import scala.language.implicitConversions'
// or by setting the compiler option -language:implicitConversions.
// See the Scaladoc for value scala.language.implicitConversions for a discussion
// why the feature should be explicitly enabled.
//        implicit def optionWriter[A]
//                     ^
// error: No warnings can be incurred under -Xfatal-warnings.
```

## 1.3 Exercise: Printable Library

Scala provides a `toString` method to let us convert any value to a `String`. However, this method comes with a few disadvantages: it is implemented for *every* type in the language, many implementations are of limited use, and we can’t opt-in to specific implementations for specific types.

Let’s define a `Printable` type class to work around these problems:

1. Define a type class `Printable[A]` containing a single method `format`. `format` should accept a value of type `A` and return a `String`.
2. Create an object `PrintableInstances` containing instances of `Printable` for `String` and `Int`.
3. Define an object `Printable` with two generic interface methods:
	`format` accepts a value of type `A` and a `Printable` of the corresponding type. It uses the relevant `Printable` to convert the `A` to a `String`.
	`print` accepts the same parameters as `format` and returns `Unit`. It prints the `A` value to the console using `println`.

These steps define the three main components of our type class. First we define `Printable` —the *type class* itself:

```scala
trait Printable[A] {
  def format(value: A): String
}
```

Then we define some default *instances* of `Printable` and package them in `PrintableInstances`:

```scala
object PrintableInstances {
  implicit val stringPrintable = new Printable[String] {
    def format(input: String) = input
  }

  implicit val intPrintable = new Printable[Int] {
    def format(input: Int) = input.toString
  }
}
```

Finally we define an *interface* object, `Printable`:

```scala
object Printable {
  def format[A](input: A)(implicit p: Printable[A]): String =
    p.format(input)

  def print[A](input: A)(implicit p: Printable[A]): Unit =
    println(format(input))
}
```

**Using the Library**

The code above forms a general purpose printing library that we can use in multiple applications. Let’s define an “application” now that uses the library.

First we’ll define a data type to represent a well-known type of furry animal:

```scala
final case class Cat(name: String, age: Int, color: String)
```

Next we’ll create an implementation of `Printable` for `Cat` that returns content in the following format:

```ruby
NAME is a AGE year-old COLOR cat.
```

Finally, use the type class on the console or in a short demo app: create a `Cat` and print it to the console:

```scala
// Define a cat:
val cat = Cat(/* ... */)

// Print the cat!
```

This is a standard use of the type class pattern. First we define a set of custom data types for our application:

```scala
final case class Cat(name: String, age: Int, color: String)
```

Then we define type class instances for the types we care about. These either go into the companion object of `Cat` or a separate object to act as a namespace:

```scala
import PrintableInstances._

implicit val catPrintable = new Printable[Cat] {
  def format(cat: Cat) = {
    val name  = Printable.format(cat.name)
    val age   = Printable.format(cat.age)
    val color = Printable.format(cat.color)
    s"$name is a $age year-old $color cat."
  }
}
```

Finally, we use the type class by bringing the relevant instances into scope and using interface object/syntax. If we defined the instances in companion objects Scala brings them into scope for us automatically. Otherwise we use an `import` to access them:

```scala
val cat = Cat("Garfield", 38, "ginger and black")
// cat: Cat = Cat(Garfield,38,ginger and black)

Printable.print(cat)
// Garfield is a 38 year-old ginger and black cat.
```

**Better Syntax**

Let’s make our printing library easier to use by defining some extension methods to provide better syntax:

1. Create an object called `PrintableSyntax`.
2. Inside `PrintableSyntax` define an `implicit class PrintableOps[A]` to wrap up a value of type `A`.
3. In `PrintableOps` define the following methods:
	- `format` accepts an implicit `Printable[A]` and returns a `String` representation of the wrapped `A`;
		- `print` accepts an implicit `Printable[A]` and returns `Unit`. It prints the wrapped `A` to the console.
4. Use the extension methods to print the example `Cat` you created in the previous exercise.

First we define an `implicit class` containing our extension methods:

```scala
object PrintableSyntax {
  implicit class PrintableOps[A](value: A) {
    def format(implicit p: Printable[A]): String =
      p.format(value)

    def print(implicit p: Printable[A]): Unit =
      println(format(p))
  }
}
```

With `PrintableOps` in scope, we can call the imaginary `print` and `format` methods on any value for which Scala can locate an implicit instance of `Printable`:

```scala
import PrintableSyntax._

Cat("Garfield", 38, "ginger and black").print
// Garfield is a 38 year-old ginger and black cat.
```

We get a compile error if we haven’t defined an instance of `Printable` for the relevant type:

```scala
import java.util.Date

new Date().print
// <console>:23: error: could not find implicit value for parameter p: Printable[java.util.Date]
//        new Date().print
//                   ^
```

## 1.4 Meet Cats

In the previous section we saw how to implement type classes in Scala. In this section we will look at how type classes are implemented in Cats.

Cats is written using a modular structure that allows us to choose which type classes, instances, and interface methods we want to use. Let’s take a first look using [`cats.Show`](http://typelevel.org/cats/api/cats/Show.html) as an example.

`Show` is Cats’ equivalent of the `Printable` type class we defined in the last section. It provides a mechanism for producing developer-friendly console output without using `toString`. Here’s an abbreviated definition:

```scala
package cats

trait Show[A] {
  def show(value: A): String
}
```

### 1.4.1 Importing Type Classes

The type classes in Cats are defined in the [`cats`](http://typelevel.org/cats/api/cats/) package. We can import `Show` directly from this package:

```scala
import cats.Show
```

The companion object of every Cats type class has an `apply` method that locates an instance for any type we specify:

```scala
val showInt = Show.apply[Int]
// <console>:13: error: could not find implicit value for parameter instance: cats.Show[Int]
//        val showInt = Show.apply[Int]
//                                ^
```

Oops—that didn’t work! The `apply` method uses *implicits* to look up individual instances, so we’ll have to bring some instances into scope.

### 1.4.2 Importing Default Instances

The [`cats.instances`](http://typelevel.org/cats/api/cats/instances/) package provides default instances for a wide variety of types. We can import these as shown in the table below. Each import provides instances of all Cats’ type classes for a specific parameter type:

- [`cats.instances.int`](http://typelevel.org/cats/api/cats/instances/package$$int$) provides instances for `Int`
- [`cats.instances.string`](http://typelevel.org/cats/api/cats/instances/package$$string$) provides instances for `String`
- [`cats.instances.list`](http://typelevel.org/cats/api/cats/instances/package$$list$) provides instances for `List`
- [`cats.instances.option`](http://typelevel.org/cats/api/cats/instances/package$$option$) provides instances for `Option`
- [`cats.instances.all`](http://typelevel.org/cats/api/cats/instances/package$$all$) provides all instances that are shipped out of the box with Cats

See the [`cats.instances`](http://typelevel.org/cats/api/cats/instances/) package for a complete list of available imports.

Let’s import the instances of `Show` for `Int` and `String`:

```scala
import cats.instances.int._    // for Show
import cats.instances.string._ // for Show

val showInt:    Show[Int]    = Show.apply[Int]
val showString: Show[String] = Show.apply[String]
```

That’s better! We now have access to two instances of `Show`, and can use them to print `Ints` and `Strings`:

```scala
val intAsString: String =
  showInt.show(123)
// intAsString: String = 123

val stringAsString: String =
  showString.show("abc")
// stringAsString: String = abc
```

### 1.4.3 Importing Interface Syntax

We can make `Show` easier to use by importing the *interface syntax* from [`cats.syntax.show`](http://typelevel.org/cats/api/cats/syntax/package$$show$). This adds an extension method called `show` to any type for which we have an instance of `Show` in scope:

```scala
import cats.syntax.show._ // for show

val shownInt = 123.show
// shownInt: String = 123

val shownString = "abc".show
// shownString: String = abc
```

Cats provides separate syntax imports for each type class. We will introduce these as we encounter them in later sections and chapters.

### 1.4.4 Importing All The Things!

In this book we will use specific imports to show you exactly which instances and syntax you need in each example. However, this can be time consuming for many use cases. You should feel free to take one of the following shortcuts to simplify your imports:

- `import cats._` imports all of Cats’ type classes in one go;
- `import cats.instances.all._` imports all of the type class instances for the standard library in one go;
- `import cats.syntax.all._` imports all of the syntax in one go;
- `import cats.implicits._` imports all of the standard type class instances *and* all of the syntax in one go.

Most people start their files with the following imports, reverting to more specific imports only if they encounter naming conflicts or problems with ambiguous implicits:

```scala
import cats._
import cats.implicits._
```

### 1.4.5 Defining Custom Instances

We can define an instance of `Show` simply by implementing the trait for a given type:

```scala
import java.util.Date

implicit val dateShow: Show[Date] =
  new Show[Date] {
    def show(date: Date): String =
      s"${date.getTime}ms since the epoch."
  }
```

However, Cats also provides a couple of convenient methods to simplify the process. There are two construction methods on the companion object of `Show` that we can use to define instances for our own types:

```scala
object Show {
  // Convert a function to a \`Show\` instance:
  def show[A](f: A => String): Show[A] =
    ???

  // Create a \`Show\` instance from a \`toString\` method:
  def fromToString[A]: Show[A] =
    ???
}
```

These allow us to quickly construct instances with less ceremony than defining them from scratch:

```scala
implicit val dateShow: Show[Date] =
  Show.show(date => s"${date.getTime}ms since the epoch.")
```

As you can see, the code using construction methods is much terser than the code without. Many type classes in Cats provide helper methods like these for constructing instances, either from scratch or by transforming existing instances for other types.

### 1.4.6 Exercise: Cat Show

Re-implement the `Cat` application from the previous section using `Show` instead of `Printable`.

First let’s import everything we need from Cats: the `Show` type class, the instances for `Int` and `String`, and the interface syntax:

```scala
import cats.Show
import cats.instances.int._    // for Show
import cats.instances.string._ // for Show
import cats.syntax.show._      // for show
```

Our definition of `Cat` remains the same:

```scala
final case class Cat(name: String, age: Int, color: String)
```

In the companion object we replace our `Printable` with an instance of `Show` using one of the definition helpers discussed above:

```scala
implicit val catShow = Show.show[Cat] { cat =>
  val name  = cat.name.show
  val age   = cat.age.show
  val color = cat.color.show
  s"$name is a $age year-old $color cat."
}
```

Finally, we use the `Show` interface syntax to print our instance of `Cat`:

```scala
println(Cat("Garfield", 38, "ginger and black").show)
// Garfield is a 38 year-old ginger and black cat.
```

## 1.5 Example: Eq

We will finish off this chapter by looking at another useful type class: [`cats.Eq`](http://typelevel.org/cats/api/cats/kernel/Eq.html). `Eq` is designed to support *type-safe equality* and address annoyances using Scala’s built-in `==` operator.

Almost every Scala developer has written code like this before:

```scala
List(1, 2, 3).map(Option(_)).filter(item => item == 1)
// res0: List[Option[Int]] = List()
```

Ok, many of you won’t have made such a simple mistake as this, but the principle is sound. The predicate in the `filter` clause always returns `false` because it is comparing an `Int` to an `Option[Int]`.

This is programmer error—we should have compared `item` to `Some(1)` instead of `1`. However, it’s not technically a type error because `==` works for any pair of objects, no matter what types we compare. `Eq` is designed to add some type safety to equality checks and work around this problem.

### 1.5.1 Equality, Liberty, and Fraternity

We can use `Eq` to define type-safe equality between instances of any given type:

```scala
package cats

trait Eq[A] {
  def eqv(a: A, b: A): Boolean
  // other concrete methods based on eqv...
}
```

The interface syntax, defined in [`cats.syntax.eq`](http://typelevel.org/cats/api/cats/syntax/package$$eq$), provides two methods for performing equality checks provided there is an instance `Eq[A]` in scope:

- `===` compares two objects for equality;
- `=!=` compares two objects for inequality.

### 1.5.2 Comparing Ints

Let’s look at a few examples. First we import the type class:

```scala
import cats.Eq
```

Now let’s grab an instance for `Int`:

```scala
import cats.instances.int._ // for Eq

val eqInt = Eq[Int]
```

We can use `eqInt` directly to test for equality:

```scala
eqInt.eqv(123, 123)
// res2: Boolean = true

eqInt.eqv(123, 234)
// res3: Boolean = false
```

Unlike Scala’s `==` method, if we try to compare objects of different types using `eqv` we get a compile error:

```scala
eqInt.eqv(123, "234")
// <console>:18: error: type mismatch;
//  found   : String("234")
//  required: Int
//        eqInt.eqv(123, "234")
//                       ^
```

We can also import the interface syntax in [`cats.syntax.eq`](http://typelevel.org/cats/api/cats/syntax/package$$eq$) to use the `===` and `=!=` methods:

```scala
import cats.syntax.eq._ // for === and =!=

123 === 123
// res5: Boolean = true

123 =!= 234
// res6: Boolean = true
```

Again, comparing values of different types causes a compiler error:

```scala
123 === "123"
// <console>:20: error: type mismatch;
//  found   : String("123")
//  required: Int
//        123 === "123"
//                ^
```

### 1.5.3 Comparing Options

Now for a more interesting example— `Option[Int]`. To compare values of type `Option[Int]` we need to import instances of `Eq` for `Option` as well as `Int`:

```scala
import cats.instances.int._    // for Eq
import cats.instances.option._ // for Eq
```

Now we can try some comparisons:

```scala
Some(1) === None
// <console>:26: error: value === is not a member of Some[Int]
//        Some(1) === None
//                ^
```

We have received an error here because the types don’t quite match up. We have `Eq` instances in scope for `Int` and `Option[Int]` but the values we are comparing are of type `Some[Int]`. To fix the issue we have to re-type the arguments as `Option[Int]`:

```scala
(Some(1) : Option[Int]) === (None : Option[Int])
// res9: Boolean = false
```

We can do this in a friendlier fashion using the `Option.apply` and `Option.empty` methods from the standard library:

```scala
Option(1) === Option.empty[Int]
// res10: Boolean = false
```

or using special syntax from [`cats.syntax.option`](http://typelevel.org/cats/api/cats/syntax/package$$option$):

```scala
import cats.syntax.option._ // for some and none

1.some === none[Int]
// res11: Boolean = false

1.some =!= none[Int]
// res12: Boolean = true
```

### 1.5.4 Comparing Custom Types

We can define our own instances of `Eq` using the `Eq.instance` method, which accepts a function of type `(A, A) => Boolean` and returns an `Eq[A]`:

```scala
import java.util.Date
import cats.instances.long._ // for Eq

implicit val dateEq: Eq[Date] =
  Eq.instance[Date] { (date1, date2) =>
    date1.getTime === date2.getTime
  }

val x = new Date() // now
val y = new Date() // a bit later than now

x === x
// res13: Boolean = true

x === y
// res14: Boolean = false
```

### 1.5.5 Exercise: Equality, Liberty, and Felinity

Implement an instance of `Eq` for our running `Cat` example:

```scala
final case class Cat(name: String, age: Int, color: String)
```

Use this to compare the following pairs of objects for equality and inequality:

```scala
val cat1 = Cat("Garfield",   38, "orange and black")
val cat2 = Cat("Heathcliff", 33, "orange and black")

val optionCat1 = Option(cat1)
val optionCat2 = Option.empty[Cat]
```

First we need our Cats imports. In this exercise we’ll be using the `Eq` type class and the `Eq` interface syntax. We’ll bring instances of `Eq` into scope as we need them below:

```scala
import cats.Eq
import cats.syntax.eq._ // for ===
```

Our `Cat` class is the same as ever:

```scala
final case class Cat(name: String, age: Int, color: String)
```

We bring the `Eq` instances for `Int` and `String` into scope for the implementation of `Eq[Cat]`:

```scala
import cats.instances.int._    // for Eq
import cats.instances.string._ // for Eq

implicit val catEqual: Eq[Cat] =
  Eq.instance[Cat] { (cat1, cat2) =>
    (cat1.name  === cat2.name ) &&
    (cat1.age   === cat2.age  ) &&
    (cat1.color === cat2.color)
  }
```

Finally, we test things out in a sample application:

```scala
val cat1 = Cat("Garfield",   38, "orange and black")
// cat1: Cat = Cat(Garfield,38,orange and black)

val cat2 = Cat("Heathcliff", 32, "orange and black")
// cat2: Cat = Cat(Heathcliff,32,orange and black)

cat1 === cat2
// res17: Boolean = false

cat1 =!= cat2
// res18: Boolean = true

import cats.instances.option._ // for Eq

val optionCat1 = Option(cat1)
// optionCat1: Option[Cat] = Some(Cat(Garfield,38,orange and black))

val optionCat2 = Option.empty[Cat]
// optionCat2: Option[Cat] = None

optionCat1 === optionCat2
// res19: Boolean = false

optionCat1 =!= optionCat2
// res20: Boolean = true
```

## 1.6 Controlling Instance Selection

When working with type classes we must consider two issues that control instance selection:

- What is the relationship between an instance defined on a type and its subtypes?
	For example, if we define a `JsonWriter[Option[Int]]`, will the expression `Json.toJson(Some(1))` select this instance? (Remember that `Some` is a subtype of `Option`).
- How do we choose between type class instances when there are many available?
	What if we define two `JsonWriters` for `Person`? When we write `Json.toJson(aPerson)`, which instance is selected?

### 1.6.1 Variance

When we define type classes we can add variance annotations to the type parameter to affect the variance of the type class and the compiler’s ability to select instances during implicit resolution.

To recap Essential Scala, variance relates to subtypes. We say that `B` is a subtype of `A` if we can use a value of type `B` anywhere we expect a value of type `A`.

Co- and contravariance annotations arise when working with type constructors. For example, we denote covariance with a `+` symbol:

```scala
trait F[+A] // the "+" means "covariant"
```

**Covariance**

Covariance means that the type `F[B]` is a subtype of the type `F[A]` if `B` is a subtype of `A`. This is useful for modelling many types, including collections like `List` and `Option`:

```scala
trait List[+A]
trait Option[+A]
```

The covariance of Scala collections allows us to substitute collections of one type for another in our code. For example, we can use a `List[Circle]` anywhere we expect a `List[Shape]` because `Circle` is a subtype of `Shape`:

```scala
sealed trait Shape
case class Circle(radius: Double) extends Shape

val circles: List[Circle] = ???
val shapes: List[Shape] = circles
```

What about contravariance? We write contravariant type constructors with a `-` symbol like this:

```scala
trait F[-A]
```

**Contravariance**

Confusingly, contravariance means that the type `F[B]` is a subtype of `F[A]` if `A` is a subtype of `B`. This is useful for modelling types that represent processes, like our `JsonWriter` type class above:

```scala
trait JsonWriter[-A] {
  def write(value: A): Json
}
// defined trait JsonWriter
```

Let’s unpack this a bit further. Remember that variance is all about the ability to substitute one value for another. Consider a scenario where we have two values, one of type `Shape` and one of type `Circle`, and two `JsonWriters`, one for `Shape` and one for `Circle`:

```scala
val shape: Shape = ???
val circle: Circle = ???

val shapeWriter: JsonWriter[Shape] = ???
val circleWriter: JsonWriter[Circle] = ???

def format[A](value: A, writer: JsonWriter[A]): Json =
  writer.write(value)
```

Now ask yourself the question: “Which combinations of value and writer can I pass to `format`?” We can combine `circle` with either writer because all `Circles` are `Shapes`. Conversely, we can’t combine `shape` with `circleWriter` because not all `Shapes` are `Circles`.

This relationship is what we formally model using contravariance. `JsonWriter[Shape]` is a subtype of `JsonWriter[Circle]` because `Circle` is a subtype of `Shape`. This means we can use `shapeWriter` anywhere we expect to see a `JsonWriter[Circle]`.

**Invariance**

Invariance is actually the easiest situation to describe. It’s what we get when we don’t write a `+` or `-` in a type constructor:

```scala
trait F[A]
```

This means the types `F[A]` and `F[B]` are never subtypes of one another, no matter what the relationship between `A` and `B`. This is the default semantics for Scala type constructors.

When the compiler searches for an implicit it looks for one matching the type *or subtype*. Thus we can use variance annotations to control type class instance selection to some extent.

There are two issues that tend to arise. Let’s imagine we have an algebraic data type like:

```scala
sealed trait A
final case object B extends A
final case object C extends A
```

The issues are:

1. Will an instance defined on a supertype be selected if one is available? For example, can we define an instance for `A` and have it work for values of type `B` and `C`?
2. Will an instance for a subtype be selected in preference to that of a supertype. For instance, if we define an instance for `A` and `B`, and we have a value of type `B`, will the instance for `B` be selected in preference to `A`?

It turns out we can’t have both at once. The three choices give us behaviour as follows:

| Supertype instance used? | No | No | Yes |
| --- | --- | --- | --- |
| More specific type preferred? | No | Yes | No |

It’s clear there is no perfect system. Cats generally prefers to use invariant type classes. This allows us to specify more specific instances for subtypes if we want. It does mean that if we have, for example, a value of type `Some[Int]`, our type class instance for `Option` will not be used. We can solve this problem with a type annotation like `Some(1) : Option[Int]` or by using “smart constructors” like the `Option.apply`, `Option.empty`, `some`, and `none` methods we saw in Section 1.5.3.

## 1.7 Summary

In this chapter we took a first look at type classes. We implemented our own `Printable` type class using plain Scala before looking at two examples from Cats— `Show` and `Eq`.

We have now seen the general patterns in Cats type classes:

- The type classes themselves are generic traits in the [`cats`](http://typelevel.org/cats/api/cats/) package.
- Each type class has a companion object with, an `apply` method for materializing instances, one or more *construction* methods for creating instances, and a collection of other relevant helper methods.
- Default instances are provided via objects in the [`cats.instances`](http://typelevel.org/cats/api/cats/instances/) package, and are organized by parameter type rather than by type class.
- Many type classes have *syntax* provided via the [`cats.syntax`](http://typelevel.org/cats/api/cats/syntax/) package.

In the remaining chapters of Part I we will look at several broad and powerful type classes— `Semigroup`, `Monoid`, `Functor`, `Monad`, `Semigroupal`, `Applicative`, `Traverse`, and more. In each case we will learn what functionality the type class provides, the formal rules it follows, and how it is implemented in Cats. Many of these type classes are more abstract than `Show` or `Eq`. While this makes them harder to learn, it makes them far more useful for solving general problems in our code.

## 2 Monoids and Semigroups

In this section we explore our first type classes, **monoid** and **semigroup**. These allow us to add or combine values. There are instances for `Ints`, `Strings`, `Lists`, `Options`, and many more. Let’s start by looking at a few simple types and operations to see what common principles we can extract.

**Integer addition**

Addition of `Ints` is a binary operation that is *closed*, meaning that adding two `Ints` always produces another `Int`:

```scala
2 + 1
// res0: Int = 3
```

There is also the *identity* element `0` with the property that `a + 0 == 0 + a == a` for any `Int` `a`:

```scala
2 + 0
// res1: Int = 2

0 + 2
// res2: Int = 2
```

There are also other properties of addition. For instance, it doesn’t matter in what order we add elements because we always get the same result. This is a property known as *associativity*:

```scala
(1 + 2) + 3
// res3: Int = 6

1 + (2 + 3)
// res4: Int = 6
```

**Integer multiplication**

The same properties for addition also apply for multiplication, provided we use `1` as the identity instead of `0`:

```scala
1 * 3
// res5: Int = 3

3 * 1
// res6: Int = 3
```

Multiplication, like addition, is associative:

```scala
(1 * 2) * 3
// res7: Int = 6

1 * (2 * 3)
// res8: Int = 6
```

**String and sequence concatenation**

We can also add `Strings`, using string concatenation as our binary operator:

```scala
"One" ++ "two"
// res9: String = Onetwo
```

and the empty string as the identity:

```scala
"" ++ "Hello"
// res10: String = Hello

"Hello" ++ ""
// res11: String = Hello
```

Once again, concatenation is associative:

```scala
("One" ++ "Two") ++ "Three"
// res12: String = OneTwoThree

"One" ++ ("Two" ++ "Three")
// res13: String = OneTwoThree
```

Note that we used `++` above instead of the more usual `+` to suggest a parallel with sequences. We can do the same with other types of sequence, using concatenation as the binary operator and the empty sequence as our identity.

## 2.1 Definition of a Monoid

We’ve seen a number of “addition” scenarios above each with an associative binary addition and an identity element. It will be no surprise to learn that this is a monoid. Formally, a monoid for a type `A` is:

- an operation `combine` with type `(A, A) => A`
- an element `empty` of type `A`

This definition translates nicely into Scala code. Here is a simplified version of the definition from Cats:

```scala
trait Monoid[A] {
  def combine(x: A, y: A): A
  def empty: A
}
```

In addition to providing the `combine` and `empty` operations, monoids must formally obey several *laws*. For all values `x`, `y`, and `z`, in `A`, `combine` must be associative and `empty` must be an identity element:

```scala
def associativeLaw[A](x: A, y: A, z: A)
      (implicit m: Monoid[A]): Boolean = {
  m.combine(x, m.combine(y, z)) ==
    m.combine(m.combine(x, y), z)
}

def identityLaw[A](x: A)
      (implicit m: Monoid[A]): Boolean = {
  (m.combine(x, m.empty) == x) &&
    (m.combine(m.empty, x) == x)
}
```

Integer subtraction, for example, is not a monoid because subtraction is not associative:

```scala
(1 - 2) - 3
// res15: Int = -4

1 - (2 - 3)
// res16: Int = 2
```

In practice we only need to think about laws when we are writing our own `Monoid` instances. Unlawful instances are dangerous because they can yield unpredictable results when used with the rest of Cats’ machinery. Most of the time we can rely on the instances provided by Cats and assume the library authors know what they’re doing.

## 2.2 Definition of a Semigroup

A semigroup is just the `combine` part of a monoid. While many semigroups are also monoids, there are some data types for which we cannot define an `empty` element. For example, we have just seen that sequence concatenation and integer addition are monoids. However, if we restrict ourselves to non-empty sequences and positive integers, we are no longer able to define a sensible `empty` element. Cats has a [`NonEmptyList`](http://typelevel.org/cats/api/cats/data/NonEmptyList.html) data type that has an implementation of `Semigroup` but no implementation of `Monoid`.

A more accurate (though still simplified) definition of Cats’ [`Monoid`](http://typelevel.org/cats/api/cats/kernel/Monoid.html) is:

```scala
trait Semigroup[A] {
  def combine(x: A, y: A): A
}

trait Monoid[A] extends Semigroup[A] {
  def empty: A
}
```

We’ll see this kind of inheritance often when discussing type classes. It provides modularity and allows us to re-use behaviour. If we define a `Monoid` for a type `A`, we get a `Semigroup` for free. Similarly, if a method requires a parameter of type `Semigroup[B]`, we can pass a `Monoid[B]` instead.

## 2.3 Exercise: The Truth About Monoids

We’ve seen a few examples of monoids but there are plenty more to be found. Consider `Boolean`. How many monoids can you define for this type? For each monoid, define the `combine` and `empty` operations and convince yourself that the monoid laws hold. Use the following definitions as a starting point:

```scala
trait Semigroup[A] {
  def combine(x: A, y: A): A
}

trait Monoid[A] extends Semigroup[A] {
  def empty: A
}

object Monoid {
  def apply[A](implicit monoid: Monoid[A]) =
    monoid
}
```

There are four monoids for `Boolean`! First, we have *and* with operator `&&` and identity `true`:

```scala
implicit val booleanAndMonoid: Monoid[Boolean] =
  new Monoid[Boolean] {
    def combine(a: Boolean, b: Boolean) = a && b
    def empty = true
  }
```

Second, we have *or* with operator `||` and identity `false`:

```scala
implicit val booleanOrMonoid: Monoid[Boolean] =
  new Monoid[Boolean] {
    def combine(a: Boolean, b: Boolean) = a || b
    def empty = false
  }
```

Third, we have *exclusive or* with identity `false`:

```scala
implicit val booleanEitherMonoid: Monoid[Boolean] =
  new Monoid[Boolean] {
    def combine(a: Boolean, b: Boolean) =
      (a && !b) || (!a && b)

    def empty = false
  }
```

Finally, we have *exclusive nor* (the negation of exclusive or) with identity `true`:

```scala
implicit val booleanXnorMonoid: Monoid[Boolean] =
  new Monoid[Boolean] {
    def combine(a: Boolean, b: Boolean) =
      (!a || b) && (a || !b)

    def empty = true
  }
```

Showing that the identity law holds in each case is straightforward. Similarly associativity of the `combine` operation can be shown by enumerating the cases.

## 2.4 Exercise: All Set for Monoids

What monoids and semigroups are there for sets?

*Set union* forms a monoid along with the empty set:

```scala
implicit def setUnionMonoid[A]: Monoid[Set[A]] =
  new Monoid[Set[A]] {
    def combine(a: Set[A], b: Set[A]) = a union b
    def empty = Set.empty[A]
  }
```

We need to define `setUnionMonoid` as a method rather than a value so we can accept the type parameter `A`. The type parameter allows us to use the same definition to summon `Monoids` for `Sets` of any type of data:

```scala
val intSetMonoid = Monoid[Set[Int]]
val strSetMonoid = Monoid[Set[String]]

intSetMonoid.combine(Set(1, 2), Set(2, 3))
// res2: Set[Int] = Set(1, 2, 3)

strSetMonoid.combine(Set("A", "B"), Set("B", "C"))
// res3: Set[String] = Set(A, B, C)
```

Set intersection forms a semigroup, but doesn’t form a monoid because it has no identity element:

```scala
implicit def setIntersectionSemigroup[A]: Semigroup[Set[A]] =
  new Semigroup[Set[A]] {
    def combine(a: Set[A], b: Set[A]) =
      a intersect b
  }
```

Set complement and set difference are not associative, so they cannot be considered for either monoids or semigroups. However, symmetric difference (the union less the intersection) does also form a monoid with the empty set:

```scala
implicit def symDiffMonoid[A]: Monoid[Set[A]] =
  new Monoid[Set[A]] {
    def combine(a: Set[A], b: Set[A]): Set[A] =
      (a diff b) union (b diff a)
    def empty: Set[A] = Set.empty
  }
```

## 2.5 Monoids in Cats

Now we’ve seen what monoids are, let’s look at their implementation in Cats. Once again we’ll look at the three main aspects of the implementation: the *type class*, the *instances*, and the *interface*.

### 2.5.1 The Monoid Type Class

The monoid type class is `cats.kernel.Monoid`, which is aliased as [`cats.Monoid`](http://typelevel.org/cats/api/cats/kernel/Monoid.html). `Monoid` extends `cats.kernel.Semigroup`, which is aliased as [`cats.Semigroup`](http://typelevel.org/cats/api/cats/kernel/Semigroup.html). When using Cats we normally import type classes from the [`cats`](http://typelevel.org/cats/api/cats/) package:

```scala
import cats.Monoid
import cats.Semigroup
```

*Cats Kernel?*

Cats Kernel is a subproject of Cats providing a small set of typeclasses for libraries that don’t require the full Cats toolbox. While these core type classes are technically defined in the [`cats.kernel`](http://typelevel.org/cats/api/cats/kernel/) package, they are all aliased to the [`cats`](http://typelevel.org/cats/api/cats/) package so we rarely need to be aware of the distinction.

The Cats Kernel type classes covered in this book are [`Eq`](http://typelevel.org/cats/api/cats/kernel/Eq.html), [`Semigroup`](http://typelevel.org/cats/api/cats/kernel/Semigroup.html), and [`Monoid`](http://typelevel.org/cats/api/cats/kernel/Monoid.html). All the other type classes we cover are part of the main Cats project and are defined directly in the [`cats`](http://typelevel.org/cats/api/cats/) package.

### 2.5.2 Monoid Instances

`Monoid` follows the standard Cats pattern for the user interface: the companion object has an `apply` method that returns the type class instance for a particular type. For example, if we want the monoid instance for `String`, and we have the correct implicits in scope, we can write the following:

```scala
import cats.Monoid
import cats.instances.string._ // for Monoid

Monoid[String].combine("Hi ", "there")
// res0: String = Hi there

Monoid[String].empty
// res1: String = ""
```

which is equivalent to:

```scala
Monoid.apply[String].combine("Hi ", "there")
// res2: String = Hi there

Monoid.apply[String].empty
// res3: String = ""
```

As we know, `Monoid` extends `Semigroup`. If we don’t need `empty` we can equivalently write:

```scala
import cats.Semigroup

Semigroup[String].combine("Hi ", "there")
// res4: String = Hi there
```

The type class instances for `Monoid` are organised under `cats.instances` in the standard way described in [Chapter 1](https://books.underscore.io/scala-with-cats/scala-with-cats.html#importing-default-instances). For example, if we want to pull in instances for `Int` we import from [`cats.instances.int`](http://typelevel.org/cats/api/cats/instances/package$$int$):

```scala
import cats.Monoid
import cats.instances.int._ // for Monoid

Monoid[Int].combine(32, 10)
// res5: Int = 42
```

Similarly, we can assemble a `Monoid[Option[Int]]` using instances from [`cats.instances.int`](http://typelevel.org/cats/api/cats/instances/package$$int$) and [`cats.instances.option`](http://typelevel.org/cats/api/cats/instances/package$$option$):

```scala
import cats.Monoid
import cats.instances.int._    // for Monoid
import cats.instances.option._ // for Monoid

val a = Option(22)
// a: Option[Int] = Some(22)

val b = Option(20)
// b: Option[Int] = Some(20)

Monoid[Option[Int]].combine(a, b)
// res6: Option[Int] = Some(42)
```

Refer back to [Chapter 1](https://books.underscore.io/scala-with-cats/scala-with-cats.html#importing-default-instances) for a more comprehensive list of imports.

### 2.5.3 Monoid Syntax

Cats provides syntax for the `combine` method in the form of the `|+|` operator. Because `combine` technically comes from `Semigroup`, we access the syntax by importing from [`cats.syntax.semigroup`](http://typelevel.org/cats/api/cats/syntax/package$$semigroup$):

```scala
import cats.instances.string._ // for Monoid
import cats.syntax.semigroup._ // for |+|

val stringResult = "Hi " |+| "there" |+| Monoid[String].empty
// stringResult: String = Hi there

import cats.instances.int._ // for Monoid

val intResult = 1 |+| 2 |+| Monoid[Int].empty
// intResult: Int = 3
```

### 2.5.4 Exercise: Adding All The Things

The cutting edge *SuperAdder v3.5a-32* is the world’s first choice for adding together numbers. The main function in the program has signature `def add(items: List[Int]): Int`. In a tragic accident this code is deleted! Rewrite the method and save the day!

We can write the addition as a simple `foldLeft` using `0` and the `+` operator:

```scala
def add(items: List[Int]): Int =
  items.foldLeft(0)(_ + _)
```

We can alternatively write the fold using `Monoids`, although there’s not a compelling use case for this yet:

```scala
import cats.Monoid
import cats.instances.int._    // for Monoid
import cats.syntax.semigroup._ // for |+|

def add(items: List[Int]): Int =
  items.foldLeft(Monoid[Int].empty)(_ |+| _)
```

Well done! SuperAdder’s market share continues to grow, and now there is demand for additional functionality. People now want to add `List[Option[Int]]`. Change `add` so this is possible. The SuperAdder code base is of the highest quality, so make sure there is no code duplication!

Now there is a use case for `Monoids`. We need a single method that adds `Ints` and instances of `Option[Int]`. We can write this as a generic method that accepts an implicit `Monoid` as a parameter:

```scala
import cats.Monoid
import cats.instances.int._    // for Monoid
import cats.syntax.semigroup._ // for |+|

def add[A](items: List[A])(implicit monoid: Monoid[A]): A =
  items.foldLeft(monoid.empty)(_ |+| _)
```

We can optionally use Scala’s *context bound* syntax to write the same code in a friendlier way:

```scala
def add[A: Monoid](items: List[A]): A =
  items.foldLeft(Monoid[A].empty)(_ |+| _)
```

We can use this code to add values of type `Int` and `Option[Int]` as requested:

```scala
import cats.instances.int._ // for Monoid

add(List(1, 2, 3))
// res9: Int = 6

import cats.instances.option._ // for Monoid

add(List(Some(1), None, Some(2), None, Some(3)))
// res10: Option[Int] = Some(6)
```

Note that if we try to add a list consisting entirely of `Some` values, we get a compile error:

```scala
add(List(Some(1), Some(2), Some(3)))
// <console>:61: error: could not find implicit value for evidence parameter of type cats.Monoid[Some[Int]]
//        add(List(Some(1), Some(2), Some(3)))
//           ^
```

This happens because the inferred type of the list is `List[Some[Int]]`, while Cats will only generate a `Monoid` for `Option[Int]`. We’ll see how to get around this in a moment.

SuperAdder is entering the POS (point-of-sale, not the other POS) market. Now we want to add up `Orders`:

```scala
case class Order(totalCost: Double, quantity: Double)
```

We need to release this code really soon so we can’t make any modifications to `add`. Make it so!

Easy—we simply define a monoid instance for `Order`!

```scala
implicit val monoid: Monoid[Order] = new Monoid[Order] {
  def combine(o1: Order, o2: Order) =
    Order(
      o1.totalCost + o2.totalCost,
      o1.quantity + o2.quantity
    )

  def empty = Order(0, 0)
}
```

## 2.6 Applications of Monoids

We now know what a monoid is—an abstraction of the concept of adding or combining—but where is it useful? Here are a few big ideas where monoids play a major role. These are explored in more detail in case studies later in the book.

### 2.6.1 Big Data

In big data applications like Spark and Hadoop we distribute data analysis over many machines, giving fault tolerance and scalability. This means each machine will return results over a portion of the data, and we must then combine these results to get our final result. In the vast majority of cases this can be viewed as a monoid.

If we want to calculate how many total visitors a web site has received, that means calculating an `Int` on each portion of the data. We know the monoid instance of `Int` is addition, which is the right way to combine partial results.

If we want to find out how many unique visitors a website has received, that’s equivalent to building a `Set[User]` on each portion of the data. We know the monoid instance for `Set` is the set union, which is the right way to combine partial results.

If we want to calculate 99% and 95% response times from our server logs, we can use a data structure called a `QTree` for which there is a monoid.

Hopefully you get the idea. Almost every analysis that we might want to do over a large data set is a monoid, and therefore we can build an expressive and powerful analytics system around this idea. This is exactly what Twitter’s Algebird and Summingbird projects have done. We explore this idea further in the [map-reduce](https://books.underscore.io/scala-with-cats/scala-with-cats.html#map-reduce) case study.

### 2.6.2 Distributed Systems

In a distributed system, different machines may end up with different views of data. For example, one machine may receive an update that other machines did not receive. We would like to reconcile these different views, so every machine has the same data if no more updates arrive. This is called *eventual consistency*.

A particular class of data types support this reconciliation. These data types are called commutative replicated data types (CRDTs). The key operation is the ability to merge two data instances, with a result that captures all the information in both instances. This operation relies on having a monoid instance. We explore this idea further in the CRDT case study.

### 2.6.3 Monoids in the Small

The two examples above are cases where monoids inform the entire system architecture. There are also many cases where having a monoid around makes it easier to write a small code fragment. We’ll see lots of examples in the case studies in this book.

## 2.7 Summary

We hit a big milestone in this chapter—we covered our first type classes with fancy functional programming names:

- a `Semigroup` represents an addition or combination operation;
- a `Monoid` extends a `Semigroup` by adding an identity or “zero” element.

We can use `Semigroups` and `Monoids` by importing three things: the type classes themselves, the instances for the types we care about, and the semigroup syntax to give us the `|+|` operator:

```scala
import cats.Monoid
import cats.instances.string._ // for Monoid
import cats.syntax.semigroup._ // for |+|

"Scala" |+| " with " |+| "Cats"
// res0: String = Scala with Cats
```

With the correct instances in scope, we can set about adding anything we want:

```scala
import cats.instances.int._    // for Monoid
import cats.instances.option._ // for Monoid

Option(1) |+| Option(2)
// res1: Option[Int] = Some(3)

import cats.instances.map._ // for Monoid

val map1 = Map("a" -> 1, "b" -> 2)
val map2 = Map("b" -> 3, "d" -> 4)

map1 |+| map2
// res3: Map[String,Int] = Map(b -> 5, d -> 4, a -> 1)

import cats.instances.tuple._  // for Monoid

val tuple1 = ("hello", 123)
val tuple2 = ("world", 321)

tuple1 |+| tuple2
// res6: (String, Int) = (helloworld,444)
```

We can also write generic code that works with any type for which we have an instance of `Monoid`:

```scala
def addAll[A](values: List[A])
      (implicit monoid: Monoid[A]): A =
  values.foldRight(monoid.empty)(_ |+| _)

addAll(List(1, 2, 3))
// res7: Int = 6

addAll(List(None, Some(1), Some(2)))
// res8: Option[Int] = Some(3)
```

`Monoids` are a great gateway to Cats. They’re easy to understand and simple to use. However, they’re just the tip of the iceberg in terms of the abstractions Cats enables us to make. In the next chapter we’ll look at *functors*, the type class personification of the beloved `map` method. That’s where the fun really begins!

## 3 Functors

In this chapter we will investigate **functors**, an abstraction that allows us to represent sequences of operations within a context such as a `List`, an `Option`, or any one of a thousand other possibilities. Functors on their own aren’t so useful, but special cases of functors such as **monads** and **applicative functors** are some of the most commonly used abstractions in Cats.

## 3.1 Examples of Functors

Informally, a functor is anything with a `map` method. You probably know lots of types that have this: `Option`, `List`, and `Either`, to name a few.

We typically first encounter `map` when iterating over `Lists`. However, to understand functors we need to think of the method in another way. Rather than traversing the list, we should think of it as transforming all of the values inside in one go. We specify the function to apply, and `map` ensures it is applied to every item. The values change but the structure of the list remains the same:

```scala
List(1, 2, 3).map(n => n + 1)
// res0: List[Int] = List(2, 3, 4)
```

Similarly, when we `map` over an `Option`, we transform the contents but leave the `Some` or `None` context unchanged. The same principle applies to `Either` with its `Left` and `Right` contexts. This general notion of transformation, along with the common pattern of type signatures shown in Figure 1, is what connects the behaviour of `map` across different data types.

![Figure 1: Type chart: mapping over List, Option, and Either](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjExNjBweCIgdmlld0JveD0iMCAwIDE3NjEgMTE2MCIgdmVyc2lvbj0iMS4xIiB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHhtbG5zOnhsaW5rPSJodHRwOi8vd3d3LnczLm9yZy8xOTk5L3hsaW5rIj4KICAgIDwhLS0gR2VuZXJhdG9yOiBTa2V0Y2ggNDMuMiAoMzkwNjkpIC0gaHR0cDovL3d3dy5ib2hlbWlhbmNvZGluZy5jb20vc2tldGNoIC0tPgogICAgPHRpdGxlPmxpc3Qtb3B0aW9uLWVpdGhlci1tYXA8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8Y2lyY2xlIGlkPSJwYXRoLTEiIGN4PSI3MjkiIGN5PSIxNDAiIHI9IjgwIj48L2NpcmNsZT4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0yIiBwb2ludHM9IjEwMzkuNTk1MDkgMTk0IDk4Ni42OTQ0MTQgMjIxLjgxMTUyOSA5OTYuNzk3NTQzIDE2Mi45MDU3NjUgOTU0IDEyMS4xODg0NzEgMTAxMy4xNDQ3NSAxMTIuNTk0MjM1IDEwMzkuNTk1MDkgNTkgMTA2Ni4wNDU0MiAxMTIuNTk0MjM1IDExMjUuMTkwMTcgMTIxLjE4ODQ3MSAxMDgyLjM5MjYzIDE2Mi45MDU3NjUgMTA5Mi40OTU3NiAyMjEuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMyIgcG9pbnRzPSI4NTEgMTIwIDg5MSAxMjAgODkxIDEwMCA5MzEgMTM5LjQ5Nzc2NyA4OTEgMTgwIDg5MSAxNjAgODUxIDE2MCI+PC9wb2x5Z29uPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTQiIGN4PSI2My41NjE0MzM0IiBjeT0iNjMuNjQyNDA1MSIgcng9IjYzLjU2MTQzMzQiIHJ5PSI2My42NDI0MDUxIj48L2VsbGlwc2U+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNSIgcG9pbnRzPSIyNDkuMzU0MzggMTI2LjY0MTU5IDIwNS42MDY5NDEgMTQ5LjY0OTE0MyAyMTMuOTYxOTU4IDEwMC45MTgzNjUgMTc4LjU2OTUzNiA2Ni40MDcwMzYgMjI3LjQ4MDY2IDU5LjI5NzMxMTMgMjQ5LjM1NDM4IDE0Ljk2MDU4NDggMjcxLjIyODEgNTkuMjk3MzExMyAzMjAuMTM5MjI0IDY2LjQwNzAzNiAyODQuNzQ2ODAyIDEwMC45MTgzNjUgMjkzLjEwMTgxOSAxNDkuNjQ5MTQzIj48L3BvbHlnb24+CiAgICAgICAgPHBhdGggZD0iTTIwLjA1ODgwOCwxNTUuNzY4NzUzIEMzNC42ODE4MjE0LDE3MS44OTMxMTkgNTUuNjc1MTg4LDE4MiA3OSwxODIgQzEyMy4xODI3OCwxODIgMTU5LDE0NS43MzUwNjUgMTU5LDEwMSBDMTU5LDc3Ljc0NTQ4MDIgMTQ5LjMyMTQ0Niw1Ni43Nzk3NjQ2IDEzMy44MjA0MjIsNDIuMDA3MTM4OSBMMjAuMDU4ODA4LDE1NS43Njg3NTMgWiIgaWQ9InBhdGgtNiI+PC9wYXRoPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTciIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTM4Ljk0MTE5MiIgaGVpZ2h0PSIxMzkuOTkyODYxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNiI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwYXRoIGQ9Ik0yMy45MjYwMTE1LDE1OC4wNTg4MzcgQzkuMTU4NTA1MjMsMTQzLjU0NDY0NCAtMS40MjEwODU0N2UtMTQsMTIzLjM0MTg2NCAtMS40MjEwODU0N2UtMTQsMTAxIEMtMS40MjEwODU0N2UtMTQsNTYuODE3MjIgMzUuODE3MjIsMjEgODAsMjEgQzEwMi4zNDE4NjQsMjEgMTIyLjU0NDY0NCwzMC4xNTg1MDUyIDEzNy4wNTg4MzcsNDQuOTI2MDExNSBMMjMuOTI2MDExNSwxNTguMDU4ODM3IFoiIGlkPSJwYXRoLTgiPjwvcGF0aD4KICAgICAgICA8cGF0aCBkPSJNMTA5My41NTgwNiwxNDMuMTk0MTQ2IEwxMDg3LDE4MS40MzA1OTMgTDExMzkuOTAwNjcsMTUzLjYxOTA2NCBMMTE5Mi44MDEzNSwxODEuNDMwNTkzIEwxMTgyLjY5ODIyLDEyMi41MjQ4MjggTDEyMjUuNDk1NzYsODAuODA3NTM0IEwxMTY2LjM1MTAxLDcyLjIxMzI5ODggTDExNjUuNzUyMjEsNzEgTDEwOTMuNTU4MDYsMTQzLjE5NDE0NiBaIiBpZD0icGF0aC05Ij48L3BhdGg+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTM4LjQ5NTc1OSIgaGVpZ2h0PSIxMTAuNDMwNTkzIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwYXRoIGQ9Ik0xMDkxLjk3NzgsMTUxLjAwNzA1MyBMMTA5Ni43OTc1NCwxMjIuOTA1NzY1IEwxMDU0LDgxLjE4ODQ3MDUgTDExMTMuMTQ0NzUsNzIuNTk0MjM1MyBMMTEzOS41OTUwOSwxOSBMMTE2Ni4wNDU0Miw3Mi41OTQyMzUzIEwxMTY5LjgzOTMzLDczLjE0NTUyMTcgTDEwOTEuOTc3OCwxNTEuMDA3MDUzIFoiIGlkPSJwYXRoLTExIj48L3BhdGg+CiAgICAgICAgPGNpcmNsZSBpZD0icGF0aC0xMiIgY3g9IjcyOSIgY3k9IjE0MCIgcj0iODAiPjwvY2lyY2xlPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTEzIiBwb2ludHM9IjEwMzkuNTk1MDkgMTk0IDk4Ni42OTQ0MTQgMjIxLjgxMTUyOSA5OTYuNzk3NTQzIDE2Mi45MDU3NjUgOTU0IDEyMS4xODg0NzEgMTAxMy4xNDQ3NSAxMTIuNTk0MjM1IDEwMzkuNTk1MDkgNTkgMTA2Ni4wNDU0MiAxMTIuNTk0MjM1IDExMjUuMTkwMTcgMTIxLjE4ODQ3MSAxMDgyLjM5MjYzIDE2Mi45MDU3NjUgMTA5Mi40OTU3NiAyMjEuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMTQiIHBvaW50cz0iODUxIDEyMCA4OTEgMTIwIDg5MSAxMDAgOTMxIDEzOS40OTc3NjcgODkxIDE4MCA4OTEgMTYwIDg1MSAxNjAiPjwvcG9seWdvbj4KICAgICAgICA8Y2lyY2xlIGlkPSJwYXRoLTE1IiBjeD0iODAiIGN5PSI4MCIgcj0iODAiPjwvY2lyY2xlPgogICAgICAgIDxjaXJjbGUgaWQ9InBhdGgtMTYiIGN4PSIxMDAiIGN5PSIxMDAiIHI9IjgwIj48L2NpcmNsZT4KICAgICAgICA8Y2lyY2xlIGlkPSJwYXRoLTE3IiBjeD0iMTIwIiBjeT0iMTIwIiByPSI4MCI+PC9jaXJjbGU+CiAgICAgICAgPGNpcmNsZSBpZD0icGF0aC0xOCIgY3g9IjcyNyIgY3k9IjE0MyIgcj0iODAiPjwvY2lyY2xlPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTE5IiBwb2ludHM9IjEwMzcuNTk1MDkgMTk3IDk4NC42OTQ0MTQgMjI0LjgxMTUyOSA5OTQuNzk3NTQzIDE2NS45MDU3NjUgOTUyIDEyNC4xODg0NzEgMTAxMS4xNDQ3NSAxMTUuNTk0MjM1IDEwMzcuNTk1MDkgNjIgMTA2NC4wNDU0MiAxMTUuNTk0MjM1IDExMjMuMTkwMTcgMTI0LjE4ODQ3MSAxMDgwLjM5MjYzIDE2NS45MDU3NjUgMTA5MC40OTU3NiAyMjQuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMjAiIHBvaW50cz0iODUuNTk1MDg2NSAxMzUgMzIuNjk0NDEzOCAxNjIuODExNTI5IDQyLjc5NzU0MzIgMTAzLjkwNTc2NSAtMS4xNzIzOTU1MWUtMTMgNjIuMTg4NDcwNSA1OS4xNDQ3NTAxIDUzLjU5NDIzNTMgODUuNTk1MDg2NSAwIDExMi4wNDU0MjMgNTMuNTk0MjM1MyAxNzEuMTkwMTczIDYyLjE4ODQ3MDUgMTI4LjM5MjYzIDEwMy45MDU3NjUgMTM4LjQ5NTc1OSAxNjIuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMjEiIHBvaW50cz0iMTAxLjU5NTA4NiAxNTUgNDguNjk0NDEzOCAxODIuODExNTI5IDU4Ljc5NzU0MzIgMTIzLjkwNTc2NSAxNiA4Mi4xODg0NzA1IDc1LjE0NDc1MDEgNzMuNTk0MjM1MyAxMDEuNTk1MDg2IDIwIDEyOC4wNDU0MjMgNzMuNTk0MjM1MyAxODcuMTkwMTczIDgyLjE4ODQ3MDUgMTQ0LjM5MjYzIDEyMy45MDU3NjUgMTU0LjQ5NTc1OSAxODIuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMjIiIHBvaW50cz0iMTE5LjU5NTA4NiAxNzggNjYuNjk0NDEzOCAyMDUuODExNTI5IDc2Ljc5NzU0MzIgMTQ2LjkwNTc2NSAzNCAxMDUuMTg4NDcxIDkzLjE0NDc1MDEgOTYuNTk0MjM1MyAxMTkuNTk1MDg2IDQzIDE0Ni4wNDU0MjMgOTYuNTk0MjM1MyAyMDUuMTkwMTczIDEwNS4xODg0NzEgMTYyLjM5MjYzIDE0Ni45MDU3NjUgMTcyLjQ5NTc1OSAyMDUuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMjMiIHBvaW50cz0iODQ5IDEyMyA4ODkgMTIzIDg4OSAxMDMgOTI5IDE0Mi40OTc3NjcgODg5IDE4MyA4ODkgMTYzIDg0OSAxNjMiPjwvcG9seWdvbj4KICAgIDwvZGVmcz4KICAgIDxnIGlkPSJQYWdlLTEiIHN0cm9rZT0ibm9uZSIgc3Ryb2tlLXdpZHRoPSIxIiBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPgogICAgICAgIDxnIGlkPSJsaXN0LW9wdGlvbi1laXRoZXItbWFwIj4KICAgICAgICAgICAgPGcgaWQ9ImVpdGhlci1tYXAiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDAuMDAwMDAwLCA4MDAuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3NjAiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xLUNvcHktMiI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxjaXJjbGUgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI3MjkiIGN5PSIxNDAiIHI9Ijc4Ij48L2NpcmNsZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEtQ29weS0yIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMiI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik05ODkuMzUwNjc2LDIxOC4xNTU0OTggTDk5OC43Njg3NiwxNjMuMjQzODU1IEw5OTguOTQ2NTA0LDE2Mi4yMDc1MjUgTDk5OC4xOTM1NjcsMTYxLjQ3MzU5MiBMOTU4LjI5NzkyMiwxMjIuNTg0OTUgTDEwMTMuNDMyMzUsMTE0LjU3MzQ0OSBMMTAxNC40NzI4OCwxMTQuNDIyMjUxIEwxMDE0LjkzODIyLDExMy40NzkzNjcgTDEwMzkuNTk1MDksNjMuNTE5MTAyOSBMMTA2NC4yNTE5NSwxMTMuNDc5MzY3IEwxMDY0LjcxNzI5LDExNC40MjIyNTEgTDEwNjUuNzU3ODMsMTE0LjU3MzQ0OSBMMTEyMC44OTIyNSwxMjIuNTg0OTUgTDEwODAuOTk2NjEsMTYxLjQ3MzU5MiBMMTA4MC4yNDM2NywxNjIuMjA3NTI1IEwxMDgwLjQyMTQxLDE2My4yNDM4NTUgTDEwODkuODM5NSwyMTguMTU1NDk4IEwxMDQwLjUyNTc3LDE5Mi4yMjk3MzcgTDEwMzkuNTk1MDksMTkxLjc0MDQ0OSBMMTAzOC42NjQ0LDE5Mi4yMjk3MzcgTDk4OS4zNTA2NzYsMjE4LjE1NTQ5OCBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUGF0aC0xLUNvcHktMyI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjMDAwMDAwIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNODUzLDEyMiBMODkxLDEyMiBMODkzLDEyMiBMODkzLDEyMCBMODkzLDEwNC43ODU2MTUgTDkyOC4xNzE1MTcsMTM5LjUxNTUyNSBMODkzLDE3NS4xMjg2NDkgTDg5MywxNjAgTDg5MywxNTggTDg5MSwxNTggTDg1MywxNTggTDg1MywxMjIgWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTQiIGZpbGw9IiNGNkE2MjMiIHBvaW50cz0iMTE4MSAxMjAgMTIyMSAxMjAgMTIyMSAxMDAgMTI2MSAxMzkuNDk3NzY3IDEyMjEgMTgwIDEyMjEgMTYwIDExODEgMTYwIj48L3BvbHlnb24+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iRWl0aGVyW0UsLUFdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTczLjgiIHk9IjMxNCI+RWl0aGVyW0UsIEFdPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSJtYXAtY29weS0yIiBmb250LWZhbWlseT0iRmlyYU1vbm8tQm9sZCwgRmlyYSBNb25vIiBmb250LXNpemU9IjY0IiBmb250LXdlaWdodD0iYm9sZCIgZmlsbD0iI0Y2QTYyMyI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjQ5OC40IiB5PSIxNTYiPm1hcDwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iRWl0aGVyW0UsLUJdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTMwNS44IiB5PSIzMTQiPkVpdGhlcltFLCBCXTwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1CLUNvcHktMiIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjgyNS40IiB5PSIzMTQiPkEgPSZndDsgQjwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtMTAiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDE2MC4wMDAwMDAsIDU1LjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxODUuODc3MTMzLCAyMC4zMjI3ODUpIj4KICAgICAgICAgICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNCI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgICAgICA8ZWxsaXBzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9IjYzLjU2MTQzMzQiIGN5PSI2My42NDI0MDUxIiByeD0iNjEuNTYxNDMzNCIgcnk9IjYxLjY0MjQwNTEiPjwvZWxsaXBzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUG9seWdvbi0yIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgcG9pbnRzPSI2Mi42MjkyMzkxIDIwLjMyMjc4NDggMTI0Ljk4NjM0OCA2NS42ODU1OTExIDEwMS4xNjgwNTIgMTM5LjA4NDE1MyAyNC4wOTA0MjY0IDEzOS4wODQxNTMgMC4yNzIxMzAxNzYgNjUuNjg1NTkxMSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgICAgIDxwYXRoIGQ9Ik0xODEuMDY5OTY2LDAuNTM0ODEwMTI3IEwxMjIuMzE1NywxNjguNDY1MTkiIGlkPSJMaW5lIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSI+PC9wYXRoPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTExIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMzAwLjAwMDAwMCwgNTkuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IlN0YXItMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik0yMDguMjYzMDYyLDE0NS45OTI1MTcgTDIxNS45MzMxOTUsMTAxLjI1NjMzOCBMMjE2LjExMDgyNywxMDAuMjIwMjk1IEwyMTUuMzU4MjM2LDk5LjQ4NjQzOTYgTDE4Mi44NjYzNzgsNjcuODAzNDY1OSBMMjI3Ljc2ODM1Nyw2MS4yNzY1MTA5IEwyMjguODA4OTk4LDYxLjEyNTI0MzIgTDIyOS4yNzQyNTcsNjAuMTgyMTkwMiBMMjQ5LjM1NDM4LDE5LjQ4MDk3NzUgTDI2OS40MzQ1MDMsNjAuMTgyMTkwMiBMMjY5Ljg5OTc2Miw2MS4xMjUyNDMyIEwyNzAuOTQwNDAzLDYxLjI3NjUxMDkgTDMxNS44NDIzODIsNjcuODAzNDY1OSBMMjgzLjM1MDUyNCw5OS40ODY0Mzk2IEwyODIuNTk3OTMzLDEwMC4yMjAyOTUgTDI4Mi43NzU1NjUsMTAxLjI1NjMzOCBMMjkwLjQ0NTY5OCwxNDUuOTkyNTE3IEwyNTAuMjg1MzIxLDEyNC44NzE0NjQgTDI0OS4zNTQzOCwxMjQuMzgxODY1IEwyNDguNDIzNDM5LDEyNC44NzE0NjQgTDIwOC4yNjMwNjIsMTQ1Ljk5MjUxNyBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQb2x5Z29uLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBwb2ludHM9IjYyLjA0NTA3OTMgMjAuMjAyNTMxNiAxMjQuMDkwMTU5IDY1LjI5NjkxODkgMTAwLjM5MTA0NyAxMzguMjYxMTcgMjMuNjk5MTExNSAxMzguMjYxMTcgOS40NTkxMDAxN2UtMTQgNjUuMjk2OTE4OSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgICAgIDxwYXRoIGQ9Ik0xNzkuMTAwOTkzLDAuNTMxNjQ1NTcgTDEyMC42NDA3MjgsMTY3LjQ2ODM1NCIgaWQ9IkxpbmUiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIj48L3BhdGg+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Im9wdGlvbi1tYXAiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEuMDAwMDAwLCA0MDMuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3NjAiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtNCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMjc5LjAwMDAwMCwgMzguMDAwMDAwKSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBpZD0iQ29tYmluZWQtU2hhcGUiIHN0cm9rZT0iIzlCOUI5QiIgbWFzaz0idXJsKCNtYXNrLTcpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHN0cm9rZS1kYXNoYXJyYXk9IjEwLDUiIHhsaW5rOmhyZWY9IiNwYXRoLTYiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJDb21iaW5lZC1TaGFwZSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC04Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik0yMy45MzE0MjQ4LDE1NS4yMjQ5OTYgQzkuOTY4NTY3MTYsMTQwLjc5NDc4NyAyLDEyMS41MzI0MDQgMiwxMDEgQzIsNTcuOTIxNzg5NSAzNi45MjE3ODk1LDIzIDgwLDIzIEMxMDAuNTMyNDA0LDIzIDExOS43OTQ3ODcsMzAuOTY4NTY3MiAxMzQuMjI0OTk2LDQ0LjkzMTQyNDggTDIzLjkzMTQyNDgsMTU1LjIyNDk5NiBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjEwMjIiIHk9IjIiIHdpZHRoPSIxOTYiIGhlaWdodD0iMTk2IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDI1OS4wMDAwMDAsIDM4LjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgaWQ9IkNvbWJpbmVkLVNoYXBlIiBzdHJva2U9IiM5QjlCOUIiIG1hc2s9InVybCgjbWFzay0xMCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgc3Ryb2tlLWRhc2hhcnJheT0iMTAsNSIgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IkNvbWJpbmVkLVNoYXBlIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTExIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik0xMDk1LjAxMjYzLDE0NS4xNDM3OTUgTDEwOTguNzY4NzYsMTIzLjI0Mzg1NSBMMTA5OC45NDY1LDEyMi4yMDc1MjUgTDEwOTguMTkzNTcsMTIxLjQ3MzU5MiBMMTA1OC4yOTc5Miw4Mi41ODQ5NTAxIEwxMTEzLjQzMjM1LDc0LjU3MzQ0OTMgTDExMTQuNDcyODgsNzQuNDIyMjUwOCBMMTExNC45MzgyMiw3My40NzkzNjY3IEwxMTM5LjU5NTA5LDIzLjUxOTEwMjkgTDExNjQuMjUxOTUsNzMuNDc5MzY2NyBMMTE2NC43MTcyOSw3NC40MjIyNTA4IEwxMTY1LjYwNTE2LDc0LjU1MTI2NSBMMTA5NS4wMTI2MywxNDUuMTQzNzk1IFoiPjwvcGF0aD4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iMiIgeT0iMiIgd2lkdGg9IjE5NiIgaGVpZ2h0PSIxOTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMTIiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxjaXJjbGUgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI3MjkiIGN5PSIxNDAiIHI9Ijc4Ij48L2NpcmNsZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik05ODkuMzUwNjc2LDIxOC4xNTU0OTggTDk5OC43Njg3NiwxNjMuMjQzODU1IEw5OTguOTQ2NTA0LDE2Mi4yMDc1MjUgTDk5OC4xOTM1NjcsMTYxLjQ3MzU5MiBMOTU4LjI5NzkyMiwxMjIuNTg0OTUgTDEwMTMuNDMyMzUsMTE0LjU3MzQ0OSBMMTAxNC40NzI4OCwxMTQuNDIyMjUxIEwxMDE0LjkzODIyLDExMy40NzkzNjcgTDEwMzkuNTk1MDksNjMuNTE5MTAyOSBMMTA2NC4yNTE5NSwxMTMuNDc5MzY3IEwxMDY0LjcxNzI5LDExNC40MjIyNTEgTDEwNjUuNzU3ODMsMTE0LjU3MzQ0OSBMMTEyMC44OTIyNSwxMjIuNTg0OTUgTDEwODAuOTk2NjEsMTYxLjQ3MzU5MiBMMTA4MC4yNDM2NywxNjIuMjA3NTI1IEwxMDgwLjQyMTQxLDE2My4yNDM4NTUgTDEwODkuODM5NSwyMTguMTU1NDk4IEwxMDQwLjUyNTc3LDE5Mi4yMjk3MzcgTDEwMzkuNTk1MDksMTkxLjc0MDQ0OSBMMTAzOC42NjQ0LDE5Mi4yMjk3MzcgTDk4OS4zNTA2NzYsMjE4LjE1NTQ5OCBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUGF0aC0xIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiMwMDAwMDAiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMTQiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNODUzLDEyMiBMODkxLDEyMiBMODkzLDEyMiBMODkzLDEyMCBMODkzLDEwNC43ODU2MTUgTDkyOC4xNzE1MTcsMTM5LjUxNTUyNSBMODkzLDE3NS4xMjg2NDkgTDg5MywxNjAgTDg5MywxNTggTDg5MSwxNTggTDg1MywxNTggTDg1MywxMjIgWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIxMTgxIDEyMCAxMjIxIDEyMCAxMjIxIDEwMCAxMjYxIDEzOS40OTc3NjcgMTIyMSAxODAgMTIyMSAxNjAgMTE4MSAxNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSJPcHRpb25bQV0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIyNTUuNiIgeT0iMzE0Ij5PcHRpb25bQV08L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9Im1hcCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI0OTguNCIgeT0iMTU2Ij5tYXA8L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9Ik9wdGlvbltCXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEyNzkuNiIgeT0iMzE0Ij5PcHRpb25bQl08L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstQiIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjgyNS40IiB5PSIzMTQiPkEgPSZndDsgQjwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Imxpc3QtbWFwIj4KICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJCYWNrZ3JvdW5kIiBmaWxsPSIjRkZGRkZGIiB4PSIwIiB5PSIwIiB3aWR0aD0iMTc2MSIgaGVpZ2h0PSIzNjAiPjwvcmVjdD4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yLUNvcHkiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDI1OS4wMDAwMDAsIDQwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMTUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8Y2lyY2xlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iODAiIGN5PSI4MCIgcj0iNzgiPjwvY2lyY2xlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTE2Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPGNpcmNsZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9IjEwMCIgY3k9IjEwMCIgcj0iNzgiPjwvY2lyY2xlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTE3Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPGNpcmNsZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9IjEyMCIgY3k9IjEyMCIgcj0iNzgiPjwvY2lyY2xlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEtQ29weSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTE4Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8Y2lyY2xlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNzI3IiBjeT0iMTQzIiByPSI3OCI+PC9jaXJjbGU+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iU3Rhci0xLUNvcHkiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik05ODcuMzUwNjc2LDIyMS4xNTU0OTggTDk5Ni43Njg3NiwxNjYuMjQzODU1IEw5OTYuOTQ2NTA0LDE2NS4yMDc1MjUgTDk5Ni4xOTM1NjcsMTY0LjQ3MzU5MiBMOTU2LjI5NzkyMiwxMjUuNTg0OTUgTDEwMTEuNDMyMzUsMTE3LjU3MzQ0OSBMMTAxMi40NzI4OCwxMTcuNDIyMjUxIEwxMDEyLjkzODIyLDExNi40NzkzNjcgTDEwMzcuNTk1MDksNjYuNTE5MTAyOSBMMTA2Mi4yNTE5NSwxMTYuNDc5MzY3IEwxMDYyLjcxNzI5LDExNy40MjIyNTEgTDEwNjMuNzU3ODMsMTE3LjU3MzQ0OSBMMTExOC44OTIyNSwxMjUuNTg0OTUgTDEwNzguOTk2NjEsMTY0LjQ3MzU5MiBMMTA3OC4yNDM2NywxNjUuMjA3NTI1IEwxMDc4LjQyMTQxLDE2Ni4yNDM4NTUgTDEwODcuODM5NSwyMjEuMTU1NDk4IEwxMDM4LjUyNTc3LDE5NS4yMjk3MzcgTDEwMzcuNTk1MDksMTk0Ljc0MDQ0OSBMMTAzNi42NjQ0LDE5NS4yMjk3MzcgTDk4Ny4zNTA2NzYsMjIxLjE1NTQ5OCBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtQ29weSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTI5OS4wMDAwMDAsIDQwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMjAiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTM1LjM1MDY3NTgsMTU5LjE1NTQ5OCBMNDQuNzY4NzU5OSwxMDQuMjQzODU1IEw0NC45NDY1MDQ0LDEwMy4yMDc1MjUgTDQ0LjE5MzU2NjYsMTAyLjQ3MzU5MiBMNC4yOTc5MjIyOCw2My41ODQ5NTAxIEw1OS40MzIzNDY3LDU1LjU3MzQ0OTMgTDYwLjQ3Mjg4MTEsNTUuNDIyMjUwOCBMNjAuOTM4MjIyMyw1NC40NzkzNjY3IEw4NS41OTUwODY1LDQuNTE5MTAyOTIgTDExMC4yNTE5NTEsNTQuNDc5MzY2NyBMMTEwLjcxNzI5Miw1NS40MjIyNTA4IEwxMTEuNzU3ODI2LDU1LjU3MzQ0OTMgTDE2Ni44OTIyNTEsNjMuNTg0OTUwMSBMMTI2Ljk5NjYwNiwxMDIuNDczNTkyIEwxMjYuMjQzNjY5LDEwMy4yMDc1MjUgTDEyNi40MjE0MTMsMTA0LjI0Mzg1NSBMMTM1LjgzOTQ5NywxNTkuMTU1NDk4IEw4Ni41MjU3Njg3LDEzMy4yMjk3MzcgTDg1LjU5NTA4NjUsMTMyLjc0MDQ0OSBMODQuNjY0NDA0MiwxMzMuMjI5NzM3IEwzNS4zNTA2NzU4LDE1OS4xNTU0OTggWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iU3Rhci0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTIxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik01MS4zNTA2NzU4LDE3OS4xNTU0OTggTDYwLjc2ODc1OTksMTI0LjI0Mzg1NSBMNjAuOTQ2NTA0NCwxMjMuMjA3NTI1IEw2MC4xOTM1NjY2LDEyMi40NzM1OTIgTDIwLjI5NzkyMjMsODMuNTg0OTUwMSBMNzUuNDMyMzQ2Nyw3NS41NzM0NDkzIEw3Ni40NzI4ODExLDc1LjQyMjI1MDggTDc2LjkzODIyMjMsNzQuNDc5MzY2NyBMMTAxLjU5NTA4NiwyNC41MTkxMDI5IEwxMjYuMjUxOTUxLDc0LjQ3OTM2NjcgTDEyNi43MTcyOTIsNzUuNDIyMjUwOCBMMTI3Ljc1NzgyNiw3NS41NzM0NDkzIEwxODIuODkyMjUxLDgzLjU4NDk1MDEgTDE0Mi45OTY2MDYsMTIyLjQ3MzU5MiBMMTQyLjI0MzY2OSwxMjMuMjA3NTI1IEwxNDIuNDIxNDEzLDEyNC4yNDM4NTUgTDE1MS44Mzk0OTcsMTc5LjE1NTQ5OCBMMTAyLjUyNTc2OSwxNTMuMjI5NzM3IEwxMDEuNTk1MDg2LDE1Mi43NDA0NDkgTDEwMC42NjQ0MDQsMTUzLjIyOTczNyBMNTEuMzUwNjc1OCwxNzkuMTU1NDk4IFoiPjwvcGF0aD4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IlN0YXItMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0yMiI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNNjkuMzUwNjc1OCwyMDIuMTU1NDk4IEw3OC43Njg3NTk5LDE0Ny4yNDM4NTUgTDc4Ljk0NjUwNDQsMTQ2LjIwNzUyNSBMNzguMTkzNTY2NiwxNDUuNDczNTkyIEwzOC4yOTc5MjIzLDEwNi41ODQ5NSBMOTMuNDMyMzQ2Nyw5OC41NzM0NDkzIEw5NC40NzI4ODExLDk4LjQyMjI1MDggTDk0LjkzODIyMjMsOTcuNDc5MzY2NyBMMTE5LjU5NTA4Niw0Ny41MTkxMDI5IEwxNDQuMjUxOTUxLDk3LjQ3OTM2NjcgTDE0NC43MTcyOTIsOTguNDIyMjUwOCBMMTQ1Ljc1NzgyNiw5OC41NzM0NDkzIEwyMDAuODkyMjUxLDEwNi41ODQ5NSBMMTYwLjk5NjYwNiwxNDUuNDczNTkyIEwxNjAuMjQzNjY5LDE0Ni4yMDc1MjUgTDE2MC40MjE0MTMsMTQ3LjI0Mzg1NSBMMTY5LjgzOTQ5NywyMDIuMTU1NDk4IEwxMjAuNTI1NzY5LDE3Ni4yMjk3MzcgTDExOS41OTUwODYsMTc1Ljc0MDQ0OSBMMTE4LjY2NDQwNCwxNzYuMjI5NzM3IEw2OS4zNTA2NzU4LDIwMi4xNTU0OTggWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJQYXRoLTEtQ29weSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjMDAwMDAwIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTIzIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTg1MSwxMjUgTDg4OSwxMjUgTDg5MSwxMjUgTDg5MSwxMjMgTDg5MSwxMDcuNzg1NjE1IEw5MjYuMTcxNTE3LDE0Mi41MTU1MjUgTDg5MSwxNzguMTI4NjQ5IEw4OTEsMTYzIEw4OTEsMTYxIEw4ODksMTYxIEw4NTEsMTYxIEw4NTEsMTI1IFoiPjwvcGF0aD4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjExNzkgMTIzIDEyMTkgMTIzIDEyMTkgMTAzIDEyNTkgMTQyLjQ5Nzc2NyAxMjE5IDE4MyAxMjE5IDE2MyAxMTc5IDE2MyI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHRleHQgaWQ9Ikxpc3RbQV0tQ29weSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjI3MC44IiB5PSIzMTciPkxpc3RbQV08L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9Im1hcC1jb3B5IiBmb250LWZhbWlseT0iRmlyYU1vbm8tQm9sZCwgRmlyYSBNb25vIiBmb250LXNpemU9IjY0IiBmb250LXdlaWdodD0iYm9sZCIgZmlsbD0iI0Y2QTYyMyI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjQ5Ni40IiB5PSIxNTkiPm1hcDwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iTGlzdFtCXS1Db3B5IiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTMxNC44IiB5PSIzMTciPkxpc3RbQl08L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstQi1Db3B5IiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iODIzLjQiIHk9IjMxNyI+QSA9Jmd0OyBCPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPC9nPgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 1: Type chart: mapping over List, Option, and Either

Because `map` leaves the structure of the context unchanged, we can call it repeatedly to sequence multiple computations on the contents of an initial data structure:

```scala
List(1, 2, 3).
  map(n => n + 1).
  map(n => n * 2).
  map(n => n + "!")
// res1: List[String] = List(4!, 6!, 8!)
```

We should think of `map` not as an iteration pattern, but as a way of sequencing computations on values ignoring some complication dictated by the relevant data type:

- `Option` —the value may or may not be present;
- `Either` —there may be a value or an error;
- `List` —there may be zero or more values.

The `map` methods of `List`, `Option`, and `Either` apply functions eagerly. However, the idea of sequencing computations is more general than this. Let’s investigate the behaviour of some other functors that apply the pattern in different ways.

**Futures**

`Future` is a functor that sequences asynchronous computations by queueing them and applying them as their predecessors complete. The type signature of its `map` method, shown in Figure 2, has the same shape as the signatures above. However, the behaviour is very different.

![Figure 2: Type chart: mapping over a Future](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE1NjVweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE1NjUgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MCAoMzM3NjIpIC0gaHR0cDovL3d3dy5ib2hlbWlhbmNvZGluZy5jb20vc2tldGNoIC0tPgogICAgPHRpdGxlPmZ1dHVyZS1tYXA8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xIiBjeD0iODAiIGN5PSI4MCIgcng9IjgwIiByeT0iODAiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0yIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE2MCIgaGVpZ2h0PSIxNjAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMyIgY3g9IjYzOCIgY3k9IjE0MyIgcng9IjgwIiByeT0iODAiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay00IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE2MCIgaGVpZ2h0PSIxNjAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNSIgcG9pbnRzPSI5NDIuNTk1MDg2IDE5NyA4ODkuNjk0NDE0IDIyNC44MTE1MjkgODk5Ljc5NzU0MyAxNjUuOTA1NzY1IDg1NyAxMjQuMTg4NDcxIDkxNi4xNDQ3NSAxMTUuNTk0MjM1IDk0Mi41OTUwODYgNjIgOTY5LjA0NTQyMyAxMTUuNTk0MjM1IDEwMjguMTkwMTcgMTI0LjE4ODQ3MSA5ODUuMzkyNjMgMTY1LjkwNTc2NSA5OTUuNDk1NzU5IDIyNC44MTE1MjkiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay02IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3MS4xOTAxNzMiIGhlaWdodD0iMTYyLjgxMTUyOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC03IiBwb2ludHM9Ijg1LjU5NTA4NjUgMTM1IDMyLjY5NDQxMzggMTYyLjgxMTUyOSA0Mi43OTc1NDMyIDEwMy45MDU3NjUgNS4zMjkwNzA1MmUtMTQgNjIuMTg4NDcwNSA1OS4xNDQ3NTAxIDUzLjU5NDIzNTMgODUuNTk1MDg2NSAwIDExMi4wNDU0MjMgNTMuNTk0MjM1MyAxNzEuMTkwMTczIDYyLjE4ODQ3MDUgMTI4LjM5MjYzIDEwMy45MDU3NjUgMTM4LjQ5NTc1OSAxNjIuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stOCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzEuMTkwMTczIiBoZWlnaHQ9IjE2Mi44MTE1MjkiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC03Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtOSIgcG9pbnRzPSI3NTYgMTIzIDc5NiAxMjMgNzk2IDEwMyA4MzYgMTQyLjQ5Nzc2NyA3OTYgMTgzIDc5NiAxNjMgNzU2IDE2MyI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTEwIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjgwIiBoZWlnaHQ9IjgwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgPC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImZ1dHVyZS1tYXAiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE1NjUiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxODYuMDAwMDAwLCA2MC4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiI+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEiIG1hc2s9InVybCgjbWFzay0yKSIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay00KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay02KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMjIyLjAwMDAwMCwgNjAuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stOCkiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiMwMDAwMDAiIHhsaW5rOmhyZWY9IiNwYXRoLTkiPjwvdXNlPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjEwNjAgMTIzIDExMDAgMTIzIDExMDAgMTAzIDExNDAgMTQyLjQ5Nzc2NyAxMTAwIDE4MyAxMTAwIDE2MyAxMDYwIDE2MyI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iRnV0dXJlW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxNTIuNiIgeT0iMzE3Ij5GdXR1cmVbQV08L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJGdXR1cmVbQl0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjExOTYuNiIgeT0iMzE3Ij5GdXR1cmVbQl08L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBLT0mZ3Q7LUIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjczMC40IiB5PSIzMTciPkEgPSZndDsgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHBhdGggZD0iTTM2My4zMTUzNjEsMjEwLjQ2NzcyMSBDMzg1LjAwNjE2OSwxOTkuOTkyNDcxIDM5NiwxODMuOTYxMjE0IDM5NiwxNjEuOCBDMzk2LDEzNS43NTAyMzIgMzgwLjgwOTU4MywxMTguMTcwMzU5IDM1MC45MTA4ODksMTA4LjEyODE5IEMzNTQuOTA3Mjg4LDEwMS4wNzgxMDQgMzU3LjEzMjkyNCw5My4yNDcyNTE1IDM1Ny4xMzI5MjQsODUgQzM1Ny4xMzI5MjQsNTQuMDcyMDU0IDMyNS44MzM0LDI5IDI4Ny4yMjM0ODIsMjkgQzI2OC4xNzQyMzMsMjkgMjUwLjkwNDQ4OCwzNS4xMDMwNjI4IDIzOC4yOTUyOTksNDUuMDAxMzYgQzIzMy44ODc4NzIsNDMuOTU0ODc1NiAyMjkuMjgxNzcxLDQzLjQgMjI0LjU0MjE2OSw0My40IEMxOTIuNjgyNjU4LDQzLjQgMTY2Ljg1NTQyMiw2OC40NzIwNTQgMTY2Ljg1NTQyMiw5OS40IEMxNjYuODU1NDIyLDEwMy45MDkyIDE2Ny40MDQ0MjUsMTA4LjI5MzkyMyAxNjguNDQxMDgzLDExMi40OTQ2MTUgQzE0My42ODAwMDksMTIyLjk1MjM3MyAxMzAsMTM5LjE4NDE2NyAxMzAsMTYxLjggQzEzMCwxOTcuMjQ4NjI2IDE2My42MDkzNDUsMjE3LjAxMjgwOCAyMjAuODE5ODAyLDIyMy40NDE1OTQgQzIzMy43ODc2NzgsMjQxLjAzNTY5NiAyNTkuMjk0MDYxLDI1MyAyODguNjM4NTU0LDI1MyBDMzI0Ljc0MDkzNiwyNTMgMzU1LjAzMzg1NywyMzQuODkwNTIxIDM2My4zMTUzNiwyMTAuNDY3NzI1IFoiIGlkPSJDb21iaW5lZC1TaGFwZSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTE0MDkuMzE1MzYsMjE5LjQ2NzcyMSBDMTQzMS4wMDYxNywyMDguOTkyNDcxIDE0NDIsMTkyLjk2MTIxNCAxNDQyLDE3MC44IEMxNDQyLDE0NC43NTAyMzIgMTQyNi44MDk1OCwxMjcuMTcwMzU5IDEzOTYuOTEwODksMTE3LjEyODE5IEMxNDAwLjkwNzI5LDExMC4wNzgxMDQgMTQwMy4xMzI5MiwxMDIuMjQ3MjUxIDE0MDMuMTMyOTIsOTQgQzE0MDMuMTMyOTIsNjMuMDcyMDU0IDEzNzEuODMzNCwzOCAxMzMzLjIyMzQ4LDM4IEMxMzE0LjE3NDIzLDM4IDEyOTYuOTA0NDksNDQuMTAzMDYyOCAxMjg0LjI5NTMsNTQuMDAxMzYgQzEyNzkuODg3ODcsNTIuOTU0ODc1NiAxMjc1LjI4MTc3LDUyLjQgMTI3MC41NDIxNyw1Mi40IEMxMjM4LjY4MjY2LDUyLjQgMTIxMi44NTU0Miw3Ny40NzIwNTQgMTIxMi44NTU0MiwxMDguNCBDMTIxMi44NTU0MiwxMTIuOTA5MiAxMjEzLjQwNDQyLDExNy4yOTM5MjMgMTIxNC40NDEwOCwxMjEuNDk0NjE1IEMxMTg5LjY4MDAxLDEzMS45NTIzNzMgMTE3NiwxNDguMTg0MTY3IDExNzYsMTcwLjggQzExNzYsMjA2LjI0ODYyNiAxMjA5LjYwOTM0LDIyNi4wMTI4MDggMTI2Ni44MTk4LDIzMi40NDE1OTQgQzEyNzkuNzg3NjgsMjUwLjAzNTY5NiAxMzA1LjI5NDA2LDI2MiAxMzM0LjYzODU1LDI2MiBDMTM3MC43NDA5NCwyNjIgMTQwMS4wMzM4NiwyNDMuODkwNTIxIDE0MDkuMzE1MzYsMjE5LjQ2NzcyNSBaIiBpZD0iQ29tYmluZWQtU2hhcGUiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0Ij48L3BhdGg+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJtYXAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1Cb2xkLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjQiIGZvbnQtd2VpZ2h0PSJib2xkIiBmaWxsPSIjRjZBNjIzIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI0MjIuNCIgeT0iMTU4Ij5tYXA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 2: Type chart: mapping over a Future

When we work with a `Future` we have no guarantees about its internal state. The wrapped computation may be ongoing, complete, or rejected. If the `Future` is complete, our mapping function can be called immediately. If not, some underlying thread pool queues the function call and comes back to it later. We don’t know *when* our functions will be called, but we do know *what order* they will be called in. In this way, `Future` provides the same sequencing behaviour seen in `List`, `Option`, and `Either`:

```scala
import scala.concurrent.{Future, Await}
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration._

val future: Future[String] =
  Future(123).
    map(n => n + 1).
    map(n => n * 2).
    map(n => n + "!")

Await.result(future, 1.second)
// res3: String = 248!
```

*Futures and Referential Transparency*

Note that Scala’s `Futures` aren’t a great example of pure functional programming because they aren’t *referentially transparent*. `Future` always computes and caches a result and there’s no way for us to tweak this behaviour. This means we can get unpredictable results when we use `Future` to wrap side-effecting computations. For example:

```scala
import scala.util.Random

val future1 = {
  // Initialize Random with a fixed seed:
  val r = new Random(0L)

  // nextInt has the side-effect of moving to
  // the next random number in the sequence:
  val x = Future(r.nextInt)

  for {
    a <- x
    b <- x
  } yield (a, b)
}

val future2 = {
  val r = new Random(0L)

  for {
    a <- Future(r.nextInt)
    b <- Future(r.nextInt)
  } yield (a, b)
}

val result1 = Await.result(future1, 1.second)
// result1: (Int, Int) = (-1155484576,-1155484576)

val result2 = Await.result(future2, 1.second)
// result2: (Int, Int) = (-1155484576,-723955400)
```

Ideally we would like `result1` and `result2` to contain the same value. However, the computation for `future1` calls `nextInt` once and the computation for `future2` calls it twice. Because `nextInt` returns a different result every time we get a different result in each case.

This kind of discrepancy makes it hard to reason about programs involving `Futures` and side-effects. There also are other problematic aspects of `Future's` behaviour, such as the way it always starts computations immediately rather than allowing the user to dictate when the program should run. For more information see [this excellent Reddit answer](https://www.reddit.com/r/scala/comments/3zofjl/why_is_future_totally_unusable/) by Rob Norris.

If `Future` isn’t referentially transparent, perhaps we should look at another similar data-type that is. You should recognise this one…

**Functions (?!)**

It turns out that single argument functions are also functors. To see this we have to tweak the types a little. A function `A => B` has two type parameters: the parameter type `A` and the result type `B`. To coerce them to the correct shape we can fix the parameter type and let the result type vary:

- start with `X => A`;
- supply a function `A => B`;
- get back `X => B`.

If we alias `X => A` as `MyFunc[A]`, we see the same pattern of types we saw with the other examples in this chapter. We also see this in Figure 3:

- start with `MyFunc[A]`;
- supply a function `A => B`;
- get back `MyFunc[B]`.
![Figure 3: Type chart: mapping over a Function1](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE1NThweCIgaGVpZ2h0PSIzMjVweCIgdmlld0JveD0iMCAwIDE1NTggMzI1IiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MCAoMzM3NjIpIC0gaHR0cDovL3d3dy5ib2hlbWlhbmNvZGluZy5jb20vc2tldGNoIC0tPgogICAgPHRpdGxlPmZ1bmN0aW9uLW1hcDwvdGl0bGU+CiAgICA8ZGVzYz5DcmVhdGVkIHdpdGggU2tldGNoLjwvZGVzYz4KICAgIDxkZWZzPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTEiIGN4PSIyNDguNDAzNjUzIiBjeT0iNTYuNTMzNzQyMyIgcng9IjUxLjQwMzY1MyIgcnk9IjUxLjUzMzc0MjMiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0yIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjEwMi44MDczMDYiIGhlaWdodD0iMTAzLjA2NzQ4NSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0zIiBwb2ludHM9IjEyNC4zNzIzMDYgNDEuMjk0NDc4NSAxNTAuMDc0MTMyIDQxLjI5NDQ3ODUgMTUwLjA3NDEzMiAyOC40MTEwNDI5IDE3NS43NzU5NTkgNTMuODU0Mzg5OSAxNTAuMDc0MTMyIDc5Ljk0NDc4NTMgMTUwLjA3NDEzMiA2Ny4wNjEzNDk3IDEyNC4zNzIzMDYgNjcuMDYxMzQ5NyI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNTEuNDAzNjUzIiBoZWlnaHQ9IjUxLjUzMzc0MjMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtNSIgY3g9IjUxLjQwMzY1MyIgY3k9IjUyLjE3NzkxNDEiIHJ4PSI1MS40MDM2NTMiIHJ5PSI1MS41MzM3NDIzIj48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxMDIuODA3MzA2IiBoZWlnaHQ9IjEwMy4wNjc0ODUiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNyIgcG9pbnRzPSIyNDUuNDgwODk4IDg2Ljk2MzE5MDIgMjExLjQ4OTggMTA0Ljg3ODU5MyAyMTcuOTgxNTIyIDY2LjkzMzE2MTMgMTkwLjQ4MjE0NiA0MC4wNjAwNTc3IDIyOC40ODUzNDkgMzQuNTIzODkzOSAyNDUuNDgwODk4IDAgMjYyLjQ3NjQ0NyAzNC41MjM4OTM5IDMwMC40Nzk2NDkgNDAuMDYwMDU3NyAyNzIuOTgwMjczIDY2LjkzMzE2MTMgMjc5LjQ3MTk5NSAxMDQuODc4NTkzIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stOCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxMDkuOTk3NTAzIiBoZWlnaHQ9IjEwNC44Nzg1OTMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC03Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtOSIgcG9pbnRzPSIxMjIuMzcyMzA2IDM5LjI5NDQ3ODUgMTQ4LjA3NDEzMiAzOS4yOTQ0Nzg1IDE0OC4wNzQxMzIgMjYuNDExMDQyOSAxNzMuNzc1OTU5IDUxLjg1NDM4OTkgMTQ4LjA3NDEzMiA3Ny45NDQ3ODUzIDE0OC4wNzQxMzIgNjUuMDYxMzQ5NyAxMjIuMzcyMzA2IDY1LjA2MTM0OTciPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0xMCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI1MS40MDM2NTMiIGhlaWdodD0iNTEuNTMzNzQyMyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTkiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0xMSIgcG9pbnRzPSIyNTQuNDgwODk4IDg3Ljk2MzE5MDIgMjIwLjQ4OTggMTA1Ljg3ODU5MyAyMjYuOTgxNTIyIDY3LjkzMzE2MTMgMTk5LjQ4MjE0NiA0MS4wNjAwNTc3IDIzNy40ODUzNDkgMzUuNTIzODkzOSAyNTQuNDgwODk4IDEgMjcxLjQ3NjQ0NyAzNS41MjM4OTM5IDMwOS40Nzk2NDkgNDEuMDYwMDU3NyAyODEuOTgwMjczIDY3LjkzMzE2MTMgMjg4LjQ3MTk5NSAxMDUuODc4NTkzIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTIiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTA5Ljk5NzUwMyIgaGVpZ2h0PSIxMDQuODc4NTkzIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0xMyIgcG9pbnRzPSIxMzEuMzcyMzA2IDQwLjI5NDQ3ODUgMTU3LjA3NDEzMiA0MC4yOTQ0Nzg1IDE1Ny4wNzQxMzIgMjcuNDExMDQyOSAxODIuNzc1OTU5IDUyLjg1NDM4OTkgMTU3LjA3NDEzMiA3OC45NDQ3ODUzIDE1Ny4wNzQxMzIgNjYuMDYxMzQ5NyAxMzEuMzcyMzA2IDY2LjA2MTM0OTciPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI1MS40MDM2NTMiIGhlaWdodD0iNTEuNTMzNzQyMyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0iZnVuY3Rpb24tbWFwIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNTU4IiBoZWlnaHQ9IjMyNSI+PC9yZWN0PgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAtNSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTU2LjAwMDAwMCwgNTEuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgbWFzaz0idXJsKCNtYXNrLTIpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iUGF0aC0xIiBtYXNrPSJ1cmwoI21hc2stNCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iIzAwMDAwMCIgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUG9seWdvbiIgc3Ryb2tlLXdpZHRoPSI0IiBwb2ludHM9IjUzIDAuMDY1ODYxNzQyNCAxMDUuMzM5MjYzIDM4LjA5MjU2MjIgODUuMzQ3NDQzNSA5OS42MjEwNTYgMjAuNjUyNTU2NSA5OS42MjEwNTYgMC42NjA3MzcwMyAzOC4wOTI1NjIyIj48L3BvbHlnb24+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTUiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDY0Ny4wMDAwMDAsIDUzLjAwMDAwMCkiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4Ij4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgbWFzaz0idXJsKCNtYXNrLTYpIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMSIgbWFzaz0idXJsKCNtYXNrLTgpIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC03Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgbWFzaz0idXJsKCNtYXNrLTEwKSIgZmlsbD0iIzAwMDAwMCIgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTYiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEwODguMDAwMDAwLCA1Mi4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stMTIpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTExIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgbWFzaz0idXJsKCNtYXNrLTE0KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjMDAwMDAwIiB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUG9seWdvbiIgc3Ryb2tlLXdpZHRoPSI0IiBwb2ludHM9IjUyLjY3ODUyNTkgMC44NTMxNjk1NDkgMTA1LjM1NzA1MiAzOS4xMjYzNTkgODUuMjM1NjQ1NCAxMDEuMDUzNjggMjAuMTIxNDA2NCAxMDEuMDUzNjggLTYuMzk0ODg0NjJlLTE0IDM5LjEyNjM1OSI+PC9wb2x5Z29uPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiNGNkE2MjMiIHBvaW50cz0iOTg0IDg1IDEwMjQgODUgMTAyNCA2NSAxMDY0IDEwNC40OTc3NjcgMTAyNCAxNDUgMTAyNCAxMjUgOTg0IDEyNSI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iWC09Jmd0Oy1BIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIyMjUuNCIgeT0iMjgyIj5YID0mZ3Q7IEE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJYLT0mZ3Q7LUIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjExNzMuNCIgeT0iMjgyIj5YID0mZ3Q7IEI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBLT0mZ3Q7LUIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjcyMC40IiB5PSIyODIiPkEgPSZndDsgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9Im1hcCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjQ5NS40IiB5PSIxMjMiPm1hcDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 3: Type chart: mapping over a Function1

In other words, “mapping” over a `Function1` is function composition:

```scala
import cats.instances.function._ // for Functor
import cats.syntax.functor._     // for map

val func1: Int => Double =
  (x: Int) => x.toDouble

val func2: Double => Double =
  (y: Double) => y * 2

(func1 map func2)(1)     // composition using map
// res7: Double = 2.0

(func1 andThen func2)(1) // composition using andThen
// res8: Double = 2.0

func2(func1(1))          // composition written out by hand
// res9: Double = 2.0
```

How does this relate to our general pattern of sequencing operations? If we think about it, function composition *is* sequencing. We start with a function that performs a single operation and every time we use `map` we append another operation to the chain. Calling `map` doesn’t actually *run* any of the operations, but if we can pass an argument to the final function all of the operations are run in sequence. We can think of this as lazily queueing up operations similar to `Future`:

```scala
val func =
  ((x: Int) => x.toDouble).
    map(x => x + 1).
    map(x => x * 2).
    map(x => x + "!")

func(123)
// res10: String = 248.0!
```

*Partial Unification*

For the above examples to work we need to add the following compiler option to `build.sbt`:

```scala
scalacOptions += "-Ypartial-unification"
```

otherwise we’ll get a compiler error:

```scala
func1.map(func2)
// <console>: error: value map is not a member of Int => Double
//        func1.map(func2)
                ^
```

We’ll look at why this happens in detail in Section 3.8.

## 3.3 Definition of a Functor

Every example we’ve looked at so far is a functor: a class that encapsulates sequencing computations. Formally, a functor is a type `F[A]` with an operation `map` with type `(A => B) => F[B]`. The general type chart is shown in Figure 4.

![Figure 4: Type chart: generalised functor map](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE1NjdweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE1NjcgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MCAoMzM3NjIpIC0gaHR0cDovL3d3dy5ib2hlbWlhbmNvZGluZy5jb20vc2tldGNoIC0tPgogICAgPHRpdGxlPmdlbmVyaWMtbWFwPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMSIgY3g9IjgwIiBjeT0iODAiIHJ4PSI4MCIgcnk9IjgwIj48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTMiIGN4PSI2MzIiIGN5PSIxNDAiIHJ4PSI4MCIgcnk9IjgwIj48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTUiIHBvaW50cz0iOTQ1LjU5NTA4NiAxOTQgODkyLjY5NDQxNCAyMjEuODExNTI5IDkwMi43OTc1NDMgMTYyLjkwNTc2NSA4NjAgMTIxLjE4ODQ3MSA5MTkuMTQ0NzUgMTEyLjU5NDIzNSA5NDUuNTk1MDg2IDU5IDk3Mi4wNDU0MjMgMTEyLjU5NDIzNSAxMDMxLjE5MDE3IDEyMS4xODg0NzEgOTg4LjM5MjYzIDE2Mi45MDU3NjUgOTk4LjQ5NTc1OSAyMjEuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzEuMTkwMTczIiBoZWlnaHQ9IjE2Mi44MTE1MjkiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNyIgcG9pbnRzPSI4NS41OTUwODY1IDEzNSAzMi42OTQ0MTM4IDE2Mi44MTE1MjkgNDIuNzk3NTQzMiAxMDMuOTA1NzY1IC0xLjE3MjM5NTUxZS0xMyA2Mi4xODg0NzA1IDU5LjE0NDc1MDEgNTMuNTk0MjM1MyA4NS41OTUwODY1IDAgMTEyLjA0NTQyMyA1My41OTQyMzUzIDE3MS4xOTAxNzMgNjIuMTg4NDcwNSAxMjguMzkyNjMgMTAzLjkwNTc2NSAxMzguNDk1NzU5IDE2Mi44MTE1MjkiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay04IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3MS4xOTAxNzMiIGhlaWdodD0iMTYyLjgxMTUyOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC05IiBwb2ludHM9Ijc1NCAxMjAgNzk0IDEyMCA3OTQgMTAwIDgzNCAxMzkuNDk3NzY3IDc5NCAxODAgNzk0IDE2MCA3NTQgMTYwIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODAiIGhlaWdodD0iODAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTEiIHg9IjE2NCIgeT0iMzciIHdpZHRoPSIyMDAiIGhlaWdodD0iMjAwIiByeD0iOCI+PC9yZWN0PgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTEyIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xMSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTEzIiB4PSIxMjA0IiB5PSIzNyIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0iZ2VuZXJpYy1tYXAiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE1NjciIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxODQuMDAwMDAwLCA1Ny4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiI+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEiIG1hc2s9InVybCgjbWFzay0yKSIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay00KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay02KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMjIwLjAwMDAwMCwgNTcuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stOCkiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiMwMDAwMDAiIHhsaW5rOmhyZWY9IiNwYXRoLTkiPjwvdXNlPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjEwODQgMTIwIDExMjQgMTIwIDExMjQgMTAwIDExNjQgMTM5LjQ5Nzc2NyAxMTI0IDE4MCAxMTI0IDE2MCAxMDg0IDE2MCI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iRltBXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjEzLjYiIHk9IjMxNCI+RltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkZbQl0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEyNTcuNiIgeT0iMzE0Ij5GW0JdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1CIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI3MjguNCIgeT0iMzE0Ij5BID0mZ3Q7IEI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx1c2UgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xMikiIHN0cm9rZS13aWR0aD0iOCIgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgICAgICA8dXNlIGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTQpIiBzdHJva2Utd2lkdGg9IjgiIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICAgICAgPHRleHQgaWQ9Im1hcCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjQwNC40IiB5PSIxNTUiPm1hcDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 4: Type chart: generalised functor map

Cats encodes `Functor` as a type class, [`cats.Functor`](http://typelevel.org/cats/api/cats/Functor.html), so the method looks a little different. It accepts the initial `F[A]` as a parameter alongside the transformation function. Here’s a simplified version of the definition:

```scala
package cats

import scala.language.higherKinds

trait Functor[F[_]] {
  def map[A, B](fa: F[A])(f: A => B): F[B]
}
```

If you haven’t seen syntax like `F[_]` before, it’s time to take a brief detour to discuss *type constructors* and *higher kinded types*. We’ll explain that `scala.language` import as well.

*Functor Laws*

Functors guarantee the same semantics whether we sequence many small operations one by one, or combine them into a larger function before `mapping`. To ensure this is the case the following laws must hold:

*Identity*: calling `map` with the identity function is the same as doing nothing:

```scala
fa.map(a => a) == fa
```

*Composition*: `mapping` with two functions `f` and `g` is the same as `mapping` with `f` and then `mapping` with `g`:

```scala
fa.map(g(f(_))) == fa.map(f).map(g)
```

## 3.4 Aside: Higher Kinds and Type Constructors

Kinds are like types for types. They describe the number of “holes” in a type. We distinguish between regular types that have no holes and “type constructors” that have holes we can fill to produce types.

For example, `List` is a type constructor with one hole. We fill that hole by specifying a parameter to produce a regular type like `List[Int]` or `List[A]`. The trick is not to confuse type constructors with generic types. `List` is a type constructor, `List[A]` is a type:

```scala
List    // type constructor, takes one parameter
List[A] // type, produced using a type parameter
```

There’s a close analogy here with functions and values. Functions are “value constructors”—they produce values when we supply parameters:

```scala
math.abs    // function, takes one parameter
math.abs(x) // value, produced using a value parameter
```

In Scala we declare type constructors using underscores. Once we’ve declared them, however, we refer to them as simple identifiers:

```scala
// Declare F using underscores:
def myMethod[F[_]] = {

  // Reference F without underscores:
  val functor = Functor.apply[F]

  // ...
}
```

This is analogous to specifying a function’s parameters in its definition and omitting them when referring to it:

```scala
// Declare f specifying parameters:
val f = (x: Int) => x * 2

// Reference f without parameters:
val f2 = f andThen f
```

Armed with this knowledge of type constructors, we can see that the Cats definition of `Functor` allows us to create instances for any single-parameter type constructor, such as `List`, `Option`, `Future`, or a type alias such as `MyFunc`.

*Language Feature Imports*

Higher kinded types are considered an advanced language feature in Scala. Whenever we declare a type constructor with `A[_]` syntax, we need to “enable” the higher kinded type language feature to suppress warnings from the compiler. We can either do this with a “language import” as above:

```scala
import scala.language.higherKinds
```

or by adding the following to `scalacOptions` in `build.sbt`:

```scala
scalacOptions += "-language:higherKinds"
```

We’ll use the language import in this book to ensure we are as explicit as possible. In practice, however, we find the `scalacOptions` flag to be simpler and less verbose.

## 3.5 Functors in Cats

Let’s look at the implementation of functors in Cats. We’ll examine the aspects we did for monoids: the *type class*, the *instances*, and the *syntax*.

### 3.5.1 The Functor Type Class

The functor type class is [`cats.Functor`](http://typelevel.org/cats/api/cats/Functor.html). We obtain instances using the standard `Functor.apply` method on the companion object. As usual, default instances are arranged by type in the [`cats.instances`](http://typelevel.org/cats/api/cats/instances/) package:

```scala
import scala.language.higherKinds
import cats.Functor
import cats.instances.list._   // for Functor
import cats.instances.option._ // for Functor

val list1 = List(1, 2, 3)
// list1: List[Int] = List(1, 2, 3)

val list2 = Functor[List].map(list1)(_ * 2)
// list2: List[Int] = List(2, 4, 6)

val option1 = Option(123)
// option1: Option[Int] = Some(123)

val option2 = Functor[Option].map(option1)(_.toString)
// option2: Option[String] = Some(123)
```

`Functor` also provides the `lift` method, which converts a function of type `A => B` to one that operates over a functor and has type `F[A] => F[B]`:

```scala
val func = (x: Int) => x + 1
// func: Int => Int = <function1>

val liftedFunc = Functor[Option].lift(func)
// liftedFunc: Option[Int] => Option[Int] = cats.Functor$$Lambda$11698/1847181061@41c6929b

liftedFunc(Option(1))
// res0: Option[Int] = Some(2)
```

### 3.5.2 Functor Syntax

The main method provided by the syntax for `Functor` is `map`. It’s difficult to demonstrate this with `Options` and `Lists` as they have their own built-in `map` methods and the Scala compiler will always prefer a built-in method over an extension method. We’ll work around this with two examples.

First let’s look at mapping over functions. Scala’s `Function1` type doesn’t have a `map` method (it’s called `andThen` instead) so there are no naming conflicts:

```scala
import cats.instances.function._ // for Functor
import cats.syntax.functor._     // for map

val func1 = (a: Int) => a + 1
val func2 = (a: Int) => a * 2
val func3 = (a: Int) => a + "!"
val func4 = func1.map(func2).map(func3)

func4(123)
// res1: String = 248!
```

Let’s look at another example. This time we’ll abstract over functors so we’re not working with any particular concrete type. We can write a method that applies an equation to a number no matter what functor context it’s in:

```scala
def doMath[F[_]](start: F[Int])
    (implicit functor: Functor[F]): F[Int] =
  start.map(n => n + 1 * 2)

import cats.instances.option._ // for Functor
import cats.instances.list._   // for Functor

doMath(Option(20))
// res3: Option[Int] = Some(22)

doMath(List(1, 2, 3))
// res4: List[Int] = List(3, 4, 5)
```

To illustrate how this works, let’s take a look at the definition of the `map` method in `cats.syntax.functor`. Here’s a simplified version of the code:

```scala
implicit class FunctorOps[F[_], A](src: F[A]) {
  def map[B](func: A => B)
      (implicit functor: Functor[F]): F[B] =
    functor.map(src)(func)
}
```

The compiler can use this extension method to insert a `map` method wherever no built-in `map` is available:

```scala
foo.map(value => value + 1)
```

Assuming `foo` has no built-in `map` method, the compiler detects the potential error and wraps the expression in a `FunctorOps` to fix the code:

```scala
new FunctorOps(foo).map(value => value + 1)
```

The `map` method of `FunctorOps` requires an implicit `Functor` as a parameter. This means this code will only compile if we have a `Functor` for `F` in scope. If we don’t, we get a compiler error:

```scala
final case class Box[A](value: A)

val box = Box[Int](123)

box.map(value => value + 1)
// <console>:34: error: value map is not a member of Box[Int]
//        box.map(value => value + 1)
//            ^
```

### 3.5.3 Instances for Custom Types

We can define a functor simply by defining its map method. Here’s an example of a `Functor` for `Option`, even though such a thing already exists in [`cats.instances`](http://typelevel.org/cats/api/cats/instances/). The implementation is trivial—we simply call `Option's` `map` method:

```scala
implicit val optionFunctor: Functor[Option] =
  new Functor[Option] {
    def map[A, B](value: Option[A])(func: A => B): Option[B] =
      value.map(func)
  }
```

Sometimes we need to inject dependencies into our instances. For example, if we had to define a custom `Functor` for `Future` (another hypothetical example—Cats provides one in `cats.instances.future`) we would need to account for the implicit `ExecutionContext` parameter on `future.map`. We can’t add extra parameters to `functor.map` so we have to account for the dependency when we create the instance:

```scala
import scala.concurrent.{Future, ExecutionContext}

implicit def futureFunctor
    (implicit ec: ExecutionContext): Functor[Future] =
  new Functor[Future] {
    def map[A, B](value: Future[A])(func: A => B): Future[B] =
      value.map(func)
  }
```

Whenever we summon a `Functor` for `Future`, either directly using `Functor.apply` or indirectly via the `map` extension method, the compiler will locate `futureFunctor` by implicit resolution and recursively search for an `ExecutionContext` at the call site. This is what the expansion might look like:

```scala
// We write this:
Functor[Future]

// The compiler expands to this first:
Functor[Future](futureFunctor)

// And then to this:
Functor[Future](futureFunctor(executionContext))
```

### 3.5.4 Exercise: Branching out with Functors

Write a `Functor` for the following binary tree data type. Verify that the code works as expected on instances of `Branch` and `Leaf`:

```scala
sealed trait Tree[+A]

final case class Branch[A](left: Tree[A], right: Tree[A])
  extends Tree[A]

final case class Leaf[A](value: A) extends Tree[A]
```

The semantics are similar to writing a `Functor` for `List`. We recurse over the data structure, applying the function to every `Leaf` we find. The functor laws intuitively require us to retain the same structure with the same pattern of `Branch` and `Leaf` nodes:

```scala
import cats.Functor

implicit val treeFunctor: Functor[Tree] =
  new Functor[Tree] {
    def map[A, B](tree: Tree[A])(func: A => B): Tree[B] =
      tree match {
        case Branch(left, right) =>
          Branch(map(left)(func), map(right)(func))
        case Leaf(value) =>
          Leaf(func(value))
      }
  }
```

Let’s use our `Functor` to transform some `Trees`:

```scala
Branch(Leaf(10), Leaf(20)).map(_ * 2)
// <console>:42: error: value map is not a member of wrapper.Branch[Int]
//        Branch(Leaf(10), Leaf(20)).map(_ * 2)
//                                   ^
```

Oops! This falls foul of the same invariance problem we discussed in Section 1.6.1. The compiler can find a `Functor` instance for `Tree` but not for `Branch` or `Leaf`. Let’s add some smart constructors to compensate:

```scala
object Tree {
  def branch[A](left: Tree[A], right: Tree[A]): Tree[A] =
    Branch(left, right)

  def leaf[A](value: A): Tree[A] =
    Leaf(value)
}
```

Now we can use our `Functor` properly:

```scala
Tree.leaf(100).map(_ * 2)
// res10: wrapper.Tree[Int] = Leaf(200)

Tree.branch(Tree.leaf(10), Tree.leaf(20)).map(_ * 2)
// res11: wrapper.Tree[Int] = Branch(Leaf(20),Leaf(40))
```

## 3.6 Contravariant and Invariant Functors

As we have seen, we can think of `Functor's` `map` method as “appending” a transformation to a chain. We’re now going to look at two other type classes, one representing *prepending* operations to a chain, and one representing building a *bidirectional* chain of operations. These are called *contravariant* and *invariant functors* respectively.

*This Section is Optional!*

You don’t need to know about contravariant and invariant functors to understand monads, which are the most important pattern in this book and the focus of the next chapter. However, contravariant and invariant do come in handy in our discussion of `Semigroupal` and `Applicative` in Chapter 6.

If you want to move on to monads now, feel free to skip straight to Chapter 4. Come back here before you read Chapter 6.

### 3.6.1 Contravariant Functors and the contramap Method

The first of our type classes, the *contravariant functor*, provides an operation called `contramap` that represents “prepending” an operation to a chain. The general type signature is shown in Figure 5.

![Figure 5: Type chart: the contramap method](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE3NjJweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE3NjIgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MC4zICgzMzgzOSkgLSBodHRwOi8vd3d3LmJvaGVtaWFuY29kaW5nLmNvbS9za2V0Y2ggLS0+CiAgICA8dGl0bGU+Z2VuZXJpYy1jb250cmFtYXA8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xIiBjeD0iNjQiIGN5PSI2My45MDI0MzkiIHJ4PSI2NCIgcnk9IjYzLjkwMjQzOSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTIiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTI4IiBoZWlnaHQ9IjEyNy44MDQ4NzgiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMyIgcG9pbnRzPSIzMTQuODc2MDY5IDEwOC42MzQxNDYgMjcyLjU1NTUzMSAxMzAuODQ5NDUzIDI4MC42MzgwMzUgODMuNzk2Njc3OSAyNDYuNCA1MC40NzM3MTczIDI5My43MTU4IDQzLjYwODgwOTkgMzE0Ljg3NjA2OSAwLjc5ODc4MDQ4OCAzMzYuMDM2MzM4IDQzLjYwODgwOTkgMzgzLjM1MjEzOCA1MC40NzM3MTczIDM0OS4xMTQxMDQgODMuNzk2Njc3OSAzNTcuMTk2NjA3IDEzMC44NDk0NTMiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay00IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjEzNi45NTIxMzgiIGhlaWdodD0iMTMwLjA1MDY3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC01IiBwb2ludHM9IjE2MS42IDQ3LjkyNjgyOTMgMTkzLjYgNDcuOTI2ODI5MyAxOTMuNiAzMS45NTEyMTk1IDIyNS42IDYzLjUwMTI2NTIgMTkzLjYgOTUuODUzNjU4NSAxOTMuNiA3OS44NzgwNDg4IDE2MS42IDc5Ljg3ODA0ODgiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay02IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjY0IiBoZWlnaHQ9IjYzLjkwMjQzOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC03IiBwb2ludHM9IjY4LjQ3NjA2OTIgMTA4IDI2LjE1NTUzMSAxMzAuMjQ5MjI0IDM0LjIzODAzNDYgODMuMTI0NjExOCAtOS40MTQ2OTEyNWUtMTQgNDkuNzUwNzc2NCA0Ny4zMTU4MDAxIDQyLjg3NTM4ODIgNjguNDc2MDY5MiAwIDg5LjYzNjMzODMgNDIuODc1Mzg4MiAxMzYuOTUyMTM4IDQ5Ljc1MDc3NjQgMTAyLjcxNDEwNCA4My4xMjQ2MTE4IDExMC43OTY2MDcgMTMwLjI0OTIyNCI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTgiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTM2Ljk1MjEzOCIgaGVpZ2h0PSIxMzAuMjQ5MjI0IiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTkiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiByeD0iNi40Ij48L3JlY3Q+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTYwIiBoZWlnaHQ9IjE2MCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTkiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xMSIgY3g9IjY0IiBjeT0iNjQiIHJ4PSI2NCIgcnk9IjY0Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTIiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTI4IiBoZWlnaHQ9IjEyOCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTExIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTMiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiByeD0iNi40Ij48L3JlY3Q+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTYwIiBoZWlnaHQ9IjE2MCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0iZ2VuZXJpYy1jb250cmFtYXAiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3NjIiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC03IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg3ODcuMDAwMDAwLCA3NS4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNi40Ij4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgbWFzaz0idXJsKCNtYXNrLTIpIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMSIgbWFzaz0idXJsKCNtYXNrLTQpIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgbWFzaz0idXJsKCNtYXNrLTYpIiBmaWxsPSIjMDAwMDAwIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjEyMTMgMTIzIDEyNDUgMTIzIDEyNDUgMTA3IDEyNzcgMTM4LjU5ODIxNCAxMjQ1IDE3MSAxMjQ1IDE1NSAxMjEzIDE1NSI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iRltCXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzEyLjYiIHk9IjMxNCI+RltCXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkZbQV0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEzNTYuNiIgeT0iMzE0Ij5GW0FdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1CIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI5MDAuNCIgeT0iMzE0Ij5BID0mZ3Q7IEI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC05IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyODAuMDAwMDAwLCA1Ny4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNi40Ij4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTEuMjAwMDAwLCAxNS4yMDAwMDApIiBmaWxsPSIjRkZGRkZGIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEiIG1hc2s9InVybCgjbWFzay04KSIgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJSZWN0YW5nbGUtMSIgbWFzaz0idXJsKCNtYXNrLTEwKSIgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTgiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEzMjAuMDAwMDAwLCA1Ny4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNi40Ij4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxNi4wMDAwMDAsIDE5LjIwMDAwMCkiIGZpbGw9IiNGRkZGRkYiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgbWFzaz0idXJsKCNtYXNrLTEyKSIgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iUmVjdGFuZ2xlLTEiIG1hc2s9InVybCgjbWFzay0xNCkiIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iY29udHJhbWFwIiBmb250LWZhbWlseT0iRmlyYU1vbm8tQm9sZCwgRmlyYSBNb25vIiBmb250LXNpemU9IjUxLjIiIGZvbnQtd2VpZ2h0PSJib2xkIiBmaWxsPSIjRjZBNjIzIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI0NzQuMjYiIHk9IjE1MSI+Y29udHJhbWFwPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 5: Type chart: the contramap method

The `contramap` method only makes sense for data types that represent *transformations*. For example, we can’t define `contramap` for an `Option` because there is no way of feeding a value in an `Option[B]` backwards through a function `A => B`. However, we can define `contramap` for the `Printable` type class we discussed in Chapter 1:

```scala
trait Printable[A] {
  def format(value: A): String
}
```

A `Printable[A]` represents a transformation from `A` to `String`. Its `contramap` method accepts a function `func` of type `B => A` and creates a new `Printable[B]`:

```scala
trait Printable[A] {
  def format(value: A): String

  def contramap[B](func: B => A): Printable[B] =
    ???
}

def format[A](value: A)(implicit p: Printable[A]): String =
  p.format(value)
```

#### 3.6.1.1 Exercise: Showing off with Contramap

Implement the `contramap` method for `Printable` above. Start with the following code template and replace the `???` with a working method body:

```scala
trait Printable[A] {
  def format(value: A): String

  def contramap[B](func: B => A): Printable[B] =
    new Printable[B] {
      def format(value: B): String =
        ???
    }
}
```

If you get stuck, think about the types. You need to turn `value`, which is of type `B`, into a `String`. What functions and methods do you have available and in what order do they need to be combined?

Here’s a working implementation. We call `func` to turn the `B` into an `A` and then use our original `Printable` to turn the `A` into a `String`. In a small show of sleight of hand we use a `self` alias to distinguish the outer and inner `Printables`:

```scala
trait Printable[A] {
  self =>

  def format(value: A): String

  def contramap[B](func: B => A): Printable[B] =
    new Printable[B] {
      def format(value: B): String =
        self.format(func(value))
    }
}

def format[A](value: A)(implicit p: Printable[A]): String =
  p.format(value)
```

For testing purposes, let’s define some instances of `Printable` for `String` and `Boolean`:

```scala
implicit val stringPrintable: Printable[String] =
  new Printable[String] {
    def format(value: String): String =
      "\"" + value + "\""
  }

implicit val booleanPrintable: Printable[Boolean] =
  new Printable[Boolean] {
    def format(value: Boolean): String =
      if(value) "yes" else "no"
  }

format("hello")
// res3: String = "hello"

format(true)
// res4: String = yes
```

Now define an instance of `Printable` for the following `Box` case class. You’ll need to write this as an `implicit def` as described in Section 1.2.3:

```scala
final case class Box[A](value: A)
```

Rather than writing out the complete definition from scratch (`new Printable[Box]` etc…), create your instance from an existing instance using `contramap`.

To make the instance generic across all types of `Box`, we base it on the `Printable` for the type inside the `Box`. We can either write out the complete definition by hand:

```scala
implicit def boxPrintable[A](implicit p: Printable[A]) =
  new Printable[Box[A]] {
    def format(box: Box[A]): String =
      p.format(box.value)
  }
```

or use `contramap` to base the new instance on the implicit parameter:

```scala
implicit def boxPrintable[A](implicit p: Printable[A]) =
  p.contramap[Box[A]](_.value)
```

Using `contramap` is much simpler, and conveys the functional programming approach of building solutions by combining simple building blocks using pure functional combinators.

Your instance should work as follows:

```scala
format(Box("hello world"))
// res5: String = "hello world"

format(Box(true))
// res6: String = yes
```

If we don’t have a `Printable` for the type inside the `Box`, calls to `format` should fail to compile:

```scala
format(Box(123))
// <console>:21: error: could not find implicit value for parameter p: Printable[Box[Int]]
//        format(Box(123))
//              ^
```

### 3.6.2 Invariant functors and the imap method

*Invariant functors* implement a method called `imap` that is informally equivalent to a combination of `map` and `contramap`. If `map` generates new type class instances by appending a function to a chain, and `contramap` generates them by prepending an operation to a chain, `imap` generates them via a pair of bidirectional transformations.

The most intuitive examples of this are a type class that represents encoding and decoding as some data type, such as Play JSON’s [`Format`](https://www.playframework.com/documentation/2.6.x/ScalaJsonCombinators#Format) and scodec’s [`Codec`](http://scodec.org/guide/Core+Algebra.html#Codec). We can build our own `Codec` by enhancing `Printable` to support encoding and decoding to/from a `String`:

```scala
trait Codec[A] {
  def encode(value: A): String
  def decode(value: String): A
  def imap[B](dec: A => B, enc: B => A): Codec[B] = ???
}

def encode[A](value: A)(implicit c: Codec[A]): String =
  c.encode(value)

def decode[A](value: String)(implicit c: Codec[A]): A =
  c.decode(value)
```

The type chart for `imap` is shown in Figure 6. If we have a `Codec[A]` and a pair of functions `A => B` and `B => A`, the `imap` method creates a `Codec[B]`:

![Figure 6: Type chart: the imap method](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE3NjNweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE3NjMgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MC4zICgzMzgzOSkgLSBodHRwOi8vd3d3LmJvaGVtaWFuY29kaW5nLmNvbS9za2V0Y2ggLS0+CiAgICA8dGl0bGU+Z2VuZXJpYy1pbWFwPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMSIgY3g9IjQzLjc5MjQ3MzEiIGN5PSI0NC40MTQ2MzQxIiByeD0iNDMuNzkyNDczMSIgcnk9IjQzLjQxNDYzNDEiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0yIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9Ijg3LjU4NDk0NjIiIGhlaWdodD0iODYuODI5MjY4MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0zIiBwb2ludHM9IjIxNS40NTYyNzggNzMuODA0ODc4IDE4Ni40OTgxMzcgODguODk3NzIwMyAxOTIuMDI4NjUgNTYuOTMwNTY3NSAxNjguNjAxMDIyIDM0LjI5MTMwNDEgMjAwLjk3NzIwNyAyOS42MjczNTk0IDIxNS40NTYyNzggMC41NDI2ODI5MjcgMjI5LjkzNTM0OSAyOS42MjczNTk0IDI2Mi4zMTE1MzUgMzQuMjkxMzA0MSAyMzguODgzOTA2IDU2LjkzMDU2NzUgMjQ0LjQxNDQxOSA4OC44OTc3MjAzIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI5My43MTA1MTMxIiBoZWlnaHQ9Ijg4LjM1NTAzNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNSIgcG9pbnRzPSIxMTAuNTc1OTk1IDMzLjU2MDk3NTYgMTMyLjQ3MjIzMSAzMy41NjA5NzU2IDEzMi40NzIyMzEgMjIuNzA3MzE3MSAxNTQuMzY4NDY4IDQ0LjE0MjA4MDkgMTMyLjQ3MjIzMSA2Ni4xMjE5NTEyIDEzMi40NzIyMzEgNTUuMjY4MjkyNyAxMTAuNTc1OTk1IDU1LjI2ODI5MjciPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay02IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjQzLjc5MjQ3MzEiIGhlaWdodD0iNDMuNDE0NjM0MSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC03IiBjeD0iMjE0Ljc5MjQ3MyIgY3k9IjQ3LjQxNDYzNDEiIHJ4PSI0My43OTI0NzMxIiByeT0iNDMuNDE0NjM0MSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTgiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODcuNTg0OTQ2MiIgaGVpZ2h0PSI4Ni44MjkyNjgzIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTkiIHBvaW50cz0iNDcuMDg5MjA1OCA3My4yNjIxOTUxIDE4LjEzMTA2NDcgODguMzU1MDM3MyAyMy42NjE1Nzc2IDU2LjM4Nzg4NDUgMC4yMzM5NDkyODcgMzMuNzQ4NjIxMiAzMi42MTAxMzUzIDI5LjA4NDY3NjQgNDcuMDg5MjA1OCA2LjMyMzgzMDM1ZS0xNSA2MS41NjgyNzY0IDI5LjA4NDY3NjQgOTMuOTQ0NDYyNCAzMy43NDg2MjEyIDcwLjUxNjgzNDEgNTYuMzg3ODg0NSA3Ni4wNDczNDY5IDg4LjM1NTAzNzMiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0xMCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI5My43MTA1MTMxIiBoZWlnaHQ9Ijg4LjM1NTAzNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMTEiIHBvaW50cz0iMTEwLjU3NTk5NSAzMi41NjA5NzU2IDEzMi40NzIyMzEgMzIuNTYwOTc1NiAxMzIuNDcyMjMxIDIxLjcwNzMxNzEgMTU0LjM2ODQ2OCA0My4xNDIwODA5IDEzMi40NzIyMzEgNjUuMTIxOTUxMiAxMzIuNDcyMjMxIDU0LjI2ODI5MjcgMTEwLjU3NTk5NSA1NC4yNjgyOTI3Ij48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTIiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNDMuNzkyNDczMSIgaGVpZ2h0PSI0My40MTQ2MzQxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0xMyIgcG9pbnRzPSI0NC41MDk0NDUgNzAuMiAxNy4wMDEwOTUyIDg0LjY2MTk5NTMgMjIuMjU0NzIyNSA1NC4wMzA5OTc3IC0xLjE1MDE5MTA1ZS0xMyAzMi4zMzgwMDQ3IDMwLjc1NTI3MDEgMjcuODY5MDAyMyA0NC41MDk0NDUgMCA1OC4yNjM2MTk5IDI3Ljg2OTAwMjMgODkuMDE4ODg5OSAzMi4zMzgwMDQ3IDY2Ljc2NDE2NzQgNTQuMDMwOTk3NyA3Mi4wMTc3OTQ4IDg0LjY2MTk5NTMiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4OS4wMTg4ODk5IiBoZWlnaHQ9Ijg0LjY2MTk5NTMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTE1IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTA0IiBoZWlnaHQ9IjEwNCIgcng9IjYuNCI+PC9yZWN0PgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE2IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjEwNCIgaGVpZ2h0PSIxMDQiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTE3IiBjeD0iNDEuNiIgY3k9IjQxLjYiIHJ4PSI0MS42IiByeT0iNDEuNiI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE4IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjgzLjIiIGhlaWdodD0iODMuMiIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTE3Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTkiIHg9IjAiIHk9IjAiIHdpZHRoPSIxMDQiIGhlaWdodD0iMTA0IiByeD0iNi40Ij48L3JlY3Q+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMjAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTA0IiBoZWlnaHQ9IjEwNCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTE5Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0iZ2VuZXJpYy1pbWFwIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzYzIiBoZWlnaHQ9IjM2MCI+PC9yZWN0PgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAtNyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNjA2LjAwMDAwMCwgOTIuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjYuNCI+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEiIG1hc2s9InVybCgjbWFzay0yKSIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEiIG1hc2s9InVybCgjbWFzay00KSIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJQYXRoLTEiIG1hc2s9InVybCgjbWFzay02KSIgZmlsbD0iIzAwMDAwMCIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTciIHRyYW5zZm9ybT0idHJhbnNsYXRlKDkzOC4wMDAwMDAsIDkzLjAwMDAwMCkiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI2LjQiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBtYXNrPSJ1cmwoI21hc2stOCkiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stMTApIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgbWFzaz0idXJsKCNtYXNrLTEyKSIgZmlsbD0iIzAwMDAwMCIgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiNGNkE2MjMiIHBvaW50cz0iMTI0MSAxMjEgMTI3MyAxMjEgMTI3MyAxMDUgMTMwNSAxMzYuNTk4MjE0IDEyNzMgMTY5IDEyNzMgMTUzIDEyNDEgMTUzIj48L3BvbHlnb24+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJGW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIzMTIuNiIgeT0iMzE0Ij5GW0FdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iRltCXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTM1Ni42IiB5PSIzMTQiPkZbQl08L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBLT0mZ3Q7LUIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjY4My40IiB5PSIzMTQiPkEgPSZndDsgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IiwiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijg4Ni40IiB5PSIxODUiPiw8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJCLT0mZ3Q7LUEiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijk4My40IiB5PSIzMTQiPkIgPSZndDsgQTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTkiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEzNDcuMDAwMDAwLCA4NS4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNi40Ij4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNy4xNTAwMDAsIDkuNzUwMDAwKSIgZmlsbD0iI0ZGRkZGRiI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stMTQpIiB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJSZWN0YW5nbGUtMSIgbWFzaz0idXJsKCNtYXNrLTE2KSIgeGxpbms6aHJlZj0iI3BhdGgtMTUiPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC04IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgzMDcuMDAwMDAwLCA4NS4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNi40Ij4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMC40MDAwMDAsIDEyLjQ4MDAwMCkiIGZpbGw9IiNGRkZGRkYiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgbWFzaz0idXJsKCNtYXNrLTE4KSIgeGxpbms6aHJlZj0iI3BhdGgtMTciPjwvdXNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iUmVjdGFuZ2xlLTEiIG1hc2s9InVybCgjbWFzay0yMCkiIHhsaW5rOmhyZWY9IiNwYXRoLTE5Ij48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iaW1hcCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI1MS4yIiBmb250LXdlaWdodD0iYm9sZCIgZmlsbD0iI0Y2QTYyMyI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNDQ3LjA2IiB5PSIxNDgiPmltYXA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 6: Type chart: the imap method

As an example use case, imagine we have a basic `Codec[String]`, whose `encode` and `decode` methods are both a no-op:

```scala
implicit val stringCodec: Codec[String] =
  new Codec[String] {
    def encode(value: String): String = value
    def decode(value: String): String = value
  }
```

We can construct many useful `Codecs` for other types by building off of `stringCodec` using `imap`:

```scala
implicit val intCodec: Codec[Int] =
  stringCodec.imap(_.toInt, _.toString)

implicit val booleanCodec: Codec[Boolean] =
  stringCodec.imap(_.toBoolean, _.toString)
```

*Coping with Failure*

Note that the `decode` method of our `Codec` type class doesn’t account for failures. If we want to model more sophisticated relationships we can move beyond functors to look at *lenses* and *optics*.

Optics are beyond the scope of this book. However, Julien Truffaut’s library [Monocle](http://julien-truffaut.github.io/Monocle/) provides a great starting point for further investigation.

#### 3.6.2.1 Transformative Thinking with imap

Implement the `imap` method for `Codec` above.

Here’s a working implementation:

```scala
trait Codec[A] {
  def encode(value: A): String
  def decode(value: String): A

  def imap[B](dec: A => B, enc: B => A): Codec[B] = {
    val self = this
    new Codec[B] {
      def encode(value: B): String =
        self.encode(enc(value))

      def decode(value: String): B =
        dec(self.decode(value))
    }
  }
}
```

Demonstrate your `imap` method works by creating a `Codec` for `Double`.

We can implement this using the `imap` method of `stringCodec`:

```scala
implicit val doubleCodec: Codec[Double] =
  stringCodec.imap[Double](_.toDouble, _.toString)
```

Finally, implement a `Codec` for the following `Box` type:

```scala
case class Box[A](value: A)
```

We need a generic `Codec` for `Box[A]` for any given `A`. We create this by calling `imap` on a `Codec[A]`, which we bring into scope using an implicit parameter:

```scala
implicit def boxCodec[A](implicit c: Codec[A]): Codec[Box[A]] =
  c.imap[Box[A]](Box(_), _.value)
```

Your instances should work as follows:

```scala
encode(123.4)
// res0: String = 123.4

decode[Double]("123.4")
// res1: Double = 123.4

encode(Box(123.4))
// res2: String = 123.4

decode[Box[Double]]("123.4")
// res3: Box[Double] = Box(123.4)
```

*What’s With the Names?*

What’s the relationship between the terms “contravariance”, “invariance”, and “covariance” and these different kinds of functor?

If you recall from Section 1.6.1, variance affects subtyping, which is essentially our ability to use a value of one type in place of a value of another type without breaking the code.

Subtyping can be viewed as a conversion. If `B` is a subtype of `A`, we can always convert a `B` to an `A`.

Equivalently we could say that `B` is a subtype of `A` if there exists a function `B => A`. A standard covariant functor captures exactly this. If `F` is a covariant functor, wherever we have an `F[B]` and a conversion `B => A` we can always convert to an `F[A]`.

A contravariant functor captures the opposite case. If `F` is a contravariant functor, whenever we have a `F[A]` and a conversion `B => A` we can convert to an `F[B]`.

Finally, invariant functors capture the case where we can convert from `F[A]` to `F[B]` via a function `A => B` and vice versa via a function `B => A`.

## 3.7 Contravariant and Invariant in Cats

Let’s look at the implementation of contravariant and invariant functors in Cats, provided by the [`cats.Contravariant`](http://typelevel.org/cats/api/cats/Contravariant.html) and [`cats.Invariant`](http://typelevel.org/cats/api/cats/Invariant.html) type classes. Here’s a simplified version of the code:

```scala
trait Contravariant[F[_]] {
  def contramap[A, B](fa: F[A])(f: B => A): F[B]
}

trait Invariant[F[_]] {
  def imap[A, B](fa: F[A])(f: A => B)(g: B => A): F[B]
}
```

### 3.7.1 Contravariant in Cats

We can summon instances of `Contravariant` using the `Contravariant.apply` method. Cats provides instances for data types that consume parameters, including `Eq`, `Show`, and `Function1`. Here’s an example:

```scala
import cats.Contravariant
import cats.Show
import cats.instances.string._

val showString = Show[String]

val showSymbol = Contravariant[Show].
  contramap(showString)((sym: Symbol) => s"'${sym.name}")

showSymbol.show('dave)
// res2: String = 'dave
```

More conveniently, we can use [`cats.syntax.contravariant`](http://typelevel.org/cats/api/cats/syntax/package$$contravariant$), which provides a `contramap` extension method:

```scala
import cats.syntax.contravariant._ // for contramap

showString.contramap[Symbol](_.name).show('dave)
// res3: String = dave
```

### 3.7.2 Invariant in Cats

Among other types, Cats provides an instance of `Invariant` for `Monoid`. This is a little different from the `Codec` example we introduced in Section 3.6.2. If you recall, this is what `Monoid` looks like:

```scala
package cats

trait Monoid[A] {
  def empty: A
  def combine(x: A, y: A): A
}
```

Imagine we want to produce a `Monoid` for Scala’s [`Symbol`](http://www.scala-lang.org/api/2.12.1/scala/Symbol.html) type. Cats doesn’t provide a `Monoid` for `Symbol` but it does provide a `Monoid` for a similar type: `String`. We can write our new semigroup with an `empty` method that relies on the empty `String`, and a `combine` method that works as follows:

1. accept two `Symbols` as parameters;
2. convert the `Symbols` to `Strings`;
3. combine the `Strings` using `Monoid[String]`;
4. convert the result back to a `Symbol`.

We can implement `combine` using `imap`, passing functions of type `String => Symbol` and `Symbol => String` as parameters. Here’ the code, written out using the `imap` extension method provided by `cats.syntax.invariant`:

```scala
import cats.Monoid
import cats.instances.string._ // for Monoid
import cats.syntax.invariant._ // for imap
import cats.syntax.semigroup._ // for |+|

implicit val symbolMonoid: Monoid[Symbol] =
  Monoid[String].imap(Symbol.apply)(_.name)

Monoid[Symbol].empty
// res5: Symbol = '

'a |+| 'few |+| 'words
// res6: Symbol = 'afewwords
```

## 3.8 Aside: Partial Unification

In Section 3.2 we saw a curious compiler error. The following code compiled perfectly if we had the `-Ypartial-unification` compiler flag enabled:

```scala
import cats.Functor
import cats.instances.function._ // for Functor
import cats.syntax.functor._     // for map

val func1 = (x: Int)    => x.toDouble
val func2 = (y: Double) => y * 2

val func3 = func1.map(func2)
// func3: Int => Double = scala.runtime.AbstractFunction1$$Lambda$7404/1466963433@46f792aa
```

but failed if the flag was missing:

```scala
val func3 = func1.map(func2)
// <console>: error: value map is not a member of Int => Double
//        val func3 = func1.map(func2)
                            ^
```

Obviously “partial unification” is some kind of optional compiler behaviour, without which our code will not compile. We should take a moment to describe this behaviour and discuss some gotchas and workarounds.

### 3.8.1 Unifying Type Constructors

In order to compile an expression like `func1.map(func2)` above, the compiler has to search for a `Functor` for `Function1`. However, `Functor` accepts a type constructor with one parameter:

```scala
trait Functor[F[_]] {
  def map[A, B](fa: F[A])(func: A => B): F[B]
}
```

and `Function1` has two type parameters (the function argument and the result type):

```scala
trait Function1[-A, +B] {
  def apply(arg: A): B
}
```

The compiler has to fix one of the two parameters of `Function1` to create a type constructor of the correct kind to pass to `Functor`. It has two options to choose from:

```scala
type F[A] = Int => A
type F[A] = A => Double
```

*We* know that the former of these is the correct choice. However, earlier versions of the Scala compiler were not able to make this inference. This infamous limitation, known as [SI-2712](https://issues.scala-lang.org/browse/SI-2712), prevented the compiler from “unifying” type constructors of different arities. This compiler limitation is now fixed, although we have to enable the fix via a compiler flag in `build.sbt`:

```scala
scalacOptions += "-Ypartial-unification"
```

### 3.8.2 Left-to-Right Elimination

The partial unification in the Scala compiler works by fixing type parameters from left to right. In the above example, the compiler fixes the `Int` in `Int => Double` and looks for a `Functor` for functions of type `Int => ?`:

```scala
type F[A] = Int => A

val functor = Functor[F]
```

This left-to-right elimination works for a wide variety of common scenarios, including `Functors` for types such as `Function1` and `Either`:

```scala
import cats.instances.either._ // for Functor

val either: Either[String, Int] = Right(123)
// either: Either[String,Int] = Right(123)

either.map(_ + 1)
// res2: scala.util.Either[String,Int] = Right(124)
```

However, there are situations where left-to-right elimination is not the correct choice. One example is the `Or` type in [Scalactic](http://scalactic.org/), which is a conventionally left-biased equivalent of `Either`:

```scala
type PossibleResult = ActualResult Or Error
```

Another example is the `Contravariant` functor for `Function1`.

While the covariant `Functor` for `Function1` implements `andThen` -style left-to-right function composition, the `Contravariant` functor implements `compose` -style right-to-left composition. In other words, the following expressions are all equivalent:

```scala
val func3a: Int => Double =
  a => func2(func1(a))

val func3b: Int => Double =
  func2.compose(func1)

// Hypothetical example. This won't actually compile:
val func3c: Int => Double =
  func2.contramap(func1)
```

If we try this for real, however, our code won’t compile:

```scala
import cats.syntax.contravariant._ // for contramap

val func3c = func2.contramap(func1)
// <console>:27: error: value contramap is not a member of Double => Double
//        val func3c = func2.contramap(func1)
//                           ^
```

The problem here is that the `Contravariant` for `Function1` fixes the return type and leaves the parameter type varying, requiring the compiler to eliminate type parameters from right to left, as shown below and in Figure 7:

```scala
type F[A] = A => Double
```

![Figure 7: Type chart: contramapping over a Function1](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjMyNXB4IiB2aWV3Qm94PSIwIDAgMTc2MSAzMjUiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5mdW5jdGlvbi1jb250cmFtYXA8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xIiBjeD0iMjQ4LjQwMzY1MyIgY3k9IjU2LjUzMzc0MjMiIHJ4PSI1MS40MDM2NTMiIHJ5PSI1MS41MzM3NDIzIj48L2VsbGlwc2U+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMiIgcG9pbnRzPSIxMjQuMzcyMzA2IDQxLjI5NDQ3ODUgMTUwLjA3NDEzMiA0MS4yOTQ0Nzg1IDE1MC4wNzQxMzIgMjguNDExMDQyOSAxNzUuNzc1OTU5IDUzLjg1NDM4OTkgMTUwLjA3NDEzMiA3OS45NDQ3ODUzIDE1MC4wNzQxMzIgNjcuMDYxMzQ5NyAxMjQuMzcyMzA2IDY3LjA2MTM0OTciPjwvcG9seWdvbj4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0zIiBjeD0iNTEuNDAzNjUzIiBjeT0iNTIuMTc3OTE0MSIgcng9IjUxLjQwMzY1MyIgcnk9IjUxLjUzMzc0MjMiPjwvZWxsaXBzZT4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC00IiBwb2ludHM9IjI0NS40ODA4OTggODYuOTYzMTkwMiAyMTEuNDg5OCAxMDQuODc4NTkzIDIxNy45ODE1MjIgNjYuOTMzMTYxMyAxOTAuNDgyMTQ2IDQwLjA2MDA1NzcgMjI4LjQ4NTM0OSAzNC41MjM4OTM5IDI0NS40ODA4OTggMCAyNjIuNDc2NDQ3IDM0LjUyMzg5MzkgMzAwLjQ3OTY0OSA0MC4wNjAwNTc3IDI3Mi45ODAyNzMgNjYuOTMzMTYxMyAyNzkuNDcxOTk1IDEwNC44Nzg1OTMiPjwvcG9seWdvbj4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC01IiBwb2ludHM9IjEyMi4zNzIzMDYgMzkuMjk0NDc4NSAxNDguMDc0MTMyIDM5LjI5NDQ3ODUgMTQ4LjA3NDEzMiAyNi40MTEwNDI5IDE3My43NzU5NTkgNTEuODU0Mzg5OSAxNDguMDc0MTMyIDc3Ljk0NDc4NTMgMTQ4LjA3NDEzMiA2NS4wNjEzNDk3IDEyMi4zNzIzMDYgNjUuMDYxMzQ5NyI+PC9wb2x5Z29uPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTYiIHBvaW50cz0iMjU0LjQ4MDg5OCA4Ny45NjMxOTAyIDIyMC40ODk4IDEwNS44Nzg1OTMgMjI2Ljk4MTUyMiA2Ny45MzMxNjEzIDE5OS40ODIxNDYgNDEuMDYwMDU3NyAyMzcuNDg1MzQ5IDM1LjUyMzg5MzkgMjU0LjQ4MDg5OCAxIDI3MS40NzY0NDcgMzUuNTIzODkzOSAzMDkuNDc5NjQ5IDQxLjA2MDA1NzcgMjgxLjk4MDI3MyA2Ny45MzMxNjEzIDI4OC40NzE5OTUgMTA1Ljg3ODU5MyI+PC9wb2x5Z29uPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTciIHBvaW50cz0iMTMxLjM3MjMwNiA0MC4yOTQ0Nzg1IDE1Ny4wNzQxMzIgNDAuMjk0NDc4NSAxNTcuMDc0MTMyIDI3LjQxMTA0MjkgMTgyLjc3NTk1OSA1Mi44NTQzODk5IDE1Ny4wNzQxMzIgNzguOTQ0Nzg1MyAxNTcuMDc0MTMyIDY2LjA2MTM0OTcgMTMxLjM3MjMwNiA2Ni4wNjEzNDk3Ij48L3BvbHlnb24+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0iZnVuY3Rpb24tY29udHJhbWFwIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzYxIiBoZWlnaHQ9IjMyNSI+PC9yZWN0PgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAtNSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMjAzLjAwMDAwMCwgNTEuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPGVsbGlwc2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSIyNDguNDAzNjUzIiBjeT0iNTYuNTMzNzQyMyIgcng9IjQ5LjQwMzY1MyIgcnk9IjQ5LjUzMzc0MjMiPjwvZWxsaXBzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJQYXRoLTEiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iIzAwMDAwMCIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0yIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTEyNi4zNzIzMDYsNDMuMjk0NDc4NSBMMTUwLjA3NDEzMiw0My4yOTQ0Nzg1IEwxNTIuMDc0MTMyLDQzLjI5NDQ3ODUgTDE1Mi4wNzQxMzIsNDEuMjk0NDc4NSBMMTUyLjA3NDEzMiwzMy4yMDUxNjk4IEwxNzIuOTUxMDQ0LDUzLjg3MjEyNTEgTDE1Mi4wNzQxMzIsNzUuMDY0NjYwNyBMMTUyLjA3NDEzMiw2Ny4wNjEzNDk3IEwxNTIuMDc0MTMyLDY1LjA2MTM0OTcgTDE1MC4wNzQxMzIsNjUuMDYxMzQ5NyBMMTI2LjM3MjMwNiw2NS4wNjEzNDk3IEwxMjYuMzcyMzA2LDQzLjI5NDQ3ODUgWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBvbHlnb24iIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBwb2ludHM9IjUzIDAuMDY1ODYxNzQyNCAxMDUuMzM5MjYzIDM4LjA5MjU2MjIgODUuMzQ3NDQzNSA5OS42MjEwNTYgMjAuNjUyNTU2NSA5OS42MjEwNTYgMC42NjA3MzcwMyAzOC4wOTI1NjIyIj48L3BvbHlnb24+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTUiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDgxNy4wMDAwMDAsIDUzLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNTEuNDAzNjUzIiBjeT0iNTIuMTc3OTE0MSIgcng9IjQ5LjQwMzY1MyIgcnk9IjQ5LjUzMzc0MjMiPjwvZWxsaXBzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC00Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTIxNC4xNDUwNTksMTAxLjIxODMxNyBMMjE5Ljk1Mjg4MSw2Ny4yNzA0MjIzIEwyMjAuMTI5ODI3LDY2LjIzNjEzNTUgTDIxOS4zNzkzNTQsNjUuNTAyNzUzNSBMMTk0Ljc3MjM4Miw0MS40NTYxODI0IEwyMjguNzczNjU4LDM2LjUwMzAwNDIgTDIyOS44MTQ5NDksMzYuMzUxMzEyOCBMMjMwLjI3OTcwNywzNS40MDcyMjcyIEwyNDUuNDgwODk4LDQuNTI4MzAxODQgTDI2MC42ODIwODgsMzUuNDA3MjI3MiBMMjYxLjE0Njg0NiwzNi4zNTEzMTI4IEwyNjIuMTg4MTM3LDM2LjUwMzAwNDIgTDI5Ni4xODk0MTMsNDEuNDU2MTgyNCBMMjcxLjU4MjQ0Miw2NS41MDI3NTM1IEwyNzAuODMxOTY4LDY2LjIzNjEzNTUgTDI3MS4wMDg5MTUsNjcuMjcwNDIyMyBMMjc2LjgxNjczNiwxMDEuMjE4MzE3IEwyNDYuNDEzNDI0LDg1LjE5Mzg5NzkgTDI0NS40ODA4OTgsODQuNzAyMzk5MiBMMjQ0LjU0ODM3Miw4NS4xOTM4OTc5IEwyMTQuMTQ1MDU5LDEwMS4yMTgzMTcgWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9IlBhdGgtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjMDAwMDAwIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNMTI0LjM3MjMwNiw0MS4yOTQ0Nzg1IEwxNDguMDc0MTMyLDQxLjI5NDQ3ODUgTDE1MC4wNzQxMzIsNDEuMjk0NDc4NSBMMTUwLjA3NDEzMiwzOS4yOTQ0Nzg1IEwxNTAuMDc0MTMyLDMxLjIwNTE2OTggTDE3MC45NTEwNDQsNTEuODcyMTI1MSBMMTUwLjA3NDEzMiw3My4wNjQ2NjA3IEwxNTAuMDc0MTMyLDY1LjA2MTM0OTcgTDE1MC4wNzQxMzIsNjMuMDYxMzQ5NyBMMTQ4LjA3NDEzMiw2My4wNjEzNDk3IEwxMjQuMzcyMzA2LDYzLjA2MTM0OTcgTDEyNC4zNzIzMDYsNDEuMjk0NDc4NSBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTYiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEyNTguMDAwMDAwLCA1Mi4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC02Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTIyMy4xNDUwNTksMTAyLjIxODMxNyBMMjI4Ljk1Mjg4MSw2OC4yNzA0MjIzIEwyMjkuMTI5ODI3LDY3LjIzNjEzNTUgTDIyOC4zNzkzNTQsNjYuNTAyNzUzNSBMMjAzLjc3MjM4Miw0Mi40NTYxODI0IEwyMzcuNzczNjU4LDM3LjUwMzAwNDIgTDIzOC44MTQ5NDksMzcuMzUxMzEyOCBMMjM5LjI3OTcwNywzNi40MDcyMjcyIEwyNTQuNDgwODk4LDUuNTI4MzAxODQgTDI2OS42ODIwODgsMzYuNDA3MjI3MiBMMjcwLjE0Njg0NiwzNy4zNTEzMTI4IEwyNzEuMTg4MTM3LDM3LjUwMzAwNDIgTDMwNS4xODk0MTMsNDIuNDU2MTgyNCBMMjgwLjU4MjQ0Miw2Ni41MDI3NTM1IEwyNzkuODMxOTY4LDY3LjIzNjEzNTUgTDI4MC4wMDg5MTUsNjguMjcwNDIyMyBMMjg1LjgxNjczNiwxMDIuMjE4MzE3IEwyNTUuNDEzNDI0LDg2LjE5Mzg5NzkgTDI1NC40ODA4OTgsODUuNzAyMzk5MiBMMjUzLjU0ODM3Miw4Ni4xOTM4OTc5IEwyMjMuMTQ1MDU5LDEwMi4yMTgzMTcgWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9IlBhdGgtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjMDAwMDAwIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNMTMzLjM3MjMwNiw0Mi4yOTQ0Nzg1IEwxNTcuMDc0MTMyLDQyLjI5NDQ3ODUgTDE1OS4wNzQxMzIsNDIuMjk0NDc4NSBMMTU5LjA3NDEzMiw0MC4yOTQ0Nzg1IEwxNTkuMDc0MTMyLDMyLjIwNTE2OTggTDE3OS45NTEwNDQsNTIuODcyMTI1MSBMMTU5LjA3NDEzMiw3NC4wNjQ2NjA3IEwxNTkuMDc0MTMyLDY2LjA2MTM0OTcgTDE1OS4wNzQxMzIsNjQuMDYxMzQ5NyBMMTU3LjA3NDEzMiw2NC4wNjEzNDk3IEwxMzMuMzcyMzA2LDY0LjA2MTM0OTcgTDEzMy4zNzIzMDYsNDIuMjk0NDc4NSBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUG9seWdvbiIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHBvaW50cz0iNTIuNjc4NTI1OSAwLjg1MzE2OTU0OSAxMDUuMzU3MDUyIDM5LjEyNjM1OSA4NS4yMzU2NDU0IDEwMS4wNTM2OCAyMC4xMjE0MDY0IDEwMS4wNTM2OCAtNi4zOTQ4ODQ2MmUtMTQgMzkuMTI2MzU5Ij48L3BvbHlnb24+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIxMTU0IDg1IDExOTQgODUgMTE5NCA2NSAxMjM0IDEwNC40OTc3NjcgMTE5NCAxNDUgMTE5NCAxMjUgMTE1NCAxMjUiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstWCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjcyLjQiIHk9IjI4MiI+QSA9Jmd0OyBYPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iQi09Jmd0Oy1YIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMzQzLjQiIHk9IjI4MiI+QiA9Jmd0OyBYPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iQi09Jmd0Oy1BIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI4OTAuNCIgeT0iMjgyIj5CID0mZ3Q7IEE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJjb250cmFtYXAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1Cb2xkLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTEuMjAwMDAwOCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjUxNy43NTk5OTgiIHk9IjEyMyI+Y29udHJhbWFwPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 7: Type chart: contramapping over a Function1

The compiler fails simply because of its left-to-right bias. We can prove this by creating a type alias that flips the parameters on Function1:

```scala
type <=[B, A] = A => B

type F[A] = Double <= A
```

If we re-type `func2` as an instance of `<=`, we reset the required order of elimination and we can call `contramap` as desired:

```scala
val func2b: Double <= Double = func2

val func3c = func2b.contramap(func1)
// func3c: Double <= Int = scala.runtime.AbstractFunction1$$Lambda$7404/1466963433@64b50874
```

The difference between `func2` and `func2b` is purely syntactic—both refer to the same value and the type aliases are otherwise completely compatible. Incredibly, however, this simple rephrasing is enough to give the compiler the hint it needs to solve the problem.

It is rare that we have to do this kind of right-to-left elimination. Most multi-parameter type constructors are designed to be right-biased, requiring the left-to-right elimination that is supported by the compiler out of the box. However, it is useful to know about `-Ypartial-unification` and this quirk of elimination order in case you ever come across an odd scenario like the one above.

## 3.9 Summary

Functors represent sequencing behaviours. We covered three types of functor in this chapter:

- Regular covariant `Functors`, with their `map` method, represent the ability to apply functions to a value in some context. Successive calls to `map` apply these functions in *sequence*, each accepting the result of its predecessor as a parameter.
- `Contravariant` functors, with their `contramap` method, represent the ability to “prepend” functions to a function-like context. Successive calls to `contramap` sequence these functions in the opposite order to `map`.
- `Invariant` functors, with their `imap` method, represent bidirectional transformations.

Regular `Functors` are by far the most common of these type classes, but even then it is rare to use them on their own. Functors form a foundational building block of several more interesting abstractions that we use all the time. In the following chapters we will look at two of these abstractions: *monads* and *applicative functors*.

Functors for collections are extremely important, as they transform each element independently of the rest. This allows us to parallelise or distribute transformations on large collections, a technique leveraged heavily in “map-reduce” frameworks like [Hadoop](http://hadoop.apache.org/). We will investigate this approach in more detail in the [Map-reduce](https://books.underscore.io/scala-with-cats/scala-with-cats.html#map-reduce) case study later in the book.

The `Contravariant` and `Invariant` type classes are less widely applicable but are still useful for building data types that represent transformations. We will revisit them to discuss the [`Semigroupal`](https://books.underscore.io/scala-with-cats/scala-with-cats.html#semigroupal) type class later in Chapter 6.

## 4 Monads

*Monads* are one of the most common abstractions in Scala. Many Scala programmers quickly become intuitively familiar with monads, even if we don’t know them by name.

Informally, a monad is anything with a constructor and a `flatMap` method. All of the functors we saw in the last chapter are also monads, including `Option`, `List`, and `Future`. We even have special syntax to support monads: for comprehensions. However, despite the ubiquity of the concept, the Scala standard library lacks a concrete type to encompass “things that can be `flatMapped` ”. This type class is one of the benefits brought to us by Cats.

In this chapter we will take a deep dive into monads. We will start by motivating them with a few examples. We’ll proceed to their formal definition and their implementation in Cats. Finally, we’ll tour some interesting monads that you may not have seen, providing introductions and examples of their use.

## 4.1 What is a Monad?

This is the question that has been posed in a thousand blog posts, with explanations and analogies involving concepts as diverse as cats, Mexican food, space suits full of toxic waste, and monoids in the category of endofunctors (whatever that means). We’re going to solve the problem of explaining monads once and for all by stating very simply:

> A monad is a mechanism for *sequencing computations*.

That was easy! Problem solved, right? But then again, last chapter we said functors were a control mechanism for exactly the same thing. Ok, maybe we need some more discussion…

In Section 3.1 we said that functors allow us to sequence computations ignoring some complication. However, functors are limited in that they only allow this complication to occur once at the beginning of the sequence. They don’t account further complications at each step in the sequence.

This is where monads come in. A monad’s `flatMap` method allows us to specify what happens next, taking into account an intermediate complication. The `flatMap` method of `Option` takes intermediate `Options` into account. The `flatMap` method of `List` handles intermediate `Lists`. And so on. In each case, the function passed to `flatMap` specifies the application-specific part of the computation, and `flatMap` itself takes care of the complication allowing us to `flatMap` again. Let’s ground things by looking at some examples.

**Options**

`Option` allows us to sequence computations that may or may not return values. Here are some examples:

```scala
def parseInt(str: String): Option[Int] =
  scala.util.Try(str.toInt).toOption

def divide(a: Int, b: Int): Option[Int] =
  if(b == 0) None else Some(a / b)
```

Each of these methods may “fail” by returning `None`. The `flatMap` method allows us to ignore this when we sequence operations:

```scala
def stringDivideBy(aStr: String, bStr: String): Option[Int] =
  parseInt(aStr).flatMap { aNum =>
    parseInt(bStr).flatMap { bNum =>
      divide(aNum, bNum)
    }
  }
```

We know the semantics well:

- the first call to `parseInt` returns a `None` or a `Some`;
- if it returns a `Some`, the `flatMap` method calls our function and passes us the integer `aNum`;
- the second call to `parseInt` returns a `None` or a `Some`;
- if it returns a `Some`, the `flatMap` method calls our function and passes us `bNum`;
- the call to `divide` returns a `None` or a `Some`, which is our result.

At each step, `flatMap` chooses whether to call our function, and our function generates the next computation in the sequence. This is shown in Figure 8.

![Figure 8: Type chart: flatMap for Option](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE5MTlweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE5MTkgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MC4zICgzMzgzOSkgLSBodHRwOi8vd3d3LmJvaGVtaWFuY29kaW5nLmNvbS9za2V0Y2ggLS0+CiAgICA8dGl0bGU+b3B0aW9uLWZsYXRtYXA8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xIiB4PSIwIiB5PSIwIiB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgcng9IjgiPjwvcmVjdD4KICAgICAgICA8bWFzayBpZD0ibWFzay0yIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBhdGggZD0iTTUzLjU1ODA2MzksMTQzLjE5NDE0NiBMNDcsMTgxLjQzMDU5MyBMOTkuOTAwNjcyNywxNTMuNjE5MDY0IEwxNTIuODAxMzQ1LDE4MS40MzA1OTMgTDE0Mi42OTgyMTYsMTIyLjUyNDgyOCBMMTg1LjQ5NTc1OSw4MC44MDc1MzQgTDEyNi4zNTEwMDksNzIuMjEzMjk4OCBMMTI1Ljc1MjIxLDcxIEw1My41NTgwNjM5LDE0My4xOTQxNDYgWiIgaWQ9InBhdGgtMyI+PC9wYXRoPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTM4LjQ5NTc1OSIgaGVpZ2h0PSIxMTAuNDMwNTkzIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwYXRoIGQ9Ik01MS45Nzc3OTUsMTUxLjAwNzA1MyBMNTYuNzk3NTQzMiwxMjIuOTA1NzY1IEwxNCw4MS4xODg0NzA1IEw3My4xNDQ3NTAxLDcyLjU5NDIzNTMgTDk5LjU5NTA4NjUsMTkgTDEyNi4wNDU0MjMsNzIuNTk0MjM1MyBMMTI5LjgzOTMyNiw3My4xNDU1MjE3IEw1MS45Nzc3OTUsMTUxLjAwNzA1MyBaIiBpZD0icGF0aC01Ij48L3BhdGg+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxMTUuODM5MzI2IiBoZWlnaHQ9IjEzMi4wMDcwNTMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtNyIgeD0iMCIgeT0iMCIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stOCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIyMDAiIGhlaWdodD0iMjAwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwYXRoIGQ9Ik01My41NTgwNjM5LDE0My4xOTQxNDYgTDQ3LDE4MS40MzA1OTMgTDk5LjkwMDY3MjcsMTUzLjYxOTA2NCBMMTUyLjgwMTM0NSwxODEuNDMwNTkzIEwxNDIuNjk4MjE2LDEyMi41MjQ4MjggTDE4NS40OTU3NTksODAuODA3NTM0IEwxMjYuMzUxMDA5LDcyLjIxMzI5ODggTDEyNS43NTIyMSw3MSBMNTMuNTU4MDYzOSwxNDMuMTk0MTQ2IFoiIGlkPSJwYXRoLTkiPjwvcGF0aD4KICAgICAgICA8bWFzayBpZD0ibWFzay0xMCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxMzguNDk1NzU5IiBoZWlnaHQ9IjExMC40MzA1OTMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBhdGggZD0iTTUxLjk3Nzc5NSwxNTEuMDA3MDUzIEw1Ni43OTc1NDMyLDEyMi45MDU3NjUgTDE0LDgxLjE4ODQ3MDUgTDczLjE0NDc1MDEsNzIuNTk0MjM1MyBMOTkuNTk1MDg2NSwxOSBMMTI2LjA0NTQyMyw3Mi41OTQyMzUzIEwxMjkuODM5MzI2LDczLjE0NTUyMTcgTDUxLjk3Nzc5NSwxNTEuMDA3MDUzIFoiIGlkPSJwYXRoLTExIj48L3BhdGg+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTIiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTE1LjgzOTMyNiIgaGVpZ2h0PSIxMzIuMDA3MDUzIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cGF0aCBkPSJNMTUzLjgyMDQyMiw0Mi4wMDcxMzg5IEMxNjkuMzIxNDQ2LDU2Ljc3OTc2NDYgMTc5LDc3Ljc0NTQ4MDIgMTc5LDEwMSBDMTc5LDE0NS43MzUwNjUgMTQzLjE4Mjc4LDE4MiA5OSwxODIgQzc1LjY3NTE4OCwxODIgNTQuNjgxODIxNCwxNzEuODkzMTE5IDQwLjA1ODgwOCwxNTUuNzY4NzUzIEwxNTMuODIwNDIyLDQyLjAwNzEzODkgWiIgaWQ9InBhdGgtMTMiPjwvcGF0aD4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxMzguOTQxMTkyIiBoZWlnaHQ9IjEzOS45OTI4NjEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwYXRoIGQ9Ik0xNTcuMDU4ODM3LDQ0LjkyNjAxMTUgQzE0Mi41NDQ2NDQsMzAuMTU4NTA1MiAxMjIuMzQxODY0LDIxIDEwMCwyMSBDNTUuODE3MjIsMjEgMjAsNTYuODE3MjIgMjAsMTAxIEMyMCwxMjMuMzQxODY0IDI5LjE1ODUwNTIsMTQzLjU0NDY0NCA0My45MjYwMTE1LDE1OC4wNTg4MzcgTDE1Ny4wNTg4MzcsNDQuOTI2MDExNSBaIiBpZD0icGF0aC0xNSI+PC9wYXRoPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE2IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjEzNy4wNTg4MzciIGhlaWdodD0iMTM3LjA1ODgzNyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTE1Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTciIHg9IjAiIHk9IjAiIHdpZHRoPSIyMDAiIGhlaWdodD0iMjAwIiByeD0iOCI+PC9yZWN0PgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE4IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTE5IiBjeD0iODkwIiBjeT0iMTQwIiByeD0iODAiIHJ5PSI4MCI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTIwIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE2MCIgaGVpZ2h0PSIxNjAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xOSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTIxIiBwb2ludHM9Ijk5NCAxMjAgMTAzNCAxMjAgMTAzNCAxMDAgMTA3NCAxMzkuNDk3NzY3IDEwMzQgMTgwIDEwMzQgMTYwIDk5NCAxNjAiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0yMiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4MCIgaGVpZ2h0PSI4MCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTIxIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0ib3B0aW9uLWZsYXRtYXAiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE5MTkiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0zIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxNDYwLjAwMDAwMCwgMzguMDAwMDAwKSIgc3Ryb2tlLXdpZHRoPSI4Ij4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0yKSIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJDb21iaW5lZC1TaGFwZSIgc3Ryb2tlPSIjOUI5QjlCIiBtYXNrPSJ1cmwoI21hc2stNCkiIHN0cm9rZS1kYXNoYXJyYXk9IjEwLDUiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iQ29tYmluZWQtU2hhcGUiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTYpIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAtMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTEwMC4wMDAwMDAsIDM5LjAwMDAwMCkiIHN0cm9rZS13aWR0aD0iOCI+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stOCkiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iQ29tYmluZWQtU2hhcGUiIHN0cm9rZT0iIzlCOUI5QiIgbWFzaz0idXJsKCNtYXNrLTEwKSIgc3Ryb2tlLWRhc2hhcnJheT0iMTAsNSIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJDb21iaW5lZC1TaGFwZSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTIpIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xMSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTQiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDI1Ny4wMDAwMDAsIDM4LjAwMDAwMCkiIHN0cm9rZS13aWR0aD0iOCI+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJDb21iaW5lZC1TaGFwZSIgc3Ryb2tlPSIjOUI5QjlCIiBtYXNrPSJ1cmwoI21hc2stMTQpIiBzdHJva2UtZGFzaGFycmF5PSIxMCw1IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJDb21iaW5lZC1TaGFwZSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTYpIiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xNSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTgpIiB4bGluazpocmVmPSIjcGF0aC0xNyI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0yMCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTkiPjwvdXNlPgogICAgICAgICAgICA8dXNlIGlkPSJQYXRoLTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTIyKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjMDAwMDAwIiB4bGluazpocmVmPSIjcGF0aC0yMSI+PC91c2U+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiNGNkE2MjMiIHBvaW50cz0iMTM0MiAxMjAgMTM4MiAxMjAgMTM4MiAxMDAgMTQyMiAxMzkuNDk3NzY3IDEzODIgMTgwIDEzODIgMTYwIDEzNDIgMTYwIj48L3BvbHlnb24+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJPcHRpb25bQV0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjI0Ny4xIiB5PSIzMTQiPk9wdGlvbltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9ImZsYXRNYXAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1Cb2xkLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjQiIGZvbnQtd2VpZ2h0PSJib2xkIiBmaWxsPSIjRjZBNjIzIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI0OTQuMiIgeT0iMTU2Ij5mbGF0TWFwPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iT3B0aW9uW0JdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxNDQ4LjYiIHk9IjMxNCI+T3B0aW9uW0JdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1PcHRpb25bQl0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijg4NS42IiB5PSIzMTQiPkEgPSZndDsgT3B0aW9uW0JdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 8: Type chart: flatMap for Option

The result of the computation is an `Option`, allowing us to call `flatMap` again and so the sequence continues. This results in the fail-fast error handling behaviour that we know and love, where a `None` at any step results in a `None` overall:

```scala
stringDivideBy("6", "2")
// res1: Option[Int] = Some(3)

stringDivideBy("6", "0")
// res2: Option[Int] = None

stringDivideBy("6", "foo")
// res3: Option[Int] = None

stringDivideBy("bar", "2")
// res4: Option[Int] = None
```

Every monad is also a functor (see below for proof), so we can rely on both `flatMap` and `map` to sequence computations that do and don’t introduce a new monad. Plus, if we have both `flatMap` and `map` we can use for comprehensions to clarify the sequencing behaviour:

```scala
def stringDivideBy(aStr: String, bStr: String): Option[Int] =
  for {
    aNum <- parseInt(aStr)
    bNum <- parseInt(bStr)
    ans  <- divide(aNum, bNum)
  } yield ans
```

**Lists**

When we first encounter `flatMap` as budding Scala developers, we tend to think of it as a pattern for iterating over `Lists`. This is reinforced by the syntax of for comprehensions, which look very much like imperative for loops:

```scala
for {
  x <- (1 to 3).toList
  y <- (4 to 5).toList
} yield (x, y)
// res5: List[(Int, Int)] = List((1,4), (1,5), (2,4), (2,5), (3,4), (3,5))
```

However, there is another mental model we can apply that highlights the monadic behaviour of `List`. If we think of `Lists` as sets of intermediate results, `flatMap` becomes a construct that calculates permutations and combinations.

For example, in the for comprehension above there are three possible values of `x` and two possible values of `y`. This means there are six possible values of `(x, y)`. `flatMap` is generating these combinations from our code, which states the sequence of operations:

- get `x`
- get `y`
- create a tuple `(x, y)`

**Futures**

`Future` is a monad that sequences computations without worrying that they are asynchronous:

```scala
import scala.concurrent.Future
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration._

def doSomethingLongRunning: Future[Int] = ???
def doSomethingElseLongRunning: Future[Int] = ???

def doSomethingVeryLongRunning: Future[Int] =
  for {
    result1 <- doSomethingLongRunning
    result2 <- doSomethingElseLongRunning
  } yield result1 + result2
```

Again, we specify the code to run at each step, and `flatMap` takes care of all the horrifying underlying complexities of thread pools and schedulers.

If you’ve made extensive use of `Future`, you’ll know that the code above is running each operation *in sequence*. This becomes clearer if we expand out the for comprehension to show the nested calls to `flatMap`:

```scala
def doSomethingVeryLongRunning: Future[Int] =
  doSomethingLongRunning.flatMap { result1 =>
    doSomethingElseLongRunning.map { result2 =>
      result1 + result2
    }
  }
```

Each `Future` in our sequence is created by a function that receives the result from a previous `Future`. In other words, each step in our computation can only start once the previous step is finished. This is born out by the type chart for `flatMap` in Figure 9, which shows the function parameter of type `A => Future[B]`.

![Figure 9: Type chart: flatMap for Future](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE5MjJweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE5MjIgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MC4zICgzMzgzOSkgLSBodHRwOi8vd3d3LmJvaGVtaWFuY29kaW5nLmNvbS9za2V0Y2ggLS0+CiAgICA8dGl0bGU+ZnV0dXJlLWZsYXRtYXA8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xIiBjeD0iODAiIGN5PSI4MCIgcng9IjgwIiByeT0iODAiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0yIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE2MCIgaGVpZ2h0PSIxNjAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMyIgY3g9Ijg0MCIgY3k9IjE0MyIgcng9IjgwIiByeT0iODAiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay00IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE2MCIgaGVpZ2h0PSIxNjAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNSIgcG9pbnRzPSIxMzUuNTk1MDg2IDE1NyA4Mi42OTQ0MTM4IDE4NC44MTE1MjkgOTIuNzk3NTQzMiAxMjUuOTA1NzY1IDUwIDg0LjE4ODQ3MDUgMTA5LjE0NDc1IDc1LjU5NDIzNTMgMTM1LjU5NTA4NiAyMiAxNjIuMDQ1NDIzIDc1LjU5NDIzNTMgMjIxLjE5MDE3MyA4NC4xODg0NzA1IDE3OC4zOTI2MyAxMjUuOTA1NzY1IDE4OC40OTU3NTkgMTg0LjgxMTUyOSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTYiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTcxLjE5MDE3MyIgaGVpZ2h0PSIxNjIuODExNTI5IiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTciIHBvaW50cz0iODUuNTk1MDg2NSAxMzUgMzIuNjk0NDEzOCAxNjIuODExNTI5IDQyLjc5NzU0MzIgMTAzLjkwNTc2NSA1LjMyOTA3MDUyZS0xNCA2Mi4xODg0NzA1IDU5LjE0NDc1MDEgNTMuNTk0MjM1MyA4NS41OTUwODY1IDAgMTEyLjA0NTQyMyA1My41OTQyMzUzIDE3MS4xOTAxNzMgNjIuMTg4NDcwNSAxMjguMzkyNjMgMTAzLjkwNTc2NSAxMzguNDk1NzU5IDE2Mi44MTE1MjkiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay04IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3MS4xOTAxNzMiIGhlaWdodD0iMTYyLjgxMTUyOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC05IiBwb2ludHM9Ijk1OCAxMjMgOTk4IDEyMyA5OTggMTAzIDEwMzggMTQyLjQ5Nzc2NyA5OTggMTgzIDk5OCAxNjMgOTU4IDE2MyI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTEwIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjgwIiBoZWlnaHQ9IjgwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgPC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImZ1dHVyZS1mbGF0bWFwIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxOTIyIiBoZWlnaHQ9IjM2MCI+PC9yZWN0PgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAtMTIiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDE1Ny4wMDAwMDAsIDI5LjAwMDAwMCkiIHN0cm9rZT0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8cGF0aCBkPSJNMjMzLjMxNTM2MSwxODEuNDY3NzIxIEMyNTUuMDA2MTY5LDE3MC45OTI0NzEgMjY2LDE1NC45NjEyMTQgMjY2LDEzMi44IEMyNjYsMTA2Ljc1MDIzMiAyNTAuODA5NTgzLDg5LjE3MDM1OSAyMjAuOTEwODg5LDc5LjEyODE4OTYgQzIyNC45MDcyODgsNzIuMDc4MTA0MyAyMjcuMTMyOTI0LDY0LjI0NzI1MTUgMjI3LjEzMjkyNCw1NiBDMjI3LjEzMjkyNCwyNS4wNzIwNTQgMTk1LjgzMzQsMCAxNTcuMjIzNDgyLDAgQzEzOC4xNzQyMzMsMCAxMjAuOTA0NDg4LDYuMTAzMDYyODUgMTA4LjI5NTI5OSwxNi4wMDEzNiBDMTAzLjg4Nzg3MiwxNC45NTQ4NzU2IDk5LjI4MTc3MTQsMTQuNCA5NC41NDIxNjg3LDE0LjQgQzYyLjY4MjY1OCwxNC40IDM2Ljg1NTQyMTcsMzkuNDcyMDU0IDM2Ljg1NTQyMTcsNzAuNCBDMzYuODU1NDIxNyw3NC45MDkyMDAyIDM3LjQwNDQyNDgsNzkuMjkzOTIzMSAzOC40NDEwODMxLDgzLjQ5NDYxNDcgQzEzLjY4MDAwOSw5My45NTIzNzMyIDAsMTEwLjE4NDE2NyAwLDEzMi44IEMwLDE2OC4yNDg2MjYgMzMuNjA5MzQ0OSwxODguMDEyODA4IDkwLjgxOTgwMjIsMTk0LjQ0MTU5NCBDMTAzLjc4NzY3OCwyMTIuMDM1Njk2IDEyOS4yOTQwNjEsMjI0IDE1OC42Mzg1NTQsMjI0IEMxOTQuNzQwOTM2LDIyNCAyMjUuMDMzODU3LDIwNS44OTA1MjEgMjMzLjMxNTM2LDE4MS40Njc3MjUgWiIgaWQ9IkNvbWJpbmVkLVNoYXBlIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg1Ny4wMDAwMDAsIDMxLjAwMDAwMCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBtYXNrPSJ1cmwoI21hc2stMikiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stNCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0xMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTA3OS4wMDAwMDAsIDQwLjAwMDAwMCkiIHN0cm9rZT0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8cGF0aCBkPSJNMjMzLjMxNTM2MSwxODEuNDY3NzIxIEMyNTUuMDA2MTY5LDE3MC45OTI0NzEgMjY2LDE1NC45NjEyMTQgMjY2LDEzMi44IEMyNjYsMTA2Ljc1MDIzMiAyNTAuODA5NTgzLDg5LjE3MDM1OSAyMjAuOTEwODg5LDc5LjEyODE4OTYgQzIyNC45MDcyODgsNzIuMDc4MTA0MyAyMjcuMTMyOTI0LDY0LjI0NzI1MTUgMjI3LjEzMjkyNCw1NiBDMjI3LjEzMjkyNCwyNS4wNzIwNTQgMTk1LjgzMzQsMCAxNTcuMjIzNDgyLDAgQzEzOC4xNzQyMzMsMCAxMjAuOTA0NDg4LDYuMTAzMDYyODUgMTA4LjI5NTI5OSwxNi4wMDEzNiBDMTAzLjg4Nzg3MiwxNC45NTQ4NzU2IDk5LjI4MTc3MTQsMTQuNCA5NC41NDIxNjg3LDE0LjQgQzYyLjY4MjY1OCwxNC40IDM2Ljg1NTQyMTcsMzkuNDcyMDU0IDM2Ljg1NTQyMTcsNzAuNCBDMzYuODU1NDIxNyw3NC45MDkyMDAyIDM3LjQwNDQyNDgsNzkuMjkzOTIzMSAzOC40NDEwODMxLDgzLjQ5NDYxNDcgQzEzLjY4MDAwOSw5My45NTIzNzMyIDAsMTEwLjE4NDE2NyAwLDEzMi44IEMwLDE2OC4yNDg2MjYgMzMuNjA5MzQ0OSwxODguMDEyODA4IDkwLjgxOTgwMjIsMTk0LjQ0MTU5NCBDMTAzLjc4NzY3OCwyMTIuMDM1Njk2IDEyOS4yOTQwNjEsMjI0IDE1OC42Mzg1NTQsMjI0IEMxOTQuNzQwOTM2LDIyNCAyMjUuMDMzODU3LDIwNS44OTA1MjEgMjMzLjMxNTM2LDE4MS40Njc3MjUgWiIgaWQ9IkNvbWJpbmVkLVNoYXBlIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMSIgbWFzaz0idXJsKCNtYXNrLTYpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0xNCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTUwMi4wMDAwMDAsIDM4LjAwMDAwMCkiIHN0cm9rZT0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8cGF0aCBkPSJNMjMzLjMxNTM2MSwxODEuNDY3NzIxIEMyNTUuMDA2MTY5LDE3MC45OTI0NzEgMjY2LDE1NC45NjEyMTQgMjY2LDEzMi44IEMyNjYsMTA2Ljc1MDIzMiAyNTAuODA5NTgzLDg5LjE3MDM1OSAyMjAuOTEwODg5LDc5LjEyODE4OTYgQzIyNC45MDcyODgsNzIuMDc4MTA0MyAyMjcuMTMyOTI0LDY0LjI0NzI1MTUgMjI3LjEzMjkyNCw1NiBDMjI3LjEzMjkyNCwyNS4wNzIwNTQgMTk1LjgzMzQsMCAxNTcuMjIzNDgyLDAgQzEzOC4xNzQyMzMsMCAxMjAuOTA0NDg4LDYuMTAzMDYyODUgMTA4LjI5NTI5OSwxNi4wMDEzNiBDMTAzLjg4Nzg3MiwxNC45NTQ4NzU2IDk5LjI4MTc3MTQsMTQuNCA5NC41NDIxNjg3LDE0LjQgQzYyLjY4MjY1OCwxNC40IDM2Ljg1NTQyMTcsMzkuNDcyMDU0IDM2Ljg1NTQyMTcsNzAuNCBDMzYuODU1NDIxNyw3NC45MDkyMDAyIDM3LjQwNDQyNDgsNzkuMjkzOTIzMSAzOC40NDEwODMxLDgzLjQ5NDYxNDcgQzEzLjY4MDAwOSw5My45NTIzNzMyIDAsMTEwLjE4NDE2NyAwLDEzMi44IEMwLDE2OC4yNDg2MjYgMzMuNjA5MzQ0OSwxODguMDEyODA4IDkwLjgxOTgwMjIsMTk0LjQ0MTU5NCBDMTAzLjc4NzY3OCwyMTIuMDM1Njk2IDEyOS4yOTQwNjEsMjI0IDE1OC42Mzg1NTQsMjI0IEMxOTQuNzQwOTM2LDIyNCAyMjUuMDMzODU3LDIwNS44OTA1MjEgMjMzLjMxNTM2LDE4MS40Njc3MjUgWiIgaWQ9IkNvbWJpbmVkLVNoYXBlIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNDguMDAwMDAwLCAyMi4wMDAwMDApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMSIgbWFzaz0idXJsKCNtYXNrLTgpIiB4bGluazpocmVmPSIjcGF0aC03Ij48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dXNlIGlkPSJQYXRoLTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTEwKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjMDAwMDAwIiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIxMzg4IDEyMyAxNDI4IDEyMyAxNDI4IDEwMyAxNDY4IDE0Mi40OTc3NjcgMTQyOCAxODMgMTQyOCAxNjMgMTM4OCAxNjMiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9IkZ1dHVyZVtBXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTg3LjYiIHk9IjMxNyI+RnV0dXJlW0FdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iRnV0dXJlW0JdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxNTExLjYiIHk9IjMxNyI+RnV0dXJlW0JdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GdXR1cmVbQl0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijg3NS42IiB5PSIzMTciPkEgPSZndDsgRnV0dXJlW0JdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iZmxhdE1hcCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjQ1My4yIiB5PSIxNTgiPmZsYXRNYXA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 9: Type chart: flatMap for Future

We *can* run futures in parallel, of course, but that is another story and shall be told another time. Monads are all about sequencing.

### 4.1.1 Definition of a Monad

While we have only talked about `flatMap` above, monadic behaviour is formally captured in two operations:

- `pure`, of type `A => F[A]`;
- `flatMap` [^6], of type `(F[A], A => F[B]) => F[B]`.

`pure` abstracts over constructors, providing a way to create a new monadic context from a plain value. `flatMap` provides the sequencing step we have already discussed, extracting the value from a context and generating the next context in the sequence. Here is a simplified version of the `Monad` type class in Cats:

```scala
import scala.language.higherKinds

trait Monad[F[_]] {
  def pure[A](value: A): F[A]

  def flatMap[A, B](value: F[A])(func: A => F[B]): F[B]
}
```

*Monad Laws*

`pure` and `flatMap` must obey a set of laws that allow us to sequence operations freely without unintended glitches and side-effects:

*Left identity*: calling `pure` and transforming the result with `func` is the same as calling `func`:

```scala
pure(a).flatMap(func) == func(a)
```

*Right identity*: passing `pure` to `flatMap` is the same as doing nothing:

```scala
m.flatMap(pure) == m
```

*Associativity*: `flatMapping` over two functions `f` and `g` is the same as `flatMapping` over `f` and then `flatMapping` over `g`:

```scala
m.flatMap(f).flatMap(g) == m.flatMap(x => f(x).flatMap(g))
```

### 4.1.2 Exercise: Getting Func-y

Every monad is also a functor. We can define `map` in the same way for every monad using the existing methods, `flatMap` and `pure`:

```scala
import scala.language.higherKinds

trait Monad[F[_]] {
  def pure[A](a: A): F[A]

  def flatMap[A, B](value: F[A])(func: A => F[B]): F[B]

  def map[A, B](value: F[A])(func: A => B): F[B] =
    ???
}
```

Try defining `map` yourself now.

At first glance this seems tricky, but if we follow the types we’ll see there’s only one solution. We are passed a `value` of type `F[A]`. Given the tools available there’s only one thing we can do: call `flatMap`:

```scala
trait Monad[F[_]] {
  def pure[A](value: A): F[A]

  def flatMap[A, B](value: F[A])(func: A => F[B]): F[B]

  def map[A, B](value: F[A])(func: A => B): F[B] =
    flatMap(value)(a => ???)
}
```

We need a function of type `A => F[B]` as the second parameter. We have two function building blocks available: the `func` parameter of type `A => B` and the `pure` function of type `A => F[A]`. Combining these gives us our result:

```scala
trait Monad[F[_]] {
  def pure[A](value: A): F[A]

  def flatMap[A, B](value: F[A])(func: A => F[B]): F[B]

  def map[A, B](value: F[A])(func: A => B): F[B] =
    flatMap(value)(a => pure(func(a)))
}
```

## 4.2 Monads in Cats

It’s time to give monads our standard Cats treatment. As usual we’ll look at the type class, instances, and syntax.

### 4.2.1 The Monad Type Class

The monad type class is [`cats.Monad`](http://typelevel.org/cats/api/cats/Monad.html). `Monad` extends two other type classes: `FlatMap`, which provides the `flatMap` method, and `Applicative`, which provides `pure`. `Applicative` also extends `Functor`, which gives every `Monad` a `map` method as we saw in the exercise above. We’ll discuss `Applicatives` in Chapter 6.

Here are some examples using `pure` and `flatMap`, and `map` directly:

```scala
import cats.Monad
import cats.instances.option._ // for Monad
import cats.instances.list._   // for Monad

val opt1 = Monad[Option].pure(3)
// opt1: Option[Int] = Some(3)

val opt2 = Monad[Option].flatMap(opt1)(a => Some(a + 2))
// opt2: Option[Int] = Some(5)

val opt3 = Monad[Option].map(opt2)(a => 100 * a)
// opt3: Option[Int] = Some(500)

val list1 = Monad[List].pure(3)
// list1: List[Int] = List(3)

val list2 = Monad[List].
  flatMap(List(1, 2, 3))(a => List(a, a*10))
// list2: List[Int] = List(1, 10, 2, 20, 3, 30)

val list3 = Monad[List].map(list2)(a => a + 123)
// list3: List[Int] = List(124, 133, 125, 143, 126, 153)
```

`Monad` provides many other methods, including all of the methods from `Functor`. See the [scaladoc](http://typelevel.org/cats/api/cats/Monad.html) for more information.

### 4.2.2 Default Instances

Cats provides instances for all the monads in the standard library (`Option`, `List`, `Vector` and so on) via [`cats.instances`](http://typelevel.org/cats/api/cats/instances/):

```scala
import cats.instances.option._ // for Monad

Monad[Option].flatMap(Option(1))(a => Option(a*2))
// res0: Option[Int] = Some(2)

import cats.instances.list._ // for Monad

Monad[List].flatMap(List(1, 2, 3))(a => List(a, a*10))
// res1: List[Int] = List(1, 10, 2, 20, 3, 30)

import cats.instances.vector._ // for Monad

Monad[Vector].flatMap(Vector(1, 2, 3))(a => Vector(a, a*10))
// res2: Vector[Int] = Vector(1, 10, 2, 20, 3, 30)
```

Cats also provides a `Monad` for `Future`. Unlike the methods on the `Future` class itself, the `pure` and `flatMap` methods on the monad can’t accept implicit `ExecutionContext` parameters (because the parameters aren’t part of the definitions in the `Monad` trait). To work around this, Cats requires us to have an `ExecutionContext` in scope when we summon a `Monad` for `Future`:

```scala
import cats.instances.future._ // for Monad
import scala.concurrent._
import scala.concurrent.duration._

val fm = Monad[Future]
// <console>:37: error: could not find implicit value for parameter instance: cats.Monad[scala.concurrent.Future]
//        val fm = Monad[Future]
//                      ^
```

Bringing the `ExecutionContext` into scope fixes the implicit resolution required to summon the instance:

```scala
import scala.concurrent.ExecutionContext.Implicits.global

val fm = Monad[Future]
// fm: cats.Monad[scala.concurrent.Future] = cats.instances.FutureInstances$$anon$1@53c37657
```

The `Monad` instance uses the captured `ExecutionContext` for subsequent calls to `pure` and `flatMap`:

```scala
val future = fm.flatMap(fm.pure(1))(x => fm.pure(x + 2))

Await.result(future, 1.second)
// res3: Int = 3
```

In addition to the above, Cats provides a host of new monads that we don’t have in the standard library. We’ll familiarise ourselves with some of these in a moment.

### 4.2.3 Monad Syntax

The syntax for monads comes from three places:

- [`cats.syntax.flatMap`](http://typelevel.org/cats/api/cats/syntax/package$$flatMap$) provides syntax for `flatMap`;
- [`cats.syntax.functor`](http://typelevel.org/cats/api/cats/syntax/package$$functor$) provides syntax for `map`;
- [`cats.syntax.applicative`](http://typelevel.org/cats/api/cats/syntax/package$$applicative$) provides syntax for `pure`.

In practice it’s often easier to import everything in one go from [`cats.implicits`](http://typelevel.org/cats/api/cats/implicits$.html). However, we’ll use the individual imports here for clarity.

We can use `pure` to construct instances of a monad. We’ll often need to specify the type parameter to disambiguate the particular instance we want.

```scala
import cats.instances.option._   // for Monad
import cats.instances.list._     // for Monad
import cats.syntax.applicative._ // for pure

1.pure[Option]
// res4: Option[Int] = Some(1)

1.pure[List]
// res5: List[Int] = List(1)
```

It’s difficult to demonstrate the `flatMap` and `map` methods directly on Scala monads like `Option` and `List`, because they define their own explicit versions of those methods. Instead we’ll write a generic function that performs a calculation on parameters that come wrapped in a monad of the user’s choice:

```scala
import cats.Monad
import cats.syntax.functor._ // for map
import cats.syntax.flatMap._ // for flatMap
import scala.language.higherKinds

def sumSquare[F[_]: Monad](a: F[Int], b: F[Int]): F[Int] =
  a.flatMap(x => b.map(y => x*x + y*y))

import cats.instances.option._ // for Monad
import cats.instances.list._   // for Monad

sumSquare(Option(3), Option(4))
// res8: Option[Int] = Some(25)

sumSquare(List(1, 2, 3), List(4, 5))
// res9: List[Int] = List(17, 26, 20, 29, 25, 34)
```

We can rewrite this code using for comprehensions. The compiler will “do the right thing” by rewriting our comprehension in terms of `flatMap` and `map` and inserting the correct implicit conversions to use our `Monad`:

```scala
def sumSquare[F[_]: Monad](a: F[Int], b: F[Int]): F[Int] =
  for {
    x <- a
    y <- b
  } yield x*x + y*y

sumSquare(Option(3), Option(4))
// res10: Option[Int] = Some(25)

sumSquare(List(1, 2, 3), List(4, 5))
// res11: List[Int] = List(17, 26, 20, 29, 25, 34)
```

That’s more or less everything we need to know about the generalities of monads in Cats. Now let’s take a look at some useful monad instances that we haven’t seen in the Scala standard library.

## 4.3 The Identity Monad

In the previous section we demonstrated Cats’ `flatMap` and `map` syntax by writing a method that abstracted over different monads:

```scala
import scala.language.higherKinds
import cats.Monad
import cats.syntax.functor._ // for map
import cats.syntax.flatMap._ // for flatMap

def sumSquare[F[_]: Monad](a: F[Int], b: F[Int]): F[Int] =
  for {
    x <- a
    y <- b
  } yield x*x + y*y
```

This method works well on `Options` and `Lists` but we can’t call it passing in plain values:

```scala
sumSquare(3, 4)
// <console>:22: error: no type parameters for method sumSquare: (a: F[Int], b: F[Int])(implicit evidence$1: cats.Monad[F])F[Int] exist so that it can be applied to arguments (Int, Int)
//  --- because ---
// argument expression's type is not compatible with formal parameter type;
//  found   : Int
//  required: ?F[Int]
//        sumSquare(3, 4)
//        ^
// <console>:22: error: type mismatch;
//  found   : Int(3)
//  required: F[Int]
//        sumSquare(3, 4)
//                  ^
// <console>:22: error: type mismatch;
//  found   : Int(4)
//  required: F[Int]
//        sumSquare(3, 4)
//                     ^
```

It would be incredibly useful if we could use `sumSquare` with parameters that were either in a monad or not in a monad at all. This would allow us to abstract over monadic and non-monadic code. Fortunately, Cats provides the `Id` type to bridge the gap:

```scala
import cats.Id

sumSquare(3 : Id[Int], 4 : Id[Int])
// res2: cats.Id[Int] = 25
```

`Id` allows us to call our monadic method using plain values. However, the exact semantics are difficult to understand. We cast the parameters to `sumSquare` as `Id[Int]` and received an `Id[Int]` back as a result!

What’s going on? Here is the definition of `Id` to explain:

```scala
package cats

type Id[A] = A
```

`Id` is actually a type alias that turns an atomic type into a single-parameter type constructor. We can cast any value of any type to a corresponding `Id`:

```scala
"Dave" : Id[String]
// res3: cats.Id[String] = Dave

123 : Id[Int]
// res4: cats.Id[Int] = 123

List(1, 2, 3) : Id[List[Int]]
// res5: cats.Id[List[Int]] = List(1, 2, 3)
```

Cats provides instances of various type classes for `Id`, including `Functor` and `Monad`. These let us call `map`, `flatMap`, and `pure` passing in plain values:

```scala
val a = Monad[Id].pure(3)
// a: cats.Id[Int] = 3

val b = Monad[Id].flatMap(a)(_ + 1)
// b: cats.Id[Int] = 4

import cats.syntax.functor._ // for map
import cats.syntax.flatMap._ // for flatMap

for {
  x <- a
  y <- b
} yield x + y
// res6: cats.Id[Int] = 7
```

The ability to abstract over monadic and non-monadic code is extremely powerful. For example, we can run code asynchronously in production using `Future` and synchronously in test using `Id`. We’ll see this in our first case study in Chapter 8.

### 4.3.1 Exercise: Monadic Secret Identities

Implement `pure`, `map`, and `flatMap` for `Id`! What interesting discoveries do you uncover about the implementation?

Let’s start by defining the method signatures:

```scala
import cats.Id

def pure[A](value: A): Id[A] =
  ???

def map[A, B](initial: Id[A])(func: A => B): Id[B] =
  ???

def flatMap[A, B](initial: Id[A])(func: A => Id[B]): Id[B] =
  ???
```

Now let’s look at each method in turn. The `pure` operation creates an `Id[A]` from an `A`. But `A` and `Id[A]` are the same type! All we have to do is return the initial value:

```scala
def pure[A](value: A): Id[A] =
  value

pure(123)
// res10: cats.Id[Int] = 123
```

The `map` method takes a parameter of type `Id[A]`, applies a function of type `A => B`, and returns an `Id[B]`. But `Id[A]` is simply `A` and `Id[B]` is simply `B`! All we have to do is call the function—no packing or unpacking required:

```scala
def map[A, B](initial: Id[A])(func: A => B): Id[B] =
  func(initial)

map(123)(_ * 2)
// res11: cats.Id[Int] = 246
```

The final punch line is that, once we strip away the `Id` type constructors, `flatMap` and `map` are actually identical:

```scala
def flatMap[A, B](initial: Id[A])(func: A => Id[B]): Id[B] =
  func(initial)
// flatMap: [A, B](initial: cats.Id[A])(func: A => cats.Id[B])cats.Id[B]

flatMap(123)(_ * 2)
// res12: cats.Id[Int] = 246
```

This ties in with our understanding of functors and monads as sequencing type classes. Each type class allows us to sequence operations ignoring some kind of complication. In the case of `Id` there is no complication, making `map` and `flatMap` the same thing.

Notice that we haven’t had to write type annotations in the method bodies above. The compiler is able to interpret values of type `A` as `Id[A]` and vice versa by the context in which they are used.

The only restriction we’ve seen to this is that Scala cannot unify types and type constructors when searching for implicits. Hence our need to re-type `Int` as `Id[Int]` in the call to `sumSquare` at the opening of this section:

```scala
sumSquare(3 : Id[Int], 4 : Id[Int])
```

## 4.4 Either

Let’s look at another useful monad: the `Either` type from the Scala standard library. In Scala 2.11 and earlier, many people didn’t consider `Either` a monad because it didn’t have `map` and `flatMap` methods. In Scala 2.12, however, `Either` became *right biased*.

### 4.4.1 Left and Right Bias

In Scala 2.11, `Either` had no default `map` or `flatMap` method. This made the Scala 2.11 version of `Either` inconvenient to use in for comprehensions. We had to insert calls to `.right` in every generator clause:

```scala
val either1: Either[String, Int] = Right(10)
val either2: Either[String, Int] = Right(32)

for {
  a <- either1.right
  b <- either2.right
} yield a + b
// res0: scala.util.Either[String,Int] = Right(42)
```

In Scala 2.12, `Either` was redesigned. The modern `Either` makes the decision that the right side represents the success case and thus supports `map` and `flatMap` directly. This makes for comprehensions much more pleasant:

```scala
for {
  a <- either1
  b <- either2
} yield a + b
// res1: scala.util.Either[String,Int] = Right(42)
```

Cats back-ports this behaviour to Scala 2.11 via the `cats.syntax.either` import, allowing us to use right-biased `Either` in all supported versions of Scala. In Scala 2.12+ we can either omit this import or leave it in place without breaking anything:

```scala
import cats.syntax.either._ // for map and flatMap

for {
  a <- either1
  b <- either2
} yield a + b
```

### 4.4.2 Creating Instances

In addition to creating instances of `Left` and `Right` directly, we can also import the `asLeft` and `asRight` extension methods from [`cats.syntax.either`](http://typelevel.org/cats/api/cats/syntax/package$$either$):

```scala
import cats.syntax.either._ // for asRight

val a = 3.asRight[String]
// a: Either[String,Int] = Right(3)

val b = 4.asRight[String]
// b: Either[String,Int] = Right(4)

for {
  x <- a
  y <- b
} yield x*x + y*y
// res4: scala.util.Either[String,Int] = Right(25)
```

These “smart constructors” have advantages over `Left.apply` and `Right.apply` because they return results of type `Either` instead of `Left` and `Right`. This helps avoid type inference bugs caused by over-narrowing, like the bug in the example below:

```scala
def countPositive(nums: List[Int]) =
  nums.foldLeft(Right(0)) { (accumulator, num) =>
    if(num > 0) {
      accumulator.map(_ + 1)
    } else {
      Left("Negative. Stopping!")
    }
  }
// <console>:21: error: type mismatch;
//  found   : scala.util.Either[Nothing,Int]
//  required: scala.util.Right[Nothing,Int]
//              accumulator.map(_ + 1)
//                             ^
// <console>:23: error: type mismatch;
//  found   : scala.util.Left[String,Nothing]
//  required: scala.util.Right[Nothing,Int]
//              Left("Negative. Stopping!")
//                  ^
```

This code fails to compile for two reasons:

1. the compiler infers the type of the accumulator as `Right` instead of `Either`;
2. we didn’t specify type parameters for `Right.apply` so the compiler infers the left parameter as `Nothing`.

Switching to `asRight` avoids both of these problems. `asRight` has a return type of `Either`, and allows us to completely specify the type with only one type parameter:

```scala
def countPositive(nums: List[Int]) =
  nums.foldLeft(0.asRight[String]) { (accumulator, num) =>
    if(num > 0) {
      accumulator.map(_ + 1)
    } else {
      Left("Negative. Stopping!")
    }
  }

countPositive(List(1, 2, 3))
// res5: Either[String,Int] = Right(3)

countPositive(List(1, -2, 3))
// res6: Either[String,Int] = Left(Negative. Stopping!)
```

`cats.syntax.either` adds some useful extension methods to the `Either` companion object. The `catchOnly` and `catchNonFatal` methods are great for capturing `Exceptions` as instances of `Either`:

```scala
Either.catchOnly[NumberFormatException]("foo".toInt)
// res7: Either[NumberFormatException,Int] = Left(java.lang.NumberFormatException: For input string: "foo")

Either.catchNonFatal(sys.error("Badness"))
// res8: Either[Throwable,Nothing] = Left(java.lang.RuntimeException: Badness)
```

There are also methods for creating an `Either` from other data types:

```scala
Either.fromTry(scala.util.Try("foo".toInt))
// res9: Either[Throwable,Int] = Left(java.lang.NumberFormatException: For input string: "foo")

Either.fromOption[String, Int](None, "Badness")
// res10: Either[String,Int] = Left(Badness)
```

### 4.4.3 Transforming Eithers

`cats.syntax.either` also adds some useful methods for instances of `Either`. We can use `orElse` and `getOrElse` to extract values from the right side or return a default:

```scala
import cats.syntax.either._

"Error".asLeft[Int].getOrElse(0)
// res11: Int = 0

"Error".asLeft[Int].orElse(2.asRight[String])
// res12: Either[String,Int] = Right(2)
```

The `ensure` method allows us to check whether the right-hand value satisfies a predicate:

```scala
-1.asRight[String].ensure("Must be non-negative!")(_ > 0)
// res13: Either[String,Int] = Left(Must be non-negative!)
```

The `recover` and `recoverWith` methods provide similar error handling to their namesakes on `Future`:

```scala
"error".asLeft[Int].recover {
  case str: String => -1
}
// res14: Either[String,Int] = Right(-1)

"error".asLeft[Int].recoverWith {
  case str: String => Right(-1)
}
// res15: Either[String,Int] = Right(-1)
```

There are `leftMap` and `bimap` methods to complement `map`:

```scala
"foo".asLeft[Int].leftMap(_.reverse)
// res16: Either[String,Int] = Left(oof)

6.asRight[String].bimap(_.reverse, _ * 7)
// res17: Either[String,Int] = Right(42)

"bar".asLeft[Int].bimap(_.reverse, _ * 7)
// res18: Either[String,Int] = Left(rab)
```

The `swap` method lets us exchange left for right:

```scala
123.asRight[String]
// res19: Either[String,Int] = Right(123)

123.asRight[String].swap
// res20: scala.util.Either[Int,String] = Left(123)
```

Finally, Cats adds a host of conversion methods: `toOption`, `toList`, `toTry`, `toValidated`, and so on.

`Either` is typically used to implement fail-fast error handling. We sequence computations using `flatMap` as usual. If one computation fails, the remaining computations are not run:

```scala
for {
  a <- 1.asRight[String]
  b <- 0.asRight[String]
  c <- if(b == 0) "DIV0".asLeft[Int]
       else (a / b).asRight[String]
} yield c * 100
// res21: scala.util.Either[String,Int] = Left(DIV0)
```

When using `Either` for error handling, we need to determine what type we want to use to represent errors. We could use `Throwable` for this:

```scala
type Result[A] = Either[Throwable, A]
```

This gives us similar semantics to `scala.util.Try`. The problem, however, is that `Throwable` is an extremely broad type. We have (almost) no idea about what type of error occurred.

Another approach is to define an algebraic data type to represent errors that may occur in our program:

```scala
sealed trait LoginError extends Product with Serializable

final case class UserNotFound(username: String)
  extends LoginError

final case class PasswordIncorrect(username: String)
  extends LoginError

case object UnexpectedError extends LoginError

case class User(username: String, password: String)

type LoginResult = Either[LoginError, User]
```

This approach solves the problems we saw with `Throwable`. It gives us a fixed set of expected error types and a catch-all for anything else that we didn’t expect. We also get the safety of exhaustivity checking on any pattern matching we do:

```scala
// Choose error-handling behaviour based on type:
def handleError(error: LoginError): Unit =
  error match {
    case UserNotFound(u) =>
      println(s"User not found: $u")

    case PasswordIncorrect(u) =>
      println(s"Password incorrect: $u")

    case UnexpectedError =>
      println(s"Unexpected error")
  }

val result1: LoginResult = User("dave", "passw0rd").asRight
// result1: LoginResult = Right(User(dave,passw0rd))

val result2: LoginResult = UserNotFound("dave").asLeft
// result2: LoginResult = Left(UserNotFound(dave))

result1.fold(handleError, println)
// User(dave,passw0rd)

result2.fold(handleError, println)
// User not found: dave
```

### 4.4.5 Exercise: What is Best?

Is the error handling strategy in the previous examples well suited for all purposes? What other features might we want from error handling?

This is an open question. It’s also kind of a trick question—the answer depends on the semantics we’re looking for. Some points to ponder:

- Error recovery is important when processing large jobs. We don’t want to run a job for a day and then find it failed on the last element.
- Error reporting is equally important. We need to know what went wrong, not just that something went wrong.
- In a number of cases, we want to collect all the errors, not just the first one we encountered. A typical example is validating a web form. It’s a far better experience to report all errors to the user when they submit a form than to report them one at a time.

Cats provides an additional type class called `MonadError` that abstracts over `Either` -like data types that are used for error handling. `MonadError` provides extra operations for raising and handling errors.

*This Section is Optional!*

You won’t need to use `MonadError` unless you need to abstract over error handling monads. For example, you can use `MonadError` to abstract over `Future` and `Try`, or over `Either` and `EitherT` (which we will meet in Chapter 5).

If you don’t need this kind of abstraction right now, feel free to skip onwards to Section 4.6.

Here is a simplified version of the definition of `MonadError`:

```scala
package cats

trait MonadError[F[_], E] extends Monad[F] {
  // Lift an error into the \`F\` context:
  def raiseError[A](e: E): F[A]

  // Handle an error, potentially recovering from it:
  def handleError[A](fa: F[A])(f: E => A): F[A]

  // Test an instance of \`F\`,
  // failing if the predicate is not satisfied:
  def ensure[A](fa: F[A])(e: E)(f: A => Boolean): F[A]
}
```

`MonadError` is defined in terms of two type parameters:

- `F` is the type of the monad;
- `E` is the type of error contained within `F`.

To demonstrate how these parameters fit together, here’s an example where we instantiate the type class for `Either`:

```scala
import cats.MonadError
import cats.instances.either._ // for MonadError

type ErrorOr[A] = Either[String, A]

val monadError = MonadError[ErrorOr, String]
```

*ApplicativeError*

In reality, `MonadError` extends another type class called `ApplicativeError`. However, we won’t encounter `Applicatives` until Chapter 6. The semantics are the same for each type class so we can ignore this detail for now.

The two most important methods of `MonadError` are `raiseError` and `handleError`. `raiseError` is like the `pure` method for `Monad` except that it creates an instance representing a failure:

```scala
val success = monadError.pure(42)
// success: ErrorOr[Int] = Right(42)

val failure = monadError.raiseError("Badness")
// failure: ErrorOr[Nothing] = Left(Badness)
```

`handleError` is the complement of `raiseError`. It allows us to consume an error and (possibly) turn it into a success, similar to the `recover` method of `Future`:

```scala
monadError.handleError(failure) {
  case "Badness" =>
    monadError.pure("It's ok")

  case other =>
    monadError.raiseError("It's not ok")
}
// res2: ErrorOr[ErrorOr[String]] = Right(Right(It's ok))
```

There is also a third useful method called `ensure` that implements `filter` -like behaviour. We test the value of a successful monad with a predicate and specify an error to raise if the predicate returns `false`:

```scala
import cats.syntax.either._ // for asRight

monadError.ensure(success)("Number too low!")(_ > 1000)
// res3: ErrorOr[Int] = Left(Number too low!)
```

Cats provides syntax for `raiseError` and `handleError` via [`cats.syntax.applicativeError`](http://typelevel.org/cats/api/cats/syntax/package$$applicativeError$) and `ensure` via [`cats.syntax.monadError`](http://typelevel.org/cats/api/cats/syntax/package$$monadError$):

```scala
import cats.syntax.applicative._      // for pure
import cats.syntax.applicativeError._ // for raiseError etc
import cats.syntax.monadError._       // for ensure

val success = 42.pure[ErrorOr]
// success: ErrorOr[Int] = Right(42)

val failure = "Badness".raiseError[ErrorOr, Int]
// failure: ErrorOr[Int] = Left(Badness)

success.ensure("Number to low!")(_ > 1000)
// res4: Either[String,Int] = Left(Number to low!)
```

There are other useful variants of these methods. See the source of [`cats.MonadError`](http://typelevel.org/cats/api/cats/MonadError.html) and [`cats.ApplicativeError`](http://typelevel.org/cats/api/cats/ApplicativeError.html) for more information.

### 4.5.3 Instances of MonadError

Cats provides instances of `MonadError` for numerous data types including `Either`, `Future`, and `Try`. The instance for `Either` is customisable to any error type, whereas the instances for `Future` and `Try` always represent errors as `Throwables`:

```scala
import scala.util.Try
import cats.instances.try_._ // for MonadError

val exn: Throwable =
  new RuntimeException("It's all gone wrong")

exn.raiseError[Try, Int]
// res6: scala.util.Try[Int] = Failure(java.lang.RuntimeException: It's all gone wrong)
```

### 4.5.4 Exercise: Abstracting

## 4.6 The Eval Monad

[`cats.Eval`](http://typelevel.org/cats/api/cats/Eval.html) is a monad that allows us to abstract over different *models of evaluation*. We typically hear of two such models: *eager* and *lazy*. `Eval` throws in a further distinction of whether or not a result is *memoized*.

### 4.6.1 Eager, Lazy, Memoized, Oh My!

What do these terms mean?

*Eager* computations happen immediately whereas *lazy* computations happen on access. *Memoized* computations are run once on first access, after which the results are cached.

For example, Scala `vals` are eager and memoized. We can see this using a computation with a visible side-effect. In the following example, the code to compute the value of `x` happens at the definition site rather than on access (eager). Accessing `x` recalls the stored value without re-running the code (memoized).

```scala
val x = {
  println("Computing X")
  math.random
}
// Computing X
// x: Double = 0.013533499657218728

x // first access
// res0: Double = 0.013533499657218728

x // second access
// res1: Double = 0.013533499657218728
```

By contrast, `defs` are lazy and not memoized. The code to compute `y` below is not run until we access it (lazy), and is re-run on every access (not memoized):

```scala
def y = {
  println("Computing Y")
  math.random
}
// y: Double

y // first access
// Computing Y
// res2: Double = 0.5548281126990907

y // second access
// Computing Y
// res3: Double = 0.7681777032036599
```

Last but not least, `lazy vals` are lazy and memoized. The code to compute `z` below is not run until we access it for the first time (lazy). The result is then cached and re-used on subsequent accesses (memoized):

```scala
lazy val z = {
  println("Computing Z")
  math.random
}
// z: Double = <lazy>

z // first access
// Computing Z
// res4: Double = 0.45707125364871903

z // second access
// res5: Double = 0.45707125364871903
```

### 4.6.2 Eval’s Models of Evaluation

`Eval` has three subtypes: `Now`, `Later`, and `Always`. We construct these with three constructor methods, which create instances of the three classes and return them typed as `Eval`:

```scala
import cats.Eval

val now = Eval.now(math.random + 1000)
// now: cats.Eval[Double] = Now(1000.337992547842)

val later = Eval.later(math.random + 2000)
// later: cats.Eval[Double] = cats.Later@37f34fd2

val always = Eval.always(math.random + 3000)
// always: cats.Eval[Double] = cats.Always@486516b
```

We can extract the result of an `Eval` using its `value` method:

```scala
now.value
// res6: Double = 1000.337992547842

later.value
// res7: Double = 2000.863079768816

always.value
// res8: Double = 3000.710688646907
```

Each type of `Eval` calculates its result using one of the evaluation models defined above. `Eval.now` captures a value *right now*. Its semantics are similar to a `val` —eager and memoized:

```scala
val x = Eval.now {
  println("Computing X")
  math.random
}
// Computing X
// x: cats.Eval[Double] = Now(0.5415551857150346)

x.value // first access
// res9: Double = 0.5415551857150346

x.value // second access
// res10: Double = 0.5415551857150346
```

`Eval.always` captures a lazy computation, similar to a `def`:

```scala
val y = Eval.always {
  println("Computing Y")
  math.random
}
// y: cats.Eval[Double] = cats.Always@3289cc05

y.value // first access
// Computing Y
// res11: Double = 0.06355685569536818

y.value // second access
// Computing Y
// res12: Double = 0.27425753581857903
```

Finally, `Eval.later` captures a lazy, memoized computation, similar to a `lazy val`:

```scala
val z = Eval.later {
  println("Computing Z")
  math.random
}
// z: cats.Eval[Double] = cats.Later@7a533449

z.value // first access
// Computing Z
// res13: Double = 0.3819703252438429

z.value // second access
// res14: Double = 0.3819703252438429
```

The three behaviours are summarized below:

| `val` | `Now` | eager, memoized |
| --- | --- | --- |
| `lazy val` | `Later` | lazy, memoized |
| `def` | `Always` | lazy, not memoized |

### 4.6.3 Eval as a Monad

Like all monads, `Eval's` `map` and `flatMap` methods add computations to a chain. In this case, however, the chain is stored explicitly as a list of functions. The functions aren’t run until we call `Eval's` `value` method to request a result:

```scala
val greeting = Eval.
  always { println("Step 1"); "Hello" }.
  map { str => println("Step 2"); s"$str world" }
// greeting: cats.Eval[String] = cats.Eval$$anon$8@79ddd73b

greeting.value
// Step 1
// Step 2
// res15: String = Hello world
```

Note that, while the semantics of the originating `Eval` instances are maintained, mapping functions are always called lazily on demand (`def` semantics):

```scala
val ans = for {
  a <- Eval.now { println("Calculating A"); 40 }
  b <- Eval.always { println("Calculating B"); 2 }
} yield {
  println("Adding A and B")
  a + b
}
// Calculating A
// ans: cats.Eval[Int] = cats.Eval$$anon$8@12da1eee

ans.value // first access
// Calculating B
// Adding A and B
// res16: Int = 42

ans.value // second access
// Calculating B
// Adding A and B
// res17: Int = 42
```

`Eval` has a `memoize` method that allows us to memoize a chain of computations. The result of the chain up to the call to `memoize` is cached, whereas calculations after the call retain their original semantics:

```scala
val saying = Eval.
  always { println("Step 1"); "The cat" }.
  map { str => println("Step 2"); s"$str sat on" }.
  memoize.
  map { str => println("Step 3"); s"$str the mat" }
// saying: cats.Eval[String] = cats.Eval$$anon$8@159a20cc

saying.value // first access
// Step 1
// Step 2
// Step 3
// res18: String = The cat sat on the mat

saying.value // second access
// Step 3
// res19: String = The cat sat on the mat
```

### 4.6.4 Trampolining and Eval.defer

One useful property of `Eval` is that its `map` and `flatMap` methods are *trampolined*. This means we can nest calls to `map` and `flatMap` arbitrarily without consuming stack frames. We call this property *“stack safety”*.

For example, consider this function for calculating factorials:

```scala
def factorial(n: BigInt): BigInt =
  if(n == 1) n else n * factorial(n - 1)
```

It is relatively easy to make this method stack overflow:

```scala
factorial(50000)
// java.lang.StackOverflowError
//   ...
```

We can rewrite the method using `Eval` to make it stack safe:

```scala
def factorial(n: BigInt): Eval[BigInt] =
  if(n == 1) {
    Eval.now(n)
  } else {
    factorial(n - 1).map(_ * n)
  }

factorial(50000).value
// java.lang.StackOverflowError
//   ...
```

Oops! That didn’t work—our stack still blew up! This is because we’re still making all the recursive calls to `factorial` before we start working with `Eval's` `map` method. We can work around this using `Eval.defer`, which takes an existing instance of `Eval` and defers its evaluation. The `defer` method is trampolined like `map` and `flatMap`, so we can use it as a quick way to make an existing operation stack safe:

```scala
def factorial(n: BigInt): Eval[BigInt] =
  if(n == 1) {
    Eval.now(n)
  } else {
    Eval.defer(factorial(n - 1).map(_ * n))
  }

factorial(50000).value
// res20: BigInt = 3347320509597144836915476094071486477912773223810454807730100321990168022144365641697381231071916930879848043819020829989361638474306669374263057284536378403832575628212335998726824407823597235604085385444137338375356856553637116832740516607615516592140615607546129420179056747966549862924222002254155351071815980161547645181061667497021799653747497254113933819163882350063030764425687485727139465108190987490964348626858922980787003103100896286115455397991161294065232739697149721103126114286073379350968783735581183060955172890660383359253285163596173088527981195739949529945030635444247849264102899006955963488352990055767655092917547592078804480762256241516513045904631806851740676636001232955645406572422517547342818312102919571559378742364111719451383859303800641313297631250...
```

`Eval` is a useful tool to enforce stack safety when working on very large computations and data structures. However, we must bear in mind that trampolining is not free. It avoids consuming stack by creating a chain of function objects on the heap. There are still limits on how deeply we can nest computations, but they are bounded by the size of the heap rather than the stack.

### 4.6.5 Exercise: Safer Folding using Eval

The naive implementation of `foldRight` below is not stack safe. Make it so using `Eval`:

```scala
def foldRight[A, B](as: List[A], acc: B)(fn: (A, B) => B): B =
  as match {
    case head :: tail =>
      fn(head, foldRight(tail, acc)(fn))
    case Nil =>
      acc
  }
```

The easiest way to fix this is to introduce a helper method called `foldRightEval`. This is essentially our original method with every occurrence of `B` replaced with `Eval[B]`, and a call to `Eval.defer` to protect the recursive call:

```scala
import cats.Eval

def foldRightEval[A, B](as: List[A], acc: Eval[B])
    (fn: (A, Eval[B]) => Eval[B]): Eval[B] =
  as match {
    case head :: tail =>
      Eval.defer(fn(head, foldRightEval(tail, acc)(fn)))
    case Nil =>
      acc
  }
```

We can redefine `foldRight` simply in terms of `foldRightEval` and the resulting method is stack safe:

```scala
def foldRight[A, B](as: List[A], acc: B)(fn: (A, B) => B): B =
  foldRightEval(as, Eval.now(acc)) { (a, b) =>
    b.map(fn(a, _))
  }.value

foldRight((1 to 100000).toList, 0L)(_ + _)
// res22: Long = 5000050000
```

## 4.7 The Writer Monad

[`cats.data.Writer`](http://typelevel.org/cats/api/cats/data/#Writer%5BS,A%5D=cats.data.WriterT%5Bcats.Eval,S,A%5D) is a monad that lets us carry a log along with a computation. We can use it to record messages, errors, or additional data about a computation, and extract the log alongside the final result.

One common use for `Writers` is recording sequences of steps in multi-threaded computations where standard imperative logging techniques can result in interleaved messages from different contexts. With `Writer` the log for the computation is tied to the result, so we can run concurrent computations without mixing logs.

*Cats Data Types*

`Writer` is the first data type we’ve seen from the [`cats.data`](http://typelevel.org/cats/api/cats/data/) package. This package provides instances of various type classes that produce useful semantics. Other examples from `cats.data` include the monad transformers that we will see in the next chapter, and the [`Validated`](http://typelevel.org/cats/api/cats/data/Validated.html) type we will encounter in Chapter 6.

### 4.7.1 Creating and Unpacking Writers

A `Writer[W, A]` carries two values: a *log* of type `W` and a *result* of type `A`. We can create a `Writer` from values of each type as follows:

```scala
import cats.data.Writer
import cats.instances.vector._ // for Monoid

Writer(Vector(
  "It was the best of times",
  "it was the worst of times"
), 1859)
// res0: cats.data.WriterT[cats.Id,scala.collection.immutable.Vector[String],Int] = WriterT((Vector(It was the best of times, it was the worst of times),1859))
```

Notice that the type reported on the console is actually `WriterT[Id, Vector[String], Int]` instead of `Writer[Vector[String], Int]` as we might expect. In the spirit of code reuse, Cats implements `Writer` in terms of another type, `WriterT`. `WriterT` is an example of a new concept called a *monad transformer*, which we will cover in the next chapter.

Let’s try to ignore this detail for now. `Writer` is a type alias for `WriterT`, so we can read types like `WriterT[Id, W, A]` as `Writer[W, A]`:

```scala
type Writer[W, A] = WriterT[Id, W, A]
```

For convenience, Cats provides a way of creating `Writers` specifying only the log or the result. If we only have a result we can use the standard `pure` syntax. To do this we must have a `Monoid[W]` in scope so Cats knows how to produce an empty log:

```scala
import cats.instances.vector._   // for Monoid
import cats.syntax.applicative._ // for pure

type Logged[A] = Writer[Vector[String], A]

123.pure[Logged]
// res2: Logged[Int] = WriterT((Vector(),123))
```

If we have a log and no result we can create a `Writer[Unit]` using the `tell` syntax from [`cats.syntax.writer`](http://typelevel.org/cats/api/cats/syntax/package$$writer$):

```scala
import cats.syntax.writer._ // for tell

Vector("msg1", "msg2", "msg3").tell
// res3: cats.data.Writer[scala.collection.immutable.Vector[String],Unit] = WriterT((Vector(msg1, msg2, msg3),()))
```

If we have both a result and a log, we can either use `Writer.apply` or we can use the `writer` syntax from [`cats.syntax.writer`](http://typelevel.org/cats/api/cats/syntax/package$$writer$):

```scala
import cats.syntax.writer._ // for writer

val a = Writer(Vector("msg1", "msg2", "msg3"), 123)
// a: cats.data.WriterT[cats.Id,scala.collection.immutable.Vector[String],Int] = WriterT((Vector(msg1, msg2, msg3),123))

val b = 123.writer(Vector("msg1", "msg2", "msg3"))
// b: cats.data.Writer[scala.collection.immutable.Vector[String],Int] = WriterT((Vector(msg1, msg2, msg3),123))
```

We can extract the result and log from a `Writer` using the `value` and `written` methods respectively:

```scala
val aResult: Int =
  a.value
// aResult: Int = 123

val aLog: Vector[String] =
  a.written
// aLog: Vector[String] = Vector(msg1, msg2, msg3)
```

We can extract both values at the same time using the `run` method:

```scala
val (log, result) = b.run
// log: scala.collection.immutable.Vector[String] = Vector(msg1, msg2, msg3)
// result: Int = 123
```

### 4.7.2 Composing and Transforming Writers

The log in a `Writer` is preserved when we `map` or `flatMap` over it. `flatMap` appends the logs from the source `Writer` and the result of the user’s sequencing function. For this reason it’s good practice to use a log type that has an efficient append and concatenate operations, such as a `Vector`:

```scala
val writer1 = for {
  a <- 10.pure[Logged]
  _ <- Vector("a", "b", "c").tell
  b <- 32.writer(Vector("x", "y", "z"))
} yield a + b
// writer1: cats.data.WriterT[cats.Id,Vector[String],Int] = WriterT((Vector(a, b, c, x, y, z),42))

writer1.run
// res4: cats.Id[(Vector[String], Int)] = (Vector(a, b, c, x, y, z),42)
```

In addition to transforming the result with `map` and `flatMap`, we can transform the log in a `Writer` with the `mapWritten` method:

```scala
val writer2 = writer1.mapWritten(_.map(_.toUpperCase))
// writer2: cats.data.WriterT[cats.Id,scala.collection.immutable.Vector[String],Int] = WriterT((Vector(A, B, C, X, Y, Z),42))

writer2.run
// res5: cats.Id[(scala.collection.immutable.Vector[String], Int)] = (Vector(A, B, C, X, Y, Z),42)
```

We can transform both log and result simultaneously using `bimap` or `mapBoth`. `bimap` takes two function parameters, one for the log and one for the result. `mapBoth` takes a single function that accepts two parameters:

```scala
val writer3 = writer1.bimap(
  log => log.map(_.toUpperCase),
  res => res * 100
)
// writer3: cats.data.WriterT[cats.Id,scala.collection.immutable.Vector[String],Int] = WriterT((Vector(A, B, C, X, Y, Z),4200))

writer3.run
// res6: cats.Id[(scala.collection.immutable.Vector[String], Int)] = (Vector(A, B, C, X, Y, Z),4200)

val writer4 = writer1.mapBoth { (log, res) =>
  val log2 = log.map(_ + "!")
  val res2 = res * 1000
  (log2, res2)
}
// writer4: cats.data.WriterT[cats.Id,scala.collection.immutable.Vector[String],Int] = WriterT((Vector(a!, b!, c!, x!, y!, z!),42000))

writer4.run
// res7: cats.Id[(scala.collection.immutable.Vector[String], Int)] = (Vector(a!, b!, c!, x!, y!, z!),42000)
```

Finally, we can clear the log with the `reset` method and swap log and result with the `swap` method:

```scala
val writer5 = writer1.reset
// writer5: cats.data.WriterT[cats.Id,Vector[String],Int] = WriterT((Vector(),42))

writer5.run
// res8: cats.Id[(Vector[String], Int)] = (Vector(),42)

val writer6 = writer1.swap
// writer6: cats.data.WriterT[cats.Id,Int,Vector[String]] = WriterT((42,Vector(a, b, c, x, y, z)))

writer6.run
// res9: cats.Id[(Int, Vector[String])] = (42,Vector(a, b, c, x, y, z))
```

### 4.7.3 Exercise: Show Your Working

`Writers` are useful for logging operations in multi-threaded environments. Let’s confirm this by computing (and logging) some factorials.

The `factorial` function below computes a factorial and prints out the intermediate steps as it runs. The `slowly` helper function ensures this takes a while to run, even on the very small examples below:

```scala
def slowly[A](body: => A) =
  try body finally Thread.sleep(100)

def factorial(n: Int): Int = {
  val ans = slowly(if(n == 0) 1 else n * factorial(n - 1))
  println(s"fact $n $ans")
  ans
}
```

Here’s the output—a sequence of monotonically increasing values:

```scala
factorial(5)
// fact 0 1
// fact 1 1
// fact 2 2
// fact 3 6
// fact 4 24
// fact 5 120
// res11: Int = 120
```

If we start several factorials in parallel, the log messages can become interleaved on standard out. This makes it difficult to see which messages come from which computation:

```scala
import scala.concurrent._
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration._

Await.result(Future.sequence(Vector(
  Future(factorial(3)),
  Future(factorial(3))
)), 5.seconds)
// fact 0 1
// fact 0 1
// fact 1 1
// fact 1 1
// fact 2 2
// fact 2 2
// fact 3 6
// fact 3 6
// res14: scala.collection.immutable.Vector[Int] =
//   Vector(120, 120)
```

Rewrite `factorial` so it captures the log messages in a `Writer`. Demonstrate that this allows us to reliably separate the logs for concurrent computations.

We’ll start by defining a type alias for `Writer` so we can use it with `pure` syntax:

```scala
import cats.data.Writer
import cats.syntax.applicative._ // for pure

type Logged[A] = Writer[Vector[String], A]

42.pure[Logged]
// res13: Logged[Int] = WriterT((Vector(),42))
```

We’ll import the `tell` syntax as well:

```scala
import cats.syntax.writer._ // for tell

Vector("Message").tell
// res14: cats.data.Writer[scala.collection.immutable.Vector[String],Unit] = WriterT((Vector(Message),()))
```

Finally, we’ll import the `Semigroup` instance for `Vector`. We need this to `map` and `flatMap` over `Logged`:

```scala
import cats.instances.vector._ // for Monoid

41.pure[Logged].map(_ + 1)
// res15: cats.data.WriterT[cats.Id,Vector[String],Int] = WriterT((Vector(),42))
```

With these in scope, the definition of `factorial` becomes:

```scala
def factorial(n: Int): Logged[Int] =
  for {
    ans <- if(n == 0) {
             1.pure[Logged]
           } else {
             slowly(factorial(n - 1).map(_ * n))
           }
    _   <- Vector(s"fact $n $ans").tell
  } yield ans
```

When we call `factorial`, we now have to `run` the return value to extract the log and our factorial:

```scala
val (log, res) = factorial(5).run
// log: Vector[String] = Vector(fact 0 1, fact 1 1, fact 2 2, fact 3 6, fact 4 24, fact 5 120)
// res: Int = 120
```

We can run several `factorials` in parallel as follows, capturing their logs independently without fear of interleaving:

```scala
val Vector((logA, ansA), (logB, ansB)) =
  Await.result(Future.sequence(Vector(
    Future(factorial(3).run),
    Future(factorial(5).run)
  )), 5.seconds)
// logA: Vector[String] = Vector(fact 0 1, fact 1 1, fact 2 2, fact 3 6)
// ansA: Int = 6
// logB: Vector[String] = Vector(fact 0 1, fact 1 1, fact 2 2, fact 3 6, fact 4 24, fact 5 120)
// ansB: Int = 120
```

## 4.8 The Reader Monad

[`cats.data.Reader`](http://typelevel.org/cats/api/cats/data/?search=reader#Reader%5BA,B%5D=cats.data.package.ReaderT%5Bcats.Id,A,B%5D) is a monad that allows us to sequence operations that depend on some input. Instances of `Reader` wrap up functions of one argument, providing us with useful methods for composing them.

One common use for `Readers` is dependency injection. If we have a number of operations that all depend on some external configuration, we can chain them together using a `Reader` to produce one large operation that accepts the configuration as a parameter and runs our program in the order specified.

### 4.8.1 Creating and Unpacking Readers

We can create a `Reader[A, B]` from a function `A => B` using the `Reader.apply` constructor:

```scala
import cats.data.Reader

case class Cat(name: String, favoriteFood: String)
// defined class Cat

val catName: Reader[Cat, String] =
  Reader(cat => cat.name)
// catName: cats.data.Reader[Cat,String] = Kleisli(<function1>)
```

We can extract the function again using the `Reader's` `run` method and call it using `apply` as usual:

```scala
catName.run(Cat("Garfield", "lasagne"))
// res0: cats.Id[String] = Garfield
```

So far so simple, but what advantage do `Readers` give us over the raw functions?

### 4.8.2 Composing Readers

The power of `Readers` comes from their `map` and `flatMap` methods, which represent different kinds of function composition. We typically create a set of `Readers` that accept the same type of configuration, combine them with `map` and `flatMap`, and then call `run` to inject the config at the end.

The `map` method simply extends the computation in the `Reader` by passing its result through a function:

```scala
val greetKitty: Reader[Cat, String] =
  catName.map(name => s"Hello ${name}")

greetKitty.run(Cat("Heathcliff", "junk food"))
// res1: cats.Id[String] = Hello Heathcliff
```

The `flatMap` method is more interesting. It allows us to combine readers that depend on the same input type. To illustrate this, let’s extend our greeting example to also feed the cat:

```scala
val feedKitty: Reader[Cat, String] =
  Reader(cat => s"Have a nice bowl of ${cat.favoriteFood}")

val greetAndFeed: Reader[Cat, String] =
  for {
    greet <- greetKitty
    feed  <- feedKitty
  } yield s"$greet. $feed."

greetAndFeed(Cat("Garfield", "lasagne"))
// res3: cats.Id[String] = Hello Garfield. Have a nice bowl of lasagne.

greetAndFeed(Cat("Heathcliff", "junk food"))
// res4: cats.Id[String] = Hello Heathcliff. Have a nice bowl of junk food.
```

### 4.8.3 Exercise: Hacking on Readers

The classic use of `Readers` is to build programs that accept a configuration as a parameter. Let’s ground this with a complete example of a simple login system. Our configuration will consist of two databases: a list of valid users and a list of their passwords:

```scala
case class Db(
  usernames: Map[Int, String],
  passwords: Map[String, String]
)
```

Start by creating a type alias `DbReader` for a `Reader` that consumes a `Db` as input. This will make the rest of our code shorter.

Our type alias fixes the `Db` type but leaves the result type flexible:

```scala
type DbReader[A] = Reader[Db, A]
```

Now create methods that generate `DbReaders` to look up the username for an `Int` user ID, and look up the password for a `String` username. The type signatures should be as follows:

```scala
def findUsername(userId: Int): DbReader[Option[String]] =
  ???

def checkPassword(
      username: String,
      password: String): DbReader[Boolean] =
  ???
```

Remember: the idea is to leave injecting the configuration until last. This means setting up functions that accept the config as a parameter and check it against the concrete user info we have been given:

```scala
def findUsername(userId: Int): DbReader[Option[String]] =
  Reader(db => db.usernames.get(userId))

def checkPassword(
      username: String,
      password: String): DbReader[Boolean] =
  Reader(db => db.passwords.get(username).contains(password))
```

Finally create a `checkLogin` method to check the password for a given user ID. The type signature should be as follows:

```scala
def checkLogin(
      userId: Int,
      password: String): DbReader[Boolean] =
  ???
```

As you might expect, here we use `flatMap` to chain `findUsername` and `checkPassword`. We use `pure` to lift a `Boolean` to a `DbReader[Boolean]` when the username is not found:

```scala
import cats.syntax.applicative._ // for pure

def checkLogin(
      userId: Int,
      password: String): DbReader[Boolean] =
  for {
    username   <- findUsername(userId)
    passwordOk <- username.map { username =>
                    checkPassword(username, password)
                  }.getOrElse {
                    false.pure[DbReader]
                  }
  } yield passwordOk
```

You should be able to use `checkLogin` as follows:

```scala
val users = Map(
  1 -> "dade",
  2 -> "kate",
  3 -> "margo"
)

val passwords = Map(
  "dade"  -> "zerocool",
  "kate"  -> "acidburn",
  "margo" -> "secret"
)

val db = Db(users, passwords)

checkLogin(1, "zerocool").run(db)
// res10: cats.Id[Boolean] = true

checkLogin(4, "davinci").run(db)
// res11: cats.Id[Boolean] = false
```

### 4.8.4 When to Use Readers?

`Readers` provide a tool for doing dependency injection. We write steps of our program as instances of `Reader`, chain them together with `map` and `flatMap`, and build a function that accepts the dependency as input.

There are many ways of implementing dependency injection in Scala, from simple techniques like methods with multiple parameter lists, through implicit parameters and type classes, to complex techniques like the cake pattern and DI frameworks.

`Readers` are most useful in situations where:

- we are constructing a batch program that can easily be represented by a function;
- we need to defer injection of a known parameter or set of parameters;
- we want to be able to test parts of the program in isolation.

By representing the steps of our program as `Readers` we can test them as easily as pure functions, plus we gain access to the `map` and `flatMap` combinators.

For more advanced problems where we have lots of dependencies, or where a program isn’t easily represented as a pure function, other dependency injection techniques tend to be more appropriate.

*Kleisli Arrows*

You may have noticed from console output that `Reader` is implemented in terms of another type called `Kleisli`. *Kleisli arrows* provide a more general form of `Reader` that generalise over the type constructor of the result type. We will encounter Kleislis again in Chapter 5.

## 4.9 The State Monad

[`cats.data.State`](http://typelevel.org/cats/api/cats/data/#State%5BS,A%5D=cats.data.StateT%5Bcats.Eval,S,A%5D) allows us to pass additional state around as part of a computation. We define `State` instances representing atomic state operations and thread them together using `map` and `flatMap`. In this way we can model mutable state in a purely functional way, without using mutation.

### 4.9.1 Creating and Unpacking State

Boiled down to their simplest form, instances of `State[S, A]` represent functions of type `S => (S, A)`. `S` is the type of the state and `A` is the type of the result.

```scala
import cats.data.State

val a = State[Int, String] { state =>
  (state, s"The state is $state")
}
// a: cats.data.State[Int,String] = cats.data.IndexedStateT@6ceace82
```

In other words, an instance of `State` is a function that does two things:

- transforms an input state to an output state;
- computes a result.

We can “run” our monad by supplying an initial state. `State` provides three methods— `run`, `runS`, and `runA` —that return different combinations of state and result. Each method returns an instance of `Eval`, which `State` uses to maintain stack safety. We call the `value` method as usual to extract the actual result:

```scala
// Get the state and the result:
val (state, result) = a.run(10).value
// state: Int = 10
// result: String = The state is 10

// Get the state, ignore the result:
val state = a.runS(10).value
// state: Int = 10

// Get the result, ignore the state:
val result = a.runA(10).value
// result: String = The state is 10
```

### 4.9.2 Composing and Transforming State

As we’ve seen with `Reader` and `Writer`, the power of the `State` monad comes from combining instances. The `map` and `flatMap` methods thread the state from one instance to another. Each individual instance represents an atomic state transformation, and their combination represents a complete sequence of changes:

```scala
val step1 = State[Int, String] { num =>
  val ans = num + 1
  (ans, s"Result of step1: $ans")
}
// step1: cats.data.State[Int,String] = cats.data.IndexedStateT@76122894

val step2 = State[Int, String] { num =>
  val ans = num * 2
  (ans, s"Result of step2: $ans")
}
// step2: cats.data.State[Int,String] = cats.data.IndexedStateT@1eaaaa5d

val both = for {
  a <- step1
  b <- step2
} yield (a, b)
// both: cats.data.IndexedStateT[cats.Eval,Int,Int,(String, String)] = cats.data.IndexedStateT@47a10835

val (state, result) = both.run(20).value
// state: Int = 42
// result: (String, String) = (Result of step1: 21,Result of step2: 42)
```

As you can see, in this example the final state is the result of applying both transformations in sequence. State is threaded from step to step even though we don’t interact with it in the for comprehension.

The general model for using the `State` monad is to represent each step of a computation as an instance and compose the steps using the standard monad operators. Cats provides several convenience constructors for creating primitive steps:

- `get` extracts the state as the result;
- `set` updates the state and returns unit as the result;
- `pure` ignores the state and returns a supplied result;
- `inspect` extracts the state via a transformation function;
- `modify` updates the state using an update function.

```scala
val getDemo = State.get[Int]
// getDemo: cats.data.State[Int,Int] = cats.data.IndexedStateT@6ffe574a

getDemo.run(10).value
// res3: (Int, Int) = (10,10)

val setDemo = State.set[Int](30)
// setDemo: cats.data.State[Int,Unit] = cats.data.IndexedStateT@4168bec2

setDemo.run(10).value
// res4: (Int, Unit) = (30,())

val pureDemo = State.pure[Int, String]("Result")
// pureDemo: cats.data.State[Int,String] = cats.data.IndexedStateT@6812d576

pureDemo.run(10).value
// res5: (Int, String) = (10,Result)

val inspectDemo = State.inspect[Int, String](_ + "!")
// inspectDemo: cats.data.State[Int,String] = cats.data.IndexedStateT@37c08614

inspectDemo.run(10).value
// res6: (Int, String) = (10,10!)

val modifyDemo = State.modify[Int](_ + 1)
// modifyDemo: cats.data.State[Int,Unit] = cats.data.IndexedStateT@4242cae6

modifyDemo.run(10).value
// res7: (Int, Unit) = (11,())
```

We can assemble these building blocks using a for comprehension. We typically ignore the result of intermediate stages that only represent transformations on the state:

```scala
import State._

val program: State[Int, (Int, Int, Int)] = for {
  a <- get[Int]
  _ <- set[Int](a + 1)
  b <- get[Int]
  _ <- modify[Int](_ + 1)
  c <- inspect[Int, Int](_ * 1000)
} yield (a, b, c)
// program: cats.data.State[Int,(Int, Int, Int)] = cats.data.IndexedStateT@22a799f8

val (state, result) = program.run(1).value
// state: Int = 3
// result: (Int, Int, Int) = (1,2,3000)
```

### 4.9.3 Exercise: Post-Order Calculator

The `State` monad allows us to implement simple interpreters for complex expressions, passing the values of mutable registers along with the result. We can see a simple example of this by implementing a calculator for post-order integer arithmetic expressions.

In case you haven’t heard of post-order expressions before (don’t worry if you haven’t), they are a mathematical notation where we write the operator *after* its operands. So, for example, instead of writing `1 + 2` we would write:

```scala
1 2 +
```

Although post-order expressions are difficult for humans to read, they are easy to evaluate in code. All we need to do is traverse the symbols from left to right, carrying a *stack* of operands with us as we go:

- when we see a number, we push it onto the stack;
- when we see an operator, we pop two operands off the stack, operate on them, and push the result in their place.

This allows us to evaluate complex expressions without using parentheses. For example, we can evaluate `(1 + 2) * 3)` as follows:

```scala
1 2 + 3 * // see 1, push onto stack
2 + 3 *   // see 2, push onto stack
+ 3 *     // see +, pop 1 and 2 off of stack,
          //        push (1 + 2) = 3 in their place
3 3 *     // see 3, push onto stack
3 *       // see 3, push onto stack
*         // see *, pop 3 and 3 off of stack,
          //        push (3 * 3) = 9 in their place
```

Let’s write an interpreter for these expressions. We can parse each symbol into a `State` instance representing a transformation on the stack and an intermediate result. The `State` instances can be threaded together using `flatMap` to produce an interpreter for any sequence of symbols.

Start by writing a function `evalOne` that parses a single symbol into an instance of `State`. Use the code below as a template. Don’t worry about error handling for now—if the stack is in the wrong configuration, it’s OK to throw an exception.

```scala
import cats.data.State

type CalcState[A] = State[List[Int], A]

def evalOne(sym: String): CalcState[Int] = ???
```

If this seems difficult, think about the basic form of the `State` instances you’re returning. Each instance represents a functional transformation from a stack to a pair of a stack and a result. You can ignore any wider context and focus on just that one step:

```scala
State[List[Int], Int] { oldStack =>
  val newStack = someTransformation(oldStack)
  val result   = someCalculation
  (newStack, result)
}
```

Feel free to write your `Stack` instances in this form or as sequences of the convenience constructors we saw above.

The stack operation required is different for operators and operands. For clarity we’ll implement `evalOne` in terms of two helper functions, one for each case:

```scala
def evalOne(sym: String): CalcState[Int] =
  sym match {
    case "+" => operator(_ + _)
    case "-" => operator(_ - _)
    case "*" => operator(_ * _)
    case "/" => operator(_ / _)
    case num => operand(num.toInt)
  }
```

Let’s look at `operand` first. All we have to do is push a number onto the stack. We also return the operand as an intermediate result:

```scala
def operand(num: Int): CalcState[Int] =
  State[List[Int], Int] { stack =>
    (num :: stack, num)
  }
```

The `operator` function is a little more complex. We have to pop two operands off the stack (having the second operand at the top of the stack) and push the result in their place. The code can fail if the stack doesn’t have enough operands on it, but the exercise description allows us to throw an exception in this case:

```scala
def operator(func: (Int, Int) => Int): CalcState[Int] =
  State[List[Int], Int] {
    case b :: a :: tail =>
      val ans = func(a, b)
      (ans :: tail, ans)

    case _ =>
      sys.error("Fail!")
  }
```

`evalOne` allows us to evaluate single-symbol expressions as follows. We call `runA` supplying `Nil` as an initial stack, and call `value` to unpack the resulting `Eval` instance:

```scala
evalOne("42").runA(Nil).value
// res3: Int = 42
```

We can represent more complex programs using `evalOne`, `map`, and `flatMap`. Note that most of the work is happening on the stack, so we ignore the results of the intermediate steps for `evalOne("1")` and `evalOne("2")`:

```scala
val program = for {
  _   <- evalOne("1")
  _   <- evalOne("2")
  ans <- evalOne("+")
} yield ans
// program: cats.data.IndexedStateT[cats.Eval,List[Int],List[Int],Int] = cats.data.IndexedStateT@19744e79

program.runA(Nil).value
// res4: Int = 3
```

Generalise this example by writing an `evalAll` method that computes the result of a `List[String]`. Use `evalOne` to process each symbol, and thread the resulting `State` monads together using `flatMap`. Your function should have the following signature:

```scala
def evalAll(input: List[String]): CalcState[Int] =
  ???
```

We implement `evalAll` by folding over the input. We start with a pure `CalcState` that returns `0` if the list is empty. We `flatMap` at each stage, ignoring the intermediate results as we saw in the example:

```scala
import cats.syntax.applicative._ // for pure

def evalAll(input: List[String]): CalcState[Int] =
  input.foldLeft(0.pure[CalcState]) { (a, b) =>
    a.flatMap(_ => evalOne(b))
  }
```

We can use `evalAll` to conveniently evaluate multi-stage expressions:

```scala
val program = evalAll(List("1", "2", "+", "3", "*"))
// program: CalcState[Int] = cats.data.IndexedStateT@1b66139a

program.runA(Nil).value
// res6: Int = 9
```

Because `evalOne` and `evalAll` both return instances of `State`, we can thread these results together using `flatMap`. `evalOne` produces a simple stack transformation and `evalAll` produces a complex one, but they’re both pure functions and we can use them in any order as many times as we like:

```scala
val program = for {
  _   <- evalAll(List("1", "2", "+"))
  _   <- evalAll(List("3", "4", "+"))
  ans <- evalOne("*")
} yield ans
// program: cats.data.IndexedStateT[cats.Eval,List[Int],List[Int],Int] = cats.data.IndexedStateT@e08e443

program.runA(Nil).value
// res7: Int = 21
```

Complete the exercise by implementing an `evalInput` function that splits an input `String` into symbols, calls `evalAll`, and runs the result with an initial stack.

We’ve done all the hard work now. All we need to do is split the input into terms and call `runA` and `value` to unpack the result:

```scala
def evalInput(input: String): Int =
  evalAll(input.split(" ").toList).runA(Nil).value

evalInput("1 2 + 3 4 + *")
// res8: Int = 21
```

## 4.10 Defining Custom Monads

We can define a `Monad` for a custom type by providing implementations of three methods: `flatMap`, `pure`, and a method we haven’t seen yet called `tailRecM`. Here is an implementation of `Monad` for `Option` as an example:

```scala
import cats.Monad
import scala.annotation.tailrec

val optionMonad = new Monad[Option] {
  def flatMap[A, B](opt: Option[A])
      (fn: A => Option[B]): Option[B] =
    opt flatMap fn

  def pure[A](opt: A): Option[A] =
    Some(opt)

  @tailrec
  def tailRecM[A, B](a: A)
      (fn: A => Option[Either[A, B]]): Option[B] =
    fn(a) match {
      case None           => None
      case Some(Left(a1)) => tailRecM(a1)(fn)
      case Some(Right(b)) => Some(b)
    }
}
```

The `tailRecM` method is an optimisation used in Cats to limit the amount of stack space consumed by nested calls to `flatMap`. The technique comes from a [2015 paper](http://functorial.com/stack-safety-for-free/index.pdf) by PureScript creator Phil Freeman. The method should recursively call itself until the result of `fn` returns a `Right`.

If we can make `tailRecM` tail-recursive, Cats is able to guarantee stack safety in recursive situations such as folding over large lists (see Section 7.1). If we can’t make `tailRecM` tail-recursive, Cats cannot make these guarantees and extreme use cases may result in `StackOverflowErrors`. All of the built-in monads in Cats have tail-recursive implementations of `tailRecM`, although writing one for custom monads can be a challenge… as we shall see.

### 4.10.1 Exercise: Branching out Further with Monads

Let’s write a `Monad` for our `Tree` data type from last chapter. Here’s the type again:

```scala
sealed trait Tree[+A]

final case class Branch[A](left: Tree[A], right: Tree[A])
  extends Tree[A]

final case class Leaf[A](value: A) extends Tree[A]

def branch[A](left: Tree[A], right: Tree[A]): Tree[A] =
  Branch(left, right)

def leaf[A](value: A): Tree[A] =
  Leaf(value)
```

Verify that the code works on instances of `Branch` and `Leaf`, and that the `Monad` provides `Functor` -like behaviour for free.

Also verify that having a `Monad` in scope allows us to use for comprehensions, despite the fact that we haven’t directly implemented `flatMap` or `map` on `Tree`.

Don’t feel you have to make `tailRecM` tail-recursive. Doing so is quite difficult. We’ve included both tail-recursive and non-tail-recursive implementations in the solutions so you can check your work.

The code for `flatMap` is similar to the code for `map`. Again, we recurse down the structure and use the results from `func` to build a new `Tree`.

The code for `tailRecM` is fairly complex regardless of whether we make it tail-recursive or not.

If we follow the types, the non-tail-recursive solution falls out:

```scala
import cats.Monad

implicit val treeMonad = new Monad[Tree] {
  def pure[A](value: A): Tree[A] =
    Leaf(value)

  def flatMap[A, B](tree: Tree[A])
      (func: A => Tree[B]): Tree[B] =
    tree match {
      case Branch(l, r) =>
        Branch(flatMap(l)(func), flatMap(r)(func))
      case Leaf(value)  =>
        func(value)
    }

 def tailRecM[A, B](a: A)
     (func: A => Tree[Either[A, B]]): Tree[B] =
   flatMap(func(a)) {
     case Left(value) =>
       tailRecM(value)(func)
     case Right(value) =>
       Leaf(value)
   }
}
```

The solution above is perfectly fine for this exercise. Its only downside is that Cats cannot make guarantees about stack safety.

The tail-recursive solution is much harder to write. We adapted this solution from [this Stack Overflow post](https://stackoverflow.com/questions/44504790/cats-non-tail-recursive-tailrecm-method-for-monads) by Nazarii Bardiuk. It involves an explicit depth first traversal of the tree, maintaining an `open` list of nodes to visit and a `closed` list of nodes to use to reconstruct the tree:

```scala
import cats.Monad

implicit val treeMonad = new Monad[Tree] {
  def pure[A](value: A): Tree[A] =
    Leaf(value)

  def flatMap[A, B](tree: Tree[A])
      (func: A => Tree[B]): Tree[B] =
    tree match {
      case Branch(l, r) =>
        Branch(flatMap(l)(func), flatMap(r)(func))
      case Leaf(value)  =>
        func(value)
    }

  def tailRecM[A, B](arg: A)
      (func: A => Tree[Either[A, B]]): Tree[B] = {
    @tailrec
    def loop(
          open: List[Tree[Either[A, B]]],
          closed: List[Option[Tree[B]]]): List[Tree[B]] =
      open match {
        case Branch(l, r) :: next =>
          loop(l :: r :: next, None :: closed)

        case Leaf(Left(value)) :: next =>
          loop(func(value) :: next, closed)

        case Leaf(Right(value)) :: next =>
          loop(next, Some(pure(value)) :: closed)

        case Nil =>
          closed.foldLeft(Nil: List[Tree[B]]) { (acc, maybeTree) =>
            maybeTree.map(_ :: acc).getOrElse {
              val left :: right :: tail = acc
              branch(left, right) :: tail
            }
          }
      }

    loop(List(func(arg)), Nil).head
  }
}
```

Regardless of which version of `tailRecM` we define, we can use our `Monad` to `flatMap` and `map` on `Trees`:

```scala
import cats.syntax.functor._ // for map
import cats.syntax.flatMap._ // for flatMap

branch(leaf(100), leaf(200)).
  flatMap(x => branch(leaf(x - 1), leaf(x + 1)))
// res3: wrapper.Tree[Int] = Branch(Branch(Leaf(99),Leaf(101)),Branch(Leaf(199),Leaf(201)))
```

We can also transform `Trees` using for comprehensions:

```scala
for {
  a <- branch(leaf(100), leaf(200))
  b <- branch(leaf(a - 10), leaf(a + 10))
  c <- branch(leaf(b - 1), leaf(b + 1))
} yield c
// res4: wrapper.Tree[Int] = Branch(Branch(Branch(Leaf(89),Leaf(91)),Branch(Leaf(109),Leaf(111))),Branch(Branch(Leaf(189),Leaf(191)),Branch(Leaf(209),Leaf(211))))
```

The monad for `Option` provides fail-fast semantics. The monad for `List` provides concatenation semantics. What are the semantics of `flatMap` for a binary tree? Every node in the tree has the potential to be replaced with a whole subtree, producing a kind of “growing” or “feathering” behaviour, reminiscent of list concatenation along two axes.

## 4.11 Summary

In this chapter we’ve seen monads up-close. We saw that `flatMap` can be viewed as an operator for sequencing computations, dictating the order in which operations must happen. From this viewpoint, `Option` represents a computation that can fail without an error message, `Either` represents computations that can fail with a message, `List` represents multiple possible results, and `Future` represents a computation that may produce a value at some point in the future.

We’ve also seen some of the custom types and data structures that Cats provides, including `Id`, `Reader`, `Writer`, and `State`. These cover a wide range of use cases.

Finally, in the unlikely event that we have to implement a custom monad, we’ve learned about defining our own instance using `tailRecM`. `tailRecM` is an odd wrinkle that is a concession to building a functional programming library that is stack-safe by default. We don’t need to understand `tailRecM` to understand monads, but having it around gives us benefits of which we can be grateful when writing monadic code.

## 5 Monad Transformers

Monads are [like burritos](http://blog.plover.com/prog/burritos.html), which means that once you acquire a taste, you’ll find yourself returning to them again and again. This is not without issues. As burritos can bloat the waist, monads can bloat the code base through nested for-comprehensions.

Imagine we are interacting with a database. We want to look up a user record. The user may or may not be present, so we return an `Option[User]`. Our communication with the database could fail for many reasons (network issues, authentication problems, and so on), so this result is wrapped up in an `Either`, giving us a final result of `Either[Error, Option[User]]`.

To use this value we must nest `flatMap` calls (or equivalently, for-comprehensions):

```scala
def lookupUserName(id: Long): Either[Error, Option[String]] =
  for {
    optUser <- lookupUser(id)
  } yield {
    for { user <- optUser } yield user.name
  }
```

This quickly becomes very tedious.

## 5.1 Exercise: Composing Monads

A question arises. Given two arbitrary monads, can we combine them in some way to make a single monad? That is, do monads *compose*? We can try to write the code but we soon hit problems:

```scala
import cats.Monad
import cats.syntax.applicative._ // for pure
import cats.syntax.flatMap._     // for flatMap
import scala.language.higherKinds

// Hypothetical example. This won't actually compile:
def compose[M1[_]: Monad, M2[_]: Monad] = {
  type Composed[A] = M1[M2[A]]

  new Monad[Composed] {
    def pure[A](a: A): Composed[A] =
      a.pure[M2].pure[M1]

    def flatMap[A, B](fa: Composed[A])
        (f: A => Composed[B]): Composed[B] =
      // Problem! How do we write flatMap?
      ???
  }
}
```

It is impossible to write a general definition of `flatMap` without knowing something about `M1` or `M2`. However, if we *do* know something about one or other monad, we can typically complete this code. For example, if we fix `M2` above to be `Option`, a definition of `flatMap` comes to light:

```scala
def flatMap[A, B](fa: Composed[A])
    (f: A => Composed[B]): Composed[B] =
  fa.flatMap(_.fold[Composed[B]](None.pure[M1])(f))
```

Notice that the definition above makes use of `None` —an `Option` -specific concept that doesn’t appear in the general `Monad` interface. We need this extra detail to combine `Option` with other monads. Similarly, there are things about other monads that help us write composed `flatMap` methods for them. This is the idea behind monad transformers: Cats defines transformers for a variety of monads, each providing the extra knowledge we need to compose that monad with others. Let’s look at some examples.

## 5.2 A Transformative Example

Cats provides transformers for many monads, each named with a `T` suffix: `EitherT` composes `Either` with other monads, `OptionT` composes `Option`, and so on.

Here’s an example that uses `OptionT` to compose `List` and `Option`. We can use `OptionT[List, A]`, aliased to `ListOption[A]` for convenience, to transform a `List[Option[A]]` into a single monad:

```scala
import cats.data.OptionT

type ListOption[A] = OptionT[List, A]
```

Note how we build `ListOption` from the inside out: we pass `List`, the type of the outer monad, as a parameter to `OptionT`, the transformer for the inner monad.

We can create instances of `ListOption` using the `OptionT` constructor, or more conveniently using `pure`:

```scala
import cats.Monad
import cats.instances.list._     // for Monad
import cats.syntax.applicative._ // for pure

val result1: ListOption[Int] = OptionT(List(Option(10)))
// result1: ListOption[Int] = OptionT(List(Some(10)))

val result2: ListOption[Int] = 32.pure[ListOption]
// result2: ListOption[Int] = OptionT(List(Some(32)))
```

The `map` and `flatMap` methods combine the corresponding methods of `List` and `Option` into single operations:

```scala
result1.flatMap { (x: Int) =>
  result2.map { (y: Int) =>
    x + y
  }
}
// res1: cats.data.OptionT[List,Int] = OptionT(List(Some(42)))
```

This is the basis of all monad transformers. The combined `map` and `flatMap` methods allow us to use both component monads without having to recursively unpack and repack values at each stage in the computation. Now let’s look at the API in more depth.

*Complexity of Imports*

The imports in the code samples above hint at how everything bolts together.

We import [`cats.syntax.applicative`](http://typelevel.org/cats/api/cats/syntax/package$$applicative$) to get the `pure` syntax. `pure` requires an implicit parameter of type `Applicative[ListOption]`. We haven’t met `Applicatives` yet, but all `Monads` are also `Applicatives` so we can ignore that difference for now.

In order to generate our `Applicative[ListOption]` we need instances of `Applicative` for `List` and `OptionT`. `OptionT` is a Cats data type so its instance is provided by its companion object. The instance for `List` comes from [`cats.instances.list`](http://typelevel.org/cats/api/cats/instances/package$$list$).

Notice we’re not importing [`cats.syntax.functor`](http://typelevel.org/cats/api/cats/syntax/package$$functor$) or [`cats.syntax.flatMap`](http://typelevel.org/cats/api/cats/syntax/package$$flatMap$). This is because `OptionT` is a concrete data type with its own explicit `map` and `flatMap` methods. It wouldn’t cause problems if we imported the syntax—the compiler would ignore it in favour of the explicit methods.

Remember that we’re subjecting ourselves to these shenanigans because we’re stubbornly refusing to use the universal Cats import, [`cats.implicits`](http://typelevel.org/cats/api/cats/implicits$.html). If we did use that import, all of the instances and syntax we needed would be in scope and everything would just work.

## 5.3 Monad Transformers in Cats

Each monad transformer is a data type, defined in [`cats.data`](http://typelevel.org/cats/api/cats/data/), that allows us to *wrap* stacks of monads to produce new monads. We use the monads we’ve built via the `Monad` type class. The main concepts we have to cover to understand monad transformers are:

- the available transformer classes;
- how to build stacks of monads using transformers;
- how to construct instances of a monad stack; and
- how to pull apart a stack to access the wrapped monads.

### 5.3.1 The Monad Transformer Classes

By convention, in Cats a monad `Foo` will have a transformer class called `FooT`. In fact, many monads in Cats are defined by combining a monad transformer with the `Id` monad. Concretely, some of the available instances are:

- [`cats.data.OptionT`](http://typelevel.org/cats/api/cats/data/OptionT.html) for `Option`;
- [`cats.data.EitherT`](http://typelevel.org/cats/api/cats/data/EitherT.html) for `Either`;
- [`cats.data.ReaderT`](http://typelevel.org/cats/api/cats/data/?search=reader#ReaderT%5BF%5B_%5D,A,B%5D=cats.data.Kleisli%5BF,A,B%5D) for `Reader`;
- [`cats.data.WriterT`](http://typelevel.org/cats/api/cats/data/WriterT.html) for `Writer`;
- [`cats.data.StateT`](http://typelevel.org/cats/api/cats/data/StateT.html) for `State`;
- [`cats.data.IdT`](http://typelevel.org/cats/api/cats/data/IdT.html) for the [`Id`](http://typelevel.org/cats/api/cats/Id.html) monad.

*Kleisli Arrows*

In Section 4.8 we mentioned that the `Reader` monad was a specialisation of a more general concept called a “kleisli arrow”, represented in Cats as [`cats.data.Kleisli`](http://typelevel.org/cats/api/cats/data/Kleisli.html).

We can now reveal that `Kleisli` and `ReaderT` are, in fact, the same thing! `ReaderT` is actually a type alias for `Kleisli`. Hence, we were creating `Readers` last chapter and seeing `Kleislis` on the console.

### 5.3.2 Building Monad Stacks

All of these monad transformers follow the same convention. The transformer itself represents the *inner* monad in a stack, while the first type parameter specifies the outer monad. The remaining type parameters are the types we’ve used to form the corresponding monads.

For example, our `ListOption` type above is an alias for `OptionT[List, A]` but the result is effectively a `List[Option[A]]`. In other words, we build monad stacks from the inside out:

```scala
type ListOption[A] = OptionT[List, A]
```

Many monads and all transformers have at least two type parameters, so we often have to define type aliases for intermediate stages.

For example, suppose we want to wrap `Either` around `Option`. `Option` is the innermost type so we want to use the `OptionT` monad transformer. We need to use `Either` as the first type parameter. However, `Either` itself has two type parameters and monads only have one. We need a type alias to convert the type constructor to the correct shape:

```scala
// Alias Either to a type constructor with one parameter:
type ErrorOr[A] = Either[String, A]

// Build our final monad stack using OptionT:
type ErrorOrOption[A] = OptionT[ErrorOr, A]
```

`ErrorOrOption` is a monad, just like `ListOption`. We can use `pure`, `map`, and `flatMap` as usual to create and transform instances:

```scala
import cats.instances.either._ // for Monad

val a = 10.pure[ErrorOrOption]
// a: ErrorOrOption[Int] = OptionT(Right(Some(10)))

val b = 32.pure[ErrorOrOption]
// b: ErrorOrOption[Int] = OptionT(Right(Some(32)))

val c = a.flatMap(x => b.map(y => x + y))
// c: cats.data.OptionT[ErrorOr,Int] = OptionT(Right(Some(42)))
```

Things become even more confusing when we want to stack three or more monads.

For example, let’s create a `Future` of an `Either` of `Option`. Once again we build this from the inside out with an `OptionT` of an `EitherT` of `Future`. However, we can’t define this in one line because `EitherT` has three type parameters:

```scala
case class EitherT[F[_], E, A](stack: F[Either[E, A]]) {
  // etc...
}
```

The three type parameters are as follows:

- `F[_]` is the outer monad in the stack (`Either` is the inner);
- `E` is the error type for the `Either`;
- `A` is the result type for the `Either`.

This time we create an alias for `EitherT` that fixes `Future` and `Error` and allows `A` to vary:

```scala
import scala.concurrent.Future
import cats.data.{EitherT, OptionT}

type FutureEither[A] = EitherT[Future, String, A]

type FutureEitherOption[A] = OptionT[FutureEither, A]
```

Our mammoth stack now composes three monads and our `map` and `flatMap` methods cut through three layers of abstraction:

```scala
import cats.instances.future._ // for Monad
import scala.concurrent.Await
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration._

val futureEitherOr: FutureEitherOption[Int] =
  for {
    a <- 10.pure[FutureEitherOption]
    b <- 32.pure[FutureEitherOption]
  } yield a + b
```

*Kind Projector*

If you frequently find yourself defining multiple type aliases when building monad stacks, you may want to try the [Kind Projector](https://github.com/non/kind-projector) compiler plugin. Kind Projector enhances Scala’s type syntax to make it easier to define partially applied type constructors. For example:

```scala
import cats.instances.option._ // for Monad
// import cats.instances.option._

123.pure[EitherT[Option, String, ?]]
// res7: cats.data.EitherT[Option,String,Int] = EitherT(Some(Right(123)))
```

Kind Projector can’t simplify all type declarations down to a single line, but it can reduce the number of intermediate type definitions needed to keep our code readable.

### 5.3.3 Constructing and Unpacking Instances

As we saw above, we can create transformed monad stacks using the relevant monad transformer’s `apply` method or the usual `pure` syntax [^7]:

```scala
// Create using apply:
val errorStack1 = OptionT[ErrorOr, Int](Right(Some(10)))
// errorStack1: cats.data.OptionT[ErrorOr,Int] = OptionT(Right(Some(10)))

// Create using pure:
val errorStack2 = 32.pure[ErrorOrOption]
// errorStack2: ErrorOrOption[Int] = OptionT(Right(Some(32)))
```

Once we’ve finished with a monad transformer stack, we can unpack it using its `value` method. This returns the untransformed stack. We can then manipulate the individual monads in the usual way:

```scala
// Extracting the untransformed monad stack:
errorStack1.value
// res11: ErrorOr[Option[Int]] = Right(Some(10))

// Mapping over the Either in the stack:
errorStack2.value.map(_.getOrElse(-1))
// res13: scala.util.Either[String,Int] = Right(32)
```

Each call to `value` unpacks a single monad transformer. We may need more than one call to completely unpack a large stack. For example, to `Await` the `FutureEitherOption` stack above, we need to call `value` twice:

```scala
futureEitherOr
// res14: FutureEitherOption[Int] = OptionT(EitherT(Future(Success(Right(Some(42))))))

val intermediate = futureEitherOr.value
// intermediate: FutureEither[Option[Int]] = EitherT(Future(Success(Right(Some(42)))))

val stack = intermediate.value
// stack: scala.concurrent.Future[Either[String,Option[Int]]] = Future(Success(Right(Some(42))))

Await.result(stack, 1.second)
// res15: Either[String,Option[Int]] = Right(Some(42))
```

### 5.3.4 Default Instances

Many monads in Cats are defined using the corresponding transformer and the `Id` monad. This is reassuring as it confirms that the APIs for monads and transformers are identical. `Reader`, `Writer`, and `State` are all defined in this way:

```scala
type Reader[E, A] = ReaderT[Id, E, A] // = Kleisli[Id, E, A]
type Writer[W, A] = WriterT[Id, W, A]
type State[S, A]  = StateT[Id, S, A]
```

In other cases monad transformers are defined separately to their corresponding monads. In these cases, the methods of the transformer tend to mirror the methods on the monad. For example, `OptionT` defines `getOrElse`, and `EitherT` defines `fold`, `bimap`, `swap`, and other useful methods.

### 5.3.5 Usage Patterns

Widespread use of monad transformers is sometimes difficult because they fuse monads together in predefined ways. Without careful thought, we can end up having to unpack and repack monads in different configurations to operate on them in different contexts.

We can cope with this in multiple ways. One approach involves creating a single “super stack” and sticking to it throughout our code base. This works if the code is simple and largely uniform in nature. For example, in a web application, we could decide that all request handlers are asynchronous and all can fail with the same set of HTTP error codes. We could design a custom ADT representing the errors and use a fusion `Future` and `Either` everywhere in our code:

```scala
sealed abstract class HttpError
final case class NotFound(item: String) extends HttpError
final case class BadRequest(msg: String) extends HttpError
// etc...

type FutureEither[A] = EitherT[Future, HttpError, A]
```

The “super stack” approach starts to fail in larger, more heterogeneous code bases where different stacks make sense in different contexts. Another design pattern that makes more sense in these contexts uses monad transformers as local “glue code”. We expose untransformed stacks at module boundaries, transform them to operate on them locally, and untransform them before passing them on. This allows each module of code to make its own decisions about which transformers to use:

```scala
import cats.data.Writer

type Logged[A] = Writer[List[String], A]

// Methods generally return untransformed stacks:
def parseNumber(str: String): Logged[Option[Int]] =
  util.Try(str.toInt).toOption match {
    case Some(num) => Writer(List(s"Read $str"), Some(num))
    case None      => Writer(List(s"Failed on $str"), None)
  }

// Consumers use monad transformers locally to simplify composition:
def addAll(a: String, b: String, c: String): Logged[Option[Int]] = {
  import cats.data.OptionT

  val result = for {
    a <- OptionT(parseNumber(a))
    b <- OptionT(parseNumber(b))
    c <- OptionT(parseNumber(c))
  } yield a + b + c

  result.value
}

// This approach doesn't force OptionT on other users' code:
val result1 = addAll("1", "2", "3")
// result1: Logged[Option[Int]] = WriterT((List(Read 1, Read 2, Read 3),Some(6)))

val result2 = addAll("1", "a", "3")
// result2: Logged[Option[Int]] = WriterT((List(Read 1, Failed on a),None))
```

Unfortunately, there aren’t one-size-fits-all approaches to working with monad transformers. The best approach for you may depend on a lot of factors: the size and experience of your team, the complexity of your code base, and so on. You may need to experiment and gather feedback from colleagues to determine whether monad transformers are a good fit.

## 5.4 Exercise: Monads: Transform and Roll Out

The Autobots, well-known robots in disguise, frequently send messages during battle requesting the power levels of their team mates. This helps them coordinate strategies and launch devastating attacks. The message sending method looks like this:

```scala
def getPowerLevel(autobot: String): Response[Int] =
  ???
```

Transmissions take time in Earth’s viscous atmosphere, and messages are occasionally lost due to satellite malfunction or sabotage by pesky Decepticons [^8]. `Responses` are therefore represented as a stack of monads:

```scala
type Response[A] = Future[Either[String, A]]
// defined type alias Response
```

Optimus Prime is getting tired of the nested for comprehensions in his neural matrix. Help him by rewriting `Response` using a monad transformer.

This is a relatively simple combination. We want `Future` on the outside and `Either` on the inside, so we build from the inside out using an `EitherT` of `Future`:

```scala
import cats.data.EitherT
import scala.concurrent.Future

type Response[A] = EitherT[Future, String, A]
```

Now test the code by implementing `getPowerLevel` to retrieve data from a set of imaginary allies. Here’s the data we’ll use:

```scala
val powerLevels = Map(
  "Jazz"      -> 6,
  "Bumblebee" -> 8,
  "Hot Rod"   -> 10
)
```

If an Autobot isn’t in the `powerLevels` map, return an error message reporting that they were unreachable. Include the `name` in the message for good effect.

```scala
import cats.instances.future._ // for Monad
import cats.syntax.flatMap._   // for flatMap
import scala.concurrent.ExecutionContext.Implicits.global

type Response[A] = EitherT[Future, String, A]

def getPowerLevel(ally: String): Response[Int] = {
  powerLevels.get(ally) match {
    case Some(avg) => EitherT.right(Future(avg))
    case None      => EitherT.left(Future(s"$ally unreachable"))
  }
}
```

Two autobots can perform a special move if their combined power level is greater than 15. Write a second method, `canSpecialMove`, that accepts the names of two allies and checks whether a special move is possible. If either ally is unavailable, fail with an appropriate error message:

```scala
def canSpecialMove(ally1: String, ally2: String): Response[Boolean] =
  ???
```

We request the power level from each ally and use `map` and `flatMap` to combine the results:

```scala
def canSpecialMove(ally1: String, ally2: String): Response[Boolean] =
  for {
    power1 <- getPowerLevel(ally1)
    power2 <- getPowerLevel(ally2)
  } yield (power1 + power2) > 15
```

Finally, write a method `tacticalReport` that takes two ally names and prints a message saying whether they can perform a special move:

```scala
def tacticalReport(ally1: String, ally2: String): String =
  ???
```

We use the `value` method to unpack the monad stack and `Await` and `fold` to unpack the `Future` and `Either`:

```scala
import scala.concurrent.Await
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration._

def tacticalReport(ally1: String, ally2: String): String = {
  val stack = canSpecialMove(ally1, ally2).value

  Await.result(stack, 1.second) match {
    case Left(msg) =>
      s"Comms error: $msg"
    case Right(true)  =>
      s"$ally1 and $ally2 are ready to roll out!"
    case Right(false) =>
      s"$ally1 and $ally2 need a recharge."
  }
}
```

You should be able to use `report` as follows:

```scala
tacticalReport("Jazz", "Bumblebee")
// res28: String = Jazz and Bumblebee need a recharge.

tacticalReport("Bumblebee", "Hot Rod")
// res29: String = Bumblebee and Hot Rod are ready to roll out!

tacticalReport("Jazz", "Ironhide")
// res30: String = Comms error: Ironhide unreachable
```

## 5.5 Summary

In this chapter we introduced monad transformers, which eliminate the need for nested for comprehensions and pattern matching when working with “stacks” of nested monads.

Each monad transformer, such as `FutureT`, `OptionT` or `EitherT`, provides the code needed to merge its related monad with other monads. The transformer is a data structure that wraps a monad stack, equipping it with `map` and `flatMap` methods that unpack and repack the whole stack.

The type signatures of monad transformers are written from the inside out, so an `EitherT[Option, String, A]` is a wrapper for an `Option[Either[String, A]]`. It is often useful to use type aliases when writing transformer types for deeply nested monads.

With this look at monad transformers, we have now covered everything we need to know about monads and the sequencing of computations using `flatMap`. In the next chapter we will switch tack and discuss two new type classes, `Semigroupal` and `Applicative`, that support new kinds of operation such as `zipping` independent values within a context.

## 6 Semigroupal and Applicative

In previous chapters we saw how functors and monads let us sequence operations using `map` and `flatMap`. While functors and monads are both immensely useful abstractions, there are certain types of program flow that they cannot represent.

One such example is form validation. When we validate a form we want to return *all* the errors to the user, not stop on the first error we encounter. If we model this with a monad like `Either`, we fail fast and lose errors. For example, the code below fails on the first call to `parseInt` and doesn’t go any further:

```scala
import cats.syntax.either._ // for catchOnly

def parseInt(str: String): Either[String, Int] =
  Either.catchOnly[NumberFormatException](str.toInt).
    leftMap(_ => s"Couldn't read $str")

for {
  a <- parseInt("a")
  b <- parseInt("b")
  c <- parseInt("c")
} yield (a + b + c)
// res1: scala.util.Either[String,Int] = Left(Couldn't read a)
```

Another example is the concurrent evaluation of `Futures`. If we have several long-running independent tasks, it makes sense to execute them concurrently. However, monadic comprehension only allows us to run them in sequence. `map` and `flatMap` aren’t quite capable of capturing what we want because they make the assumption that each computation is *dependent* on the previous one:

```scala
// context2 is dependent on value1:
context1.flatMap(value1 => context2)
```

The calls to `parseInt` and `Future.apply` above are *independent* of one another, but `map` and `flatMap` can’t exploit this. We need a weaker construct—one that doesn’t guarantee sequencing—to achieve the result we want. In this chapter we will look at two type classes that support this pattern:

- `Semigroupal` encompasses the notion of composing pairs of contexts. Cats provides a [`cats.syntax.apply`](http://typelevel.org/cats/api/cats/syntax/package$$semigroupal$) module that makes use of `Semigroupal` and `Functor` to allow users to sequence functions with multiple arguments.
- `Applicative` extends `Semigroupal` and `Functor`. It provides a way of applying functions to parameters within a context. `Applicative` is the source of the `pure` method we introduced in Chapter 4.

Applicatives are often formulated in terms of function application, instead of the semigroupal formulation that is emphasised in Cats. This alternative formulation provides a link to other libraries and languages such as Scalaz and Haskell. We’ll take a look at different formulations of Applicative, as well as the relationships between `Semigroupal`, `Functor`, `Applicative`, and `Monad`, towards the end of the chapter.

## 6.1 Semigroupal

[`cats.Semigroupal`](http://typelevel.org/cats/api/cats/kernel/Semigroupal.html) is a type class that allows us to combine contexts [^9]. If we have two objects of type `F[A]` and `F[B]`, a `Semigroupal[F]` allows us to combine them to form an `F[(A, B)]`. Its definition in Cats is:

```scala
trait Semigroupal[F[_]] {
  def product[A, B](fa: F[A], fb: F[B]): F[(A, B)]
}
```

As we discussed at the beginning of this chapter, the parameters `fa` and `fb` are independent of one another: we can compute them in either order before passing them to `product`. This is in contrast to `flatMap`, which imposes a strict order on its parameters. This gives us more freedom when defining instances of `Semigroupal` than we get when defining `Monads`.

### 6.1.1 Joining Two Contexts

While `Semigroup` allows us to join values, `Semigroupal` allows us to join contexts. Let’s join some `Options` as an example:

```scala
import cats.Semigroupal
import cats.instances.option._ // for Semigroupal

Semigroupal[Option].product(Some(123), Some("abc"))
// res0: Option[(Int, String)] = Some((123,abc))
```

If both parameters are instances of `Some`, we end up with a tuple of the values within. If either parameter evaluates to `None`, the entire result is `None`:

```scala
Semigroupal[Option].product(None, Some("abc"))
// res1: Option[(Nothing, String)] = None

Semigroupal[Option].product(Some(123), None)
// res2: Option[(Int, Nothing)] = None
```

The companion object for `Semigroupal` defines a set of methods on top of `product`. For example, the methods `tuple2` through `tuple22` generalise `product` to different arities:

```scala
import cats.instances.option._ // for Semigroupal

Semigroupal.tuple3(Option(1), Option(2), Option(3))
// res3: Option[(Int, Int, Int)] = Some((1,2,3))

Semigroupal.tuple3(Option(1), Option(2), Option.empty[Int])
// res4: Option[(Int, Int, Int)] = None
```

The methods `map2` through `map22` apply a user-specified function to the values inside 2 to 22 contexts:

```scala
Semigroupal.map3(Option(1), Option(2), Option(3))(_ + _ + _)
// res5: Option[Int] = Some(6)

Semigroupal.map2(Option(1), Option.empty[Int])(_ + _)
// res6: Option[Int] = None
```

There are also methods `contramap2` through `contramap22` and `imap2` through `imap22`, that require instances of `Contravariant` and `Invariant` respectively.

## 6.2 Apply Syntax

Cats provides a convenient *apply syntax* that provides a shorthand for the methods described above. We import the syntax from [`cats.syntax.apply`](http://typelevel.org/cats/api/cats/syntax/package$$semigroupal$). Here’s an example:

```scala
import cats.instances.option._ // for Semigroupal
import cats.syntax.apply._     // for tupled and mapN
```

The `tupled` method is implicitly added to the tuple of `Options`. It uses the `Semigroupal` for `Option` to zip the values inside the `Options`, creating a single `Option` of a tuple:

```scala
(Option(123), Option("abc")).tupled
// res7: Option[(Int, String)] = Some((123,abc))
```

We can use the same trick on tuples of up to 22 values. Cats defines a separate `tupled` method for each arity:

```scala
(Option(123), Option("abc"), Option(true)).tupled
// res8: Option[(Int, String, Boolean)] = Some((123,abc,true))
```

In addition to `tupled`, Cats’ apply syntax provides a method called `mapN` that accepts an implicit `Functor` and a function of the correct arity to combine the values:

```scala
case class Cat(name: String, born: Int, color: String)

(
  Option("Garfield"),
  Option(1978),
  Option("Orange & black")
).mapN(Cat.apply)
// res9: Option[Cat] = Some(Cat(Garfield,1978,Orange & black))
```

Internally `mapN` uses the `Semigroupal` to extract the values from the `Option` and the `Functor` to apply the values to the function.

It’s nice to see that this syntax is type checked. If we supply a function that accepts the wrong number or types of parameters, we get a compile error:

```scala
val add: (Int, Int) => Int = (a, b) => a + b
// add: (Int, Int) => Int = <function2>

(Option(1), Option(2), Option(3)).mapN(add)
// <console>:27: error: type mismatch;
//  found   : (Int, Int) => Int
//  required: (Int, Int, Int) => ?
//        (Option(1), Option(2), Option(3)).mapN(add)
//                                               ^

(Option("cats"), Option(true)).mapN(add)
// <console>:27: error: type mismatch;
//  found   : (Int, Int) => Int
//  required: (String, Boolean) => ?
//        (Option("cats"), Option(true)).mapN(add)
//                                            ^
```

### 6.2.1 Fancy Functors and Apply Syntax

Apply syntax also has `contramapN` and `imapN` methods that accept [Contravariant](https://books.underscore.io/scala-with-cats/scala-with-cats.html#contravariant) and [Invariant](https://books.underscore.io/scala-with-cats/scala-with-cats.html#invariant) functors. For example, we can combine `Monoids` using `Invariant`. Here’s an example:

```scala
import cats.Monoid
import cats.instances.int._        // for Monoid
import cats.instances.invariant._  // for Semigroupal
import cats.instances.list._       // for Monoid
import cats.instances.string._     // for Monoid
import cats.syntax.apply._         // for imapN

case class Cat(
  name: String,
  yearOfBirth: Int,
  favoriteFoods: List[String]
)

val tupleToCat: (String, Int, List[String]) => Cat =
  Cat.apply _

val catToTuple: Cat => (String, Int, List[String]) =
  cat => (cat.name, cat.yearOfBirth, cat.favoriteFoods)

implicit val catMonoid: Monoid[Cat] = (
  Monoid[String],
  Monoid[Int],
  Monoid[List[String]]
).imapN(tupleToCat)(catToTuple)
```

Our `Monoid` allows us to create “empty” `Cats`, and add `Cats` together using the syntax from Chapter 2:

```scala
import cats.syntax.semigroup._ // for |+|

val garfield   = Cat("Garfield", 1978, List("Lasagne"))
val heathcliff = Cat("Heathcliff", 1988, List("Junk Food"))

garfield |+| heathcliff
// res17: Cat = Cat(GarfieldHeathcliff,3966,List(Lasagne, Junk Food))
```

## 6.3 Semigroupal Applied to Different Types

`Semigroupal` doesn’t always provide the behaviour we expect, particularly for types that also have instances of `Monad`. We have seen the behaviour of the `Semigroupal` for `Option`. Let’s look at some examples for other types.

**Future**

The semantics for `Future` provide parallel as opposed to sequential execution:

```scala
import cats.Semigroupal
import cats.instances.future._ // for Semigroupal
import scala.concurrent._
import scala.concurrent.duration._
import scala.concurrent.ExecutionContext.Implicits.global
import scala.language.higherKinds

val futurePair = Semigroupal[Future].
  product(Future("Hello"), Future(123))

Await.result(futurePair, 1.second)
// res1: (String, Int) = (Hello,123)
```

The two `Futures` start executing the moment we create them, so they are already calculating results by the time we call `product`. We can use apply syntax to zip fixed numbers of `Futures`:

```scala
import cats.syntax.apply._ // for mapN

case class Cat(
  name: String,
  yearOfBirth: Int,
  favoriteFoods: List[String]
)

val futureCat = (
  Future("Garfield"),
  Future(1978),
  Future(List("Lasagne"))
).mapN(Cat.apply)

Await.result(futureCat, 1.second)
// res4: Cat = Cat(Garfield,1978,List(Lasagne))
```

**List**

Combining `Lists` with `Semigroupal` produces some potentially unexpected results. We might expect code like the following to *zip* the lists, but we actually get the cartesian product of their elements:

```scala
import cats.Semigroupal
import cats.instances.list._ // for Semigroupal

Semigroupal[List].product(List(1, 2), List(3, 4))
// res5: List[(Int, Int)] = List((1,3), (1,4), (2,3), (2,4))
```

This is perhaps surprising. Zipping lists tends to be a more common operation. We’ll see why we get this behaviour in a moment.

**Either**

We opened this chapter with a discussion of fail-fast versus accumulating error-handling. We might expect `product` applied to `Either` to accumulate errors instead of fail fast. Again, perhaps surprisingly, we find that `product` implements the same fail-fast behaviour as `flatMap`:

```scala
import cats.instances.either._ // for Semigroupal

type ErrorOr[A] = Either[Vector[String], A]

Semigroupal[ErrorOr].product(
  Left(Vector("Error 1")),
  Left(Vector("Error 2"))
)
// res7: ErrorOr[(Nothing, Nothing)] = Left(Vector(Error 1))
```

In this example `product` sees the first failure and stops, even though it is possible to examine the second parameter and see that it is also a failure.

### 6.3.1 Semigroupal Applied to Monads

The reason for the surprising results for `List` and `Either` is that they are both monads. To ensure consistent semantics, Cats’ `Monad` (which extends `Semigroupal`) provides a standard definition of `product` in terms of `map` and `flatMap`. This gives what we might think of as unexpected and less useful behaviour for a number of data types. The consistency of semantics is important for higher level abstractions, but we don’t know about those yet.

Even our results for `Future` are a trick of the light. `flatMap` provides sequential ordering, so `product` provides the same. The parallel execution we observe occurs because our constituent `Futures` start running before we call `product`. This is equivalent to the classic create-then-flatMap pattern:

```scala
val a = Future("Future 1")
val b = Future("Future 2")

for {
  x <- a
  y <- b
} yield (x, y)
```

So why bother with `Semigroupal` at all? The answer is that we can create useful data types that have instances of `Semigroupal` (and `Applicative`) but not `Monad`. This frees us to implement `product` in different ways. We’ll examine this further in a moment when we look at an alternative data type for error handling.

#### 6.3.1.1 Exercise: The Product of Monads

Implement `product` in terms of `flatMap`:

```scala
import cats.Monad

def product[M[_]: Monad, A, B](x: M[A], y: M[B]): M[(A, B)] =
  ???
```

We can implement `product` in terms of `map` and `flatMap` like so:

```scala
import cats.syntax.flatMap._ // for flatMap
import cats.syntax.functor._ // for map

def product[M[_]: Monad, A, B](x: M[A], y: M[B]): M[(A, B)] =
  x.flatMap(a => y.map(b => (a, b)))
```

Unsurprisingly, this code is equivalent to a for comprehension:

```scala
def product[M[_]: Monad, A, B](x: M[A], y: M[B]): M[(A, B)] =
  for {
    a <- x
    b <- y
  } yield (a, b)
```

The semantics of `flatMap` are what give rise to the behaviour for `List` and `Either`:

```scala
import cats.instances.list._ // for Semigroupal

product(List(1, 2), List(3, 4))
// res12: List[(Int, Int)] = List((1,3), (1,4), (2,3), (2,4))

type ErrorOr[A] = Either[Vector[String], A]

product[ErrorOr, Int, Int](
  Left(Vector("Error 1")),
  Left(Vector("Error 2"))
)
// res13: ErrorOr[(Int, Int)] = Left(Vector(Error 1))
```

## 6.4 Validated

By now we are familiar with the fail-fast error handling behaviour of `Either`. Furthermore, because `Either` is a monad, we know that the semantics of `product` are the same as those for `flatMap`. In fact, it is impossible for us to design a monadic data type that implements error accumulating semantics without breaking the consistency of these two methods.

Fortunately, Cats provides a data type called `Validated` that has an instance of `Semigroupal` but *no* instance of `Monad`. The implementation of `product` is therefore free to accumulate errors:

```scala
import cats.Semigroupal
import cats.data.Validated
import cats.instances.list._ // for Monoid

type AllErrorsOr[A] = Validated[List[String], A]

Semigroupal[AllErrorsOr].product(
  Validated.invalid(List("Error 1")),
  Validated.invalid(List("Error 2"))
)
// res1: AllErrorsOr[(Nothing, Nothing)] = Invalid(List(Error 1, Error 2))
```

`Validated` complements `Either` nicely. Between the two we have support for both of the common types of error handling: fail-fast and accumulating.

### 6.4.1 Creating Instances of Validated

`Validated` has two subtypes, `Validated.Valid` and `Validated.Invalid`, that correspond loosely to `Right` and `Left`. There are a lot of ways to create instances of these types. We can create them directly using their `apply` methods:

```scala
val v = Validated.Valid(123)
// v: cats.data.Validated.Valid[Int] = Valid(123)

val i = Validated.Invalid(List("Badness"))
// i: cats.data.Validated.Invalid[List[String]] = Invalid(List(Badness))
```

However, it is often easier to use the `valid` and `invalid` smart constructors, which widen the return type to `Validated`:

```scala
val v = Validated.valid[List[String], Int](123)
// v: cats.data.Validated[List[String],Int] = Valid(123)

val i = Validated.invalid[List[String], Int](List("Badness"))
// i: cats.data.Validated[List[String],Int] = Invalid(List(Badness))
```

As a third option we can import the `valid` and `invalid` extension methods from `cats.syntax.validated`:

```scala
import cats.syntax.validated._ // for valid and invalid

123.valid[List[String]]
// res2: cats.data.Validated[List[String],Int] = Valid(123)

List("Badness").invalid[Int]
// res3: cats.data.Validated[List[String],Int] = Invalid(List(Badness))
```

As a fourth option we can use `pure` and `raiseError` from [`cats.syntax.applicative`](http://typelevel.org/cats/api/cats/syntax/package$$applicative$) and [`cats.syntax.applicativeError`](http://typelevel.org/cats/api/cats/syntax/package$$applicativeError$) respectively:

```scala
import cats.syntax.applicative._      // for pure
import cats.syntax.applicativeError._ // for raiseError

type ErrorsOr[A] = Validated[List[String], A]

123.pure[ErrorsOr]
// res5: ErrorsOr[Int] = Valid(123)

List("Badness").raiseError[ErrorsOr, Int]
// res6: ErrorsOr[Int] = Invalid(List(Badness))
```

Finally, there are helper methods to create instances of `Validated` from different sources. We can create them from `Exceptions`, as well as instances of `Try`, `Either`, and `Option`:

```scala
Validated.catchOnly[NumberFormatException]("foo".toInt)
// res7: cats.data.Validated[NumberFormatException,Int] = Invalid(java.lang.NumberFormatException: For input string: "foo")

Validated.catchNonFatal(sys.error("Badness"))
// res8: cats.data.Validated[Throwable,Nothing] = Invalid(java.lang.RuntimeException: Badness)

Validated.fromTry(scala.util.Try("foo".toInt))
// res9: cats.data.Validated[Throwable,Int] = Invalid(java.lang.NumberFormatException: For input string: "foo")

Validated.fromEither[String, Int](Left("Badness"))
// res10: cats.data.Validated[String,Int] = Invalid(Badness)

Validated.fromOption[String, Int](None, "Badness")
// res11: cats.data.Validated[String,Int] = Invalid(Badness)
```

### 6.4.2 Combining Instances of Validated

We can combine instances of `Validated` using any of the methods or syntax described for `Semigroupal` above.

All of these techniques require an instance of `Semigroupal` to be in scope. As with `Either`, we need to fix the error type to create a type constructor with the correct number of parameters for `Semigroupal`:

```scala
type AllErrorsOr[A] = Validated[String, A]
```

`Validated` accumulates errors using a `Semigroup`, so we need one of those in scope to summon the `Semigroupal`. If no `Semigroup` is visible at the call site, we get an annoyingly unhelpful compilation error:

```scala
Semigroupal[AllErrorsOr]
// <console>:28: error: could not find implicit value for parameter instance: cats.Semigroupal[AllErrorsOr]
//        Semigroupal[AllErrorsOr]
//                   ^
```

Once we import a `Semigroup` for the error type, everything works as expected:

```scala
import cats.instances.string._ // for Semigroup

Semigroupal[AllErrorsOr]
// res13: cats.Semigroupal[AllErrorsOr] = cats.data.ValidatedInstances$$anon$1@3e486304
```

As long as the compiler has all the implicits in scope to summon a `Semigroupal` of the correct type, we can use apply syntax or any of the other `Semigroupal` methods to accumulate errors as we like:

```scala
import cats.syntax.apply._ // for tupled

(
  "Error 1".invalid[Int],
  "Error 2".invalid[Int]
).tupled
// res14: cats.data.Validated[String,(Int, Int)] = Invalid(Error 1Error 2)
```

As you can see, `String` isn’t an ideal type for accumulating errors. We commonly use `Lists` or `Vectors` instead:

```scala
import cats.instances.vector._ // for Semigroupal

(
  Vector(404).invalid[Int],
  Vector(500).invalid[Int]
).tupled
// res15: cats.data.Validated[scala.collection.immutable.Vector[Int],(Int, Int)] = Invalid(Vector(404, 500))
```

The `cats.data` package also provides the [`NonEmptyList`](http://typelevel.org/cats/api/cats/data/NonEmptyList.html) and [`NonEmptyVector`](http://typelevel.org/cats/api/cats/data/NonEmptyVector.html) types that prevent us failing without at least one error:

```scala
import cats.data.NonEmptyVector

(
  NonEmptyVector.of("Error 1").invalid[Int],
  NonEmptyVector.of("Error 2").invalid[Int]
).tupled
// res16: cats.data.Validated[cats.data.NonEmptyVector[String],(Int, Int)] = Invalid(NonEmptyVector(Error 1, Error 2))
```

### 6.4.3 Methods of Validated

`Validated` comes with a suite of methods that closely resemble those available for `Either`, including the methods from [`cats.syntax.either`](http://typelevel.org/cats/api/cats/syntax/package$$either$). We can use `map`, `leftMap`, and `bimap` to transform the values inside the valid and invalid sides:

```scala
123.valid.map(_ * 100)
// res17: cats.data.Validated[Nothing,Int] = Valid(12300)

"?".invalid.leftMap(_.toString)
// res18: cats.data.Validated[String,Nothing] = Invalid(?)

123.valid[String].bimap(_ + "!", _ * 100)
// res19: cats.data.Validated[String,Int] = Valid(12300)

"?".invalid[Int].bimap(_ + "!", _ * 100)
// res20: cats.data.Validated[String,Int] = Invalid(?!)
```

We can’t `flatMap` because `Validated` isn’t a monad. However, Cats does provide a stand-in for `flatMap` called `andThen`. The type signature of `andThen` is identical to that of `flatMap`, but it has a different name because it is not a lawful implementation with respect to the monad laws:

```scala
32.valid.andThen { a =>
  10.valid.map { b =>
    a + b
  }
}
// res21: cats.data.Validated[Nothing,Int] = Valid(42)
```

If we want to do more than just `flatMap`, we can convert back and forth between `Validated` and `Either` using the `toEither` and `toValidated` methods. Note that `toValidated` comes from \[`cats.syntax.either`\]:

```scala
import cats.syntax.either._ // for toValidated
// import cats.syntax.either._

"Badness".invalid[Int]
// res22: cats.data.Validated[String,Int] = Invalid(Badness)

"Badness".invalid[Int].toEither
// res23: Either[String,Int] = Left(Badness)

"Badness".invalid[Int].toEither.toValidated
// res24: cats.data.Validated[String,Int] = Invalid(Badness)
```

As with `Either`, we can use the `ensure` method to fail with a specified error if a predicate does not hold:

```scala
// 123.valid[String].ensure("Negative!")(_ > 0)
```

Finally, we can call `getOrElse` or `fold` to extract values from the `Valid` and `Invalid` cases:

```scala
"fail".invalid[Int].getOrElse(0)
// res26: Int = 0

"fail".invalid[Int].fold(_ + "!!!", _.toString)
// res27: String = fail!!!
```

### 6.4.4 Exercise: Form Validation

Let’s get used to `Validated` by implementing a simple HTML registration form. We receive request data from the client in a `Map[String, String]` and we want to parse it to create a `User` object:

```scala
case class User(name: String, age: Int)
```

Our goal is to implement code that parses the incoming data enforcing the following rules:

- the name and age must be specified;
- the name must not be blank;
- the age must be a valid non-negative integer.

If all the rules pass our parser we should return a `User`. If any rules fail we should return a `List` of the error messages.

To implement this example we’ll need to combine rules in sequence and in parallel. We’ll use `Either` to combine computations in sequence using fail-fast semantics, and `Validated` to combine them in parallel using accumulating semantics.

Let’s start with some sequential combination. We’ll define two methods to read the `"name"` and `"age"` fields:

- `readName` will take a `Map[String, String]` parameter, extract the `"name"` field, check the relevant validation rules, and return an `Either[List[String], String]`.
- `readAge` will take a `Map[String, String]` parameter, extract the `"age"` field, check the relevant validation rules, and return an `Either[List[String], Int]`.

We’ll build these methods up from smaller building blocks. Start by defining a method `getValue` that reads a `String` from the `Map` given a field name.

We’ll be using `Either` and `Validated` so we’ll start with some imports:

```scala
import cats.data.Validated

type FormData = Map[String, String]
type FailFast[A] = Either[List[String], A]
type FailSlow[A] = Validated[List[String], A]
```

The `getValue` rule extracts a `String` from the form data. We’ll be using it in sequence with rules for parsing `Ints` and checking values, so we’ll define it to return an `Either`:

```scala
def getValue(name: String)(data: FormData): FailFast[String] =
  data.get(name).
    toRight(List(s"$name field not specified"))
```

We can create and use an instance of `getValue` as follows:

```scala
val getName = getValue("name") _
// getName: FormData => FailFast[String] = <function1>

getName(Map("name" -> "Dade Murphy"))
// res29: FailFast[String] = Right(Dade Murphy)
```

In the event of a missing field, our instance returns an error message containing an appropriate field name:

```scala
getName(Map())
// res30: FailFast[String] = Left(List(name field not specified))
```

Next define a method `parseInt` that consumes a `String` and parses it as an `Int`.

We’ll use `Either` again here. We use `Either.catchOnly` to consume the `NumberFormatException` from `toInt`, and we use `leftMap` to turn it into an error message:

```scala
import cats.syntax.either._ // for catchOnly

type NumFmtExn = NumberFormatException

def parseInt(name: String)(data: String): FailFast[Int] =
  Either.catchOnly[NumFmtExn](data.toInt).
    leftMap(_ => List(s"$name must be an integer"))
```

Note that our solution accepts an extra parameter to name the field we’re parsing. This is useful for creating better error messages, but it’s fine if you leave it out in your code.

If we provide valid input, `parseInt` converts it to an `Int`:

```scala
parseInt("age")("11")
// res33: FailFast[Int] = Right(11)
```

If we provide erroneous input, we get a useful error message:

```scala
parseInt("age")("foo")
// res34: FailFast[Int] = Left(List(age must be an integer))
```

Next implement the validation checks: `nonBlank` to check `Strings`, and `nonNegative` to check `Ints`.

These definitions use the same patterns as above:

```scala
def nonBlank(name: String)(data: String): FailFast[String] =
  Right(data).
    ensure(List(s"$name cannot be blank"))(_.nonEmpty)

def nonNegative(name: String)(data: Int): FailFast[Int] =
  Right(data).
    ensure(List(s"$name must be non-negative"))(_ >= 0)
```

Here are some examples of use:

```scala
nonBlank("name")("Dade Murphy")
// res36: FailFast[String] = Right(Dade Murphy)

nonBlank("name")("")
// res37: FailFast[String] = Left(List(name cannot be blank))

nonNegative("age")(11)
// res38: FailFast[Int] = Right(11)

nonNegative("age")(-1)
// res39: FailFast[Int] = Left(List(age must be non-negative))
```

Now combine `getValue`, `parseInt`, `nonBlank` and `nonNegative` to create `readName` and `readAge`:

We use `flatMap` to combine the rules sequentially:

```scala
def readName(data: FormData): FailFast[String] =
  getValue("name")(data).
    flatMap(nonBlank("name"))

def readAge(data: FormData): FailFast[Int] =
  getValue("age")(data).
    flatMap(nonBlank("age")).
    flatMap(parseInt("age")).
    flatMap(nonNegative("age"))
```

The rules pick up all the error cases we’ve seen so far:

```scala
readName(Map("name" -> "Dade Murphy"))
// res41: FailFast[String] = Right(Dade Murphy)

readName(Map("name" -> ""))
// res42: FailFast[String] = Left(List(name cannot be blank))

readName(Map())
// res43: FailFast[String] = Left(List(name field not specified))

readAge(Map("age" -> "11"))
// res44: FailFast[Int] = Right(11)

readAge(Map("age" -> "-1"))
// res45: FailFast[Int] = Left(List(age must be non-negative))

readAge(Map())
// res46: FailFast[Int] = Left(List(age field not specified))
```

Finally, use a `Semigroupal` to combine the results of `readName` and `readAge` to produce a `User`. Make sure you switch from `Either` to `Validated` to accumulate errors.

We can do this by switching from `Either` to `Validated` and using apply syntax:

```scala
import cats.instances.list._ // for Semigroupal
import cats.syntax.apply._   // for mapN

def readUser(data: FormData): FailSlow[User] =
  (
    readName(data).toValidated,
    readAge(data).toValidated
  ).mapN(User.apply)

readUser(Map("name" -> "Dave", "age" -> "37"))
// res48: FailSlow[User] = Valid(User(Dave,37))

readUser(Map("age" -> "-1"))
// res49: FailSlow[User] = Invalid(List(name field not specified, age must be non-negative))
```

The need to switch back and forth between `Either` and `Validated` is annoying. The choice of whether to use `Either` or `Validated` as a default is determined by context. In application code, we typically find areas that favour accumulating semantics and areas that favour fail-fast semantics. We pick the data type that best suits our need and switch to the other as necessary in specific situations.

## 6.5 Apply and Applicative

Semigroupals aren’t mentioned frequently in the wider functional programming literature. They provide a subset of the functionality of a related type class called an *applicative functor* (“applicative” for short).

`Semigroupal` and `Applicative` effectively provide alternative encodings of the same notion of joining contexts. Both encodings are introduced in the [same 2008 paper](http://www.staff.city.ac.uk/~ross/papers/Applicative.html) by Conor McBride and Ross Paterson [^10].

Cats models applicatives using two type classes. The first, [`cats.Apply`](http://typelevel.org/cats/api/cats/Apply.html), extends `Semigroupal` and `Functor` and adds an `ap` method that applies a parameter to a function within a context. The second, [`cats.Applicative`](http://typelevel.org/cats/api/cats/Applicative.html), extends `Apply`, adds the `pure` method introduced in Chapter 4. Here’s a simplified definition in code:

```scala
trait Apply[F[_]] extends Semigroupal[F] with Functor[F] {
  def ap[A, B](ff: F[A => B])(fa: F[A]): F[B]

  def product[A, B](fa: F[A], fb: F[B]): F[(A, B)] =
    ap(map(fa)(a => (b: B) => (a, b)))(fb)
}

trait Applicative[F[_]] extends Apply[F] {
  def pure[A](a: A): F[A]
}
```

Breaking this down, the `ap` method applies a parameter `fa` to a function `ff` within a context `F[_]`. The `product` method from `Semigroupal` is defined in terms of `ap` and `map`.

Don’t worry too much about the implementation of `product` —it’s difficult to read and the details aren’t particuarly important. The main point is that there is a tight relationship between `product`, `ap`, and `map` that allows any one of them to be defined in terms of the other two.

`Applicative` also introduces the `pure` method. This is the same `pure` we saw in `Monad`. It constructs a new applicative instance from an unwrapped value. In this sense, `Applicative` is related to `Apply` as `Monoid` is related to `Semigroup`.

### 6.5.1 The Hierarchy of Sequencing Type Classes

With the introduction of `Apply` and `Applicative`, we can zoom out and see a whole family of type classes that concern themselves with sequencing computations in different ways. Figure 10 shows the relationship between the type classes covered in this book [^11].

![Figure 10: Monad type class hierarchy](data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAApQAAAEYCAYAAADiVWYCAAAAAXNSR0IArs4c6QAAM7xJREFUeAHt3Qm8TeX6wPHncMxRmUr8DSFDuIYGIZIGaaKQoaKUoiSly9VIJQ3oflLSpG5RKnNdQ+WiOYrmUWQmucaO+f2v573tbe9z9nGmPazhtz6fY6+9hnf4PqvTs9+13n3ShAUBBJIpYJJZGXXlKJCW4xF5O4D45s0r0UfHO76Jbi/lI+BZgXTPtpyGI+BRAWPIOdwQurS0xOQaxNcN0RVJVHzd0TtagYD7BAq5r0m0CAEEEEAAAQQQQMBLAiSUXooWbUUAAQQQQAABBFwoQELpwqDQJAQQQAABBBBAwEsCJJReihZtRQABBBBAAAEEXChAQunCoNAkBBBAAAEEEEDASwIklF6KFm1FAAEEEEAAAQRcKEBC6cKg0CQEEEAAAQQQQMBLAiSUXooWbUUAAQQQQAABBFwoQELpwqDQJAQQQAABBBBAwEsCJJReihZtRQABBBBAAAEEXChAQunCoNAkBAoisH37djl06FBBioj7uZs2bZJ9+/bFvVwKRAABBBBwhwAJpTviQCsQKJDAli1b5JprrpHKlSvLMcccI2XKlJF27drJl19+WaByZ86cWaDz9eSMjAw58cQTZeDAgQUuiwIOC4wZM8b+vWr9m9WRP+eee+7hgxKwtnz5cvntt98SUDJFIoCAlwXSvdx42o4AAiJr1qyRZs2ayXHHHSfPPvusNGrUSHbu3CkTJ06UwYMHyzvvvJMvJh3l7NKli+zdu9cmLPkqxDmpRIkScuedd0rr1q3zWwTnZSNQrly5LB8aihcvns3R8dn88MMPS8eOHaVatWrxKZBSEEDAFwIklL4II50IssCQIUPsqOSnn34qJUuWDFM88sgj4fX8rGzYsEH279+fn1OznDNs2LAs29hQcIFChQrZUemCl5T7EhidzL0VRyIQJAFueQcp2vTVdwJ//PGHvPrqqzJixIioZDJzRw8cOCCjRo2SOnXqSKlSpaRNmzayatUqe9i8efPksssuk7feekvq1q0rNWrUkI8++ki6du1q9+ux+qMjlbpMmzZNmjRpIieccIKceuqpsmjRIrtd/9F26MiV/lx66aWiSakubdu2lZdfftmu59QWHRV94YUXpEGDBjZR7tOnj+g5LLkXeOKJJ6RTp05RJ5xzzjny4osv2m0DBgyQp556Sm688UapVKmSVK1aVV555ZXw8Rpr/aCi10LFihXlwgsvlJ9++smOTOot7+HDh9trQq8dXX799Vcbbz22SpUq0q9fP9mxY4fdF+v6sjv4BwEEEEAAAQTyLWDiuSxYsMA4LTHOqNERi9X9t99+u3FujxvneUtz/vnnm8svv9yeM2PGDOM8d2kuuugi49weN59//rlxEgrz5ptvhstevXq1cW6Bm//85z/GuYVttF59/9lnnxkniTAbN260+8qXL2+cCTi23MWLF5vdu3fb9Xr16pnx48fb9ZzaUrhwYTNy5Eizbds2s2TJEuMkwMZJhOy58fxH3fIdxexPjGcTj1jW6NGjzdFHH23mzp0b9XPw4EHz4IMPmpYtW0ad37BhQzNu3Di7rUePHsZ53tY4yZ6N0UMPPWScW+XG+YBi9998883G+dBgnA8dNs5z5syx19i6detMhQoVzJNPPmn0mtD4/vnnn6Z69epm6NChxnle1l4TrVq1Ms5tcVtWrOsrqmEJepOg+GYfefYggAACCCCQRIG4/u9z1qxZNunbvHlznsp1nq+0SYCepP/DL1asmMlchiaEjotNKEKFO6OWpn379uaTTz4J/zjPb5rXXnvNLFy40CYlzoipTUhD5+hrZEIZuV3XM7dFk9vIpUOHDsaZ0BO5KS7r2rcExD0ubctNIZpQpqenG2eUOOpHPwzkJqHs27dvuBrnmVvjTOwxH3zwgXFGg+31MHv27PD+yJXjjz/exju0TT94HHvsscZ5PCK0yYSuy/Xr12d7fYUPTtBKguKbgEuGIhHwhwDPUPojjvQioAInn3yy7flXX31lZ3UficEZVZRJkybJypUrxRlRjPoaH50444w8Hel0u2/t2rXiJJ8yffr08LF6K7VWrVp2YtDYsWPlvvvukxtuuMHOOn/00UelSJEi4WNDK0dqS+iY0KvOWOcrh0Ia0a9OIifOKHH0xny8O+qoo+zEK3XWa0NveevM/Nwsej3pbW4nuQ0fftppp9n10GMVub2+wgWwggACnhM4/BvAc02nwQggoM+4nX766fbZxbPPPjvLbGxn8Mdu02cSH3vsMfsMnT73OHXq1Hx9jU/NmjXts5r6PGasRZ/J0x/ntrlcfPHF4txmFX0GMnKJV1siy2Q9WkCTeOd2dPTGXL7TbwsoWrSo/Wqg+vXr53iWPn+pz8o6t9rFeVzBHv/FF1/YV93njHznWAYHIICA9wWYlOP9GNKDAAvo9w8+/fTTsmzZMtGRQue2s/0f+HfffWcTxtB3Ejq3r6VFixaiI0c6wWX+/Pk5qoVGLHVWr45a6XL99dfbyTWhiTi7du0S53k60clBzvN1snTpUnucfnVR2bJl7fdh2g0R/+SnLRGns5oLAR251lFr5xlU+yX3b7zxhqxYsSIXZ4odaXSesZT7779f/vvf/9pzdGKNfkjQRa8L5/lJO+nGeX5SLrjgApuA6rcK6AcYnbyj35F53nnnJX0Gum0g/yCAQEoESChTwk6lCMRPoHHjxva7CHX2ts7s1REmHa3Uv04zefJkW5HegtYvKW/atKn9PshTTjklPJqUXUt0xrfO1Haef7QzevW7Lc8880yZMGGC9OzZ0yaM+kXqmrToiJZ+H2bv3r1FR7X0dqkmsM7EnyzF56ctWQphwxEFNMnTpLB58+Z2Nv7HH39sZ2of8aSInfrowv/93//ZH53Nr8mifkDQxZmwY5NNZyKO6IeD0qVLizNpx15fegter0fdFprVH1Esqwgg4GOBNB/3ja4h4EYBnYKQ0HY5s6Pt1+1krkRHJnWffhm2jmzmdtFRSH3GLvOif+JRk9jIZ+f0GE089cu1Yz07GSojv20JnR+P178Mcg+Ru0oTHt/cNeN/R+ltb33mNXOMcltG6NlV/cAQuezZs8eWmblc/atIGvfM2yPPTdZ6guKbrOZTDwKeE4j3L1PPAdBgBJIs4KqEI8l9d1V1CUo4iK9Lopyg+LqkdzQDAfcJcMvbfTGhRQgggAACCCCAgKcESCg9FS4aiwACCCCAAAIIuE+AhNJ9MaFFCCCAAAIIIICApwRIKD0VLhqLAAIIIIAAAgi4T4CE0n0xoUUIIIAAAggggICnBEgoPRUuGosAAggggAACCLhPgITSfTGhRQgggAACCCCAgKcESCg9FS4aiwACCCCAAAIIuE+AhNJ9MaFFCCCAAAIIIICApwRIKD0VLhqLAAIIIIAAAgi4T4CE0n0xoUUIeEJgxYoV9m+De6KxNBIBBBBAIKECJJQJ5aVwBPwrMHToUFm8eHGeO/j111/LN998k+fzOAEBBBBAwL0CJJTujQ0tQ8CXAjNmzBBNKlkQQAABBPwjQELpn1jSEwSOKHDmmWfK448/Lk2aNJGTTz5Zvv32W3t87969ZcqUKVK7dm3p37+/7NmzR66//nqpX7++nHTSSfLGG2+Ey73vvvukcuXK0rZtW/n555/t9rfeesueFzpIz503b559u2DBAmnatKmt8+qrr7b1PP300zJ8+HBp37596BRekySgifyVV14pXbp0kZo1a8rbb78t3bp1szHt0aOHGGNk7969MnDgQGnYsKFUq1ZNFi1aZFs3YcIEGTVqlHTo0MFuHzx4cJJaTTUIIIAAAgggkFnA+X92apbSpUub6dOn28rHjx9vLrroIrt+8cUXm3PPPdesWrXK7Nq1y4wYMcL07dvX7nNuTZuKFSvafU5yaOrUqWPWrVtnnKTDnHrqqWbmzJnGSThN9+7dw53q3Lmz3b59+3ZTqVIl88MPP9h9P/30k33t1auXmTx5cvj4VK04gTGZgxOH96nqTq7q/fzzz43zgcBs3rzZ/Pjjj6Z48eJmzpw5xvkQYerWrWvef/99k5GREb5ONL4tWrSwZY8ePdq0bNnSXiN6nTgJqVm6dGmu6k3FQQmKbxwuEYpAwJ8CjFD6M670CoGYAqFRwUsvvVScZCB8zIABA+yoU6lSpezooo5a6qIjmaeffrosXLhQ3n33XTs6dcIJJ0jRokXt8fagbP7R8vV8Jwm1R+gIKEvqBapUqSIVKlSwo88lS5aU5s2bS7FixcT5gCBr1qwRJ8mUjh07yoYNG6RIkSKyevXqcKNbtWoleo3oT7t27aKuofBBrCCAQCAF0gPZazqNQMAFnNHDKAFNHELLvn37bMIYeq/Jg25zRq5Ek5HcLnpOZLm5PY/jkidQqFAhSUtLsxUWLlzY3vLesmWL6AcKjXX16tXl0KFDMRuU+RqKeRAbEUAgMAKMUAYm1HQUAZGtW7dahtmzZ4tzKzMmiXNbU+bOnWv3adLg3Aa1o1g62vjRRx/Z7Zpc/vLLL3ZdR7u+++47u65JZGhES5/VXLZsWbjOjRs32mM0ydTnNFncKeA8jmCfedVnXbt27RrVyND1s2PHDjvD/4wzzojazxsEEAiuACOUwY09PQ+gwK233iorV66U/fv3y9SpU2MK3H333XLVVVfZiTeaNN5+++12goZO4pg0aZK9NVqjRo3wrWy9DVq+fHl7TK1atURviety3HHHyciRI0X360jX0UcfLS+++KK9nTpo0CBb/6xZs0RHyVjcI6Dx0gk6a9eutbfGNbahZcmSJfaxh+XLl0u/fv2kUaNGoV28IoBAwAX+d68j4Ah0H4EkCuj8hCRWd7iqMmXKiDMZw97i1Gfmclp0tq8+Kxm6JRo6PvMt8dB2HbUsUaJE6G34VfurCayWFVpCt8Mzlx3an4zXv+qO9+/AlMU3nmYaL/3RZyxDy5gxY+z1ox8S9DZ4erq7xyMSFN8QB68IIJBJwN2/ETI1lrcIIJB/AX0mTv8nm5tkUmvJ7rjIxDCyNbGSSd2vdWY+J/P7yHJYT72APpaQ+flX51sC7LO0OqLMqHLqY0QLEHCbQLw/nbutf7QHAbcJ+GIEy22o+WlPgkawiG9+gpGAcxIU3wS0lCIR8IcADy/5I470AgEEEEAAAQQQSJkACWXK6KkYAQQQQAABBBDwhwAJpT/iSC8QQAABBBBAAIGUCZBQpoyeihFAAAEEEEAAAX8IkFD6I470AgEEEEAAAQQQSJkACWXK6KkYAQQQQAABBBDwhwAJpT/iSC8QQAABBBBAAIGUCZBQpoyeihFAAAEEEEAAAX8IkFD6I470AgEEEEAAAQQQSJkACWXK6KkYAQQQQAABBBDwhwAJpT/iSC8QQAABBBBAAIGUCZBQpoyeihFAAAEEEEAAAX8IpPmjG/QCAc8IGM+0NBgNjffvQOLrrusm3vF1V+9oDQIIIIAAAgj8TyBjSu3WuyfX2pLxaq2zMMmfQMbrtdpYQ+c1fyVwFgIIIIAAAggg4HEBksr8B5BkMv92nIkAAggggAACPhMgqcx7QEkm827GGQgggAACCCDgcwGSytwHmGQy91YciQACCCCAAAIBEyCpzDngJJM5G3EEAggggAACCARcwCaVr9b6QxOngFNk6T7JZBYSNiCAAAIIIIAAArEFSJyyumCS1YQtCCCAAAIIIIDAEQVIoA7zYHHYgjUEEEAAAQQQQCBPAiRSIhjk6ZLhYAQQQAABBBBAIKtAkBOqIPc965XAFgQQQAABBBBAoAACQUysgtjnAlwinIoAAggggAACCOQsEKQEK0h9zTnyHIEAAggggAACCMRRIAiJVhD6GMdLgqIQQAABBBBAAIG8C/g54fJz3/Ieac5AAAEEEEAAAQQSKODHxMuPfUrgJUDRCCCAAAIIIIBAwQX8lID5qS8FjywlIIAAAggggAACSRTwQyLmhz4kMeRUhQACCCCAAAIIxF/AywmZl9se/0hSIgIIIIAAAgggkEIBLyZmXmxzCkNM1QgggAACCCCAQOIFvJSgeamtiY8cNSCAgNcF0rzeAdqPAAKuFjCubl3wGsfv/ODFnB4jkBSB9KTUQiUIIBBYAWPIKd0Q/LQ0ckk3xIE2IOBXgUJ+7Rj9QgABBBBAAAEEEEiOAAllcpypBQEEEEAAAQQQ8K0ACaVvQ0vHEEAAAQQQQACB5AiQUCbHmVoQQAABBBBAAAHfCpBQ+ja0dAwBBBBAAAEEEEiOAAllcpypBQEEEEAAAQQQ8K0ACaVvQ0vHEEAAAQQQQACB5AiQUCbHmVoQQAABBBBAAAHfCpBQ+ja0dAwBBBBAAAEEEEiOAAllcpypBQEEEEAAAQQQ8K0ACaVvQ0vHEEAgWQIffPCBrFmzJlnVUQ8CCCDgOgESSteFhAYhgEAiBFauXCmFChWSK664Iu7F9+3bV95+++24l0uBCCCAgFcESCi9EinaiQACBRJ47rnnpGbNmjJjxgzZvHlzgcriZAQQQACBaAESymgP3iGAgA8FDhw4IC+88IIMHjxYqlatKi+++KIPe0mXEEAAgdQJkFCmzp6aEUAgSQKzZs2SHTt2SPfu3eXaa6+VZ599Vowx4doHDBhgt91yyy1SqVIlqVy5sowfPz7X+0MHbt++XWrXri3vvvtuaJN9veaaa2TUqFFR23iDAAIIIIAAAgggkDsBJ29L/XLeeeeZ3r1724asX7/epKenGyfpCzesR48e5vjjjzdz5841+/btM9OmTTNpaWlm+fLl9pic9terV884Cag99rrrrjPnnHNOuOwVK1aYIkWKmFWrVoW3pWLFCdfhDDp3seMoBBBAAAEEEEDAFQKpyJ2i6vz1119tcujMxA5vv+SSS0yXLl3C7zVhdCbWhN/rSpMmTcwDDzxgt+W0PzKh/O6774wz+cd8/fXX9tzbbrvNdO7c2a6n8h/naiChdMV/EjQCAX8KpPuzW/QKAQQQ+J+A3t7W2d1PPfVU+Da2M0opX375pZ2cU7FixZhU5cuXl02bNsXcpxuz2+8kl3LBBRfI448/Lv/85z/ts5vMAM+WkR0IIOATARJKnwSSbiCAQFaB/fv324TupptuEuc2dNQB/fv3l4kTJ8qQIUOitusbncTz6aefyvnnn59lX2726+QfTSpr1Khhn6ls0aJFzHLYiAACCCCAAAIIIJCzQCrv8po333zTFCtWzGzZsiVLO+655x7jfI2QOXTokNFb2o0bNza///672bVrlxk+fLgpXry4cb6s3J6X0/7IW96hipo1a2afnZw8eXJoU0pfnVBxyzvn65UjEEAgnwLM8s4nHKchgID7BSZMmGBndpcrVy5LY/v06SN66/u9996z+0qVKiVnnXWWOJNz5Pnnn5fp06dLlSpVwufltD984F8rvXr1kuOOO06cZzUz7+I9Aggg4DuBNN/1iA4hgICbBHRUzk3tidmWnj17ylFHHSWagO7evVs0eYxcctofeWxo3ZlZLmeffbYMHTo0tCmlr86sda2f3/kpjQKVI+BfAZ6h9G9s6RkCCORDIHMymbmInPbr8cuWLZOPPvpIXnvttcyn8x4BBBDwpQAJpS/DSqcQQCAvAnr72/muyGxPyWl/5hMPHjxo/8Rj2bJlM+/iPQIIIOBLAW5/+DKsdAoB1wh44pa3a7QS2BBueScQl6IRQECYlMNFgAACCCCAAAIIIFAgARLKAvFxMgIIIIAAAggggAAJJdcAAggggAACCCCAQIEESCgLxMfJCCCAAAIIIIAAAiSUXAMIIIAAAggggAACBRIgoSwQHycjgAACCCCAAAIIkFByDSCAAAIIIIAAAggUSICEskB8nIwAAggggAACCCBAQsk1gAACCCCAAAIIIFAgARLKAvFxMgIIIIAAAggggAAJJdcAAggggAACCCCAQIEESCgLxMfJCCDgJ4G9e/fKwIEDpWHDhlKtWjVZtGiR7d6ECRNk1KhR0qFDB7t98ODBfuo2fUEAAQQQQAABBFwtYLy0ZGRkmOnTp9smz5w507Ro0cKujx492rRs2dLs2rXL/tSsWdMsXbrUS10zzlWiPywIIIBAQgQYoUwIK4UigIAXBYoXLy4dO3aUDRs2SJEiRWT16tXhbrRq1UpKlSplf9q1aydOQhnexwoCCCAQdIH0oAPQfwQQQCAksGXLFundu7dUqVJFqlevLocOHQrtinrdvn171HveIIAAAkEXYIQy6FcA/UcAgbDA5MmTpUmTJvL0009L165dw9t1ZevWrfb9jh07ZPHixXLGGWdE7ecNAgggEGQBRiiDHH36jgACUQJ6W7tHjx6ydu1aqVChgpQvXz68f8mSJXZSzvLly6Vfv37SqFGj8D5WEEAAgaALpAUdgP4jgEBCBXTiSkIriHfh+/fvF/0pWbJkuOgxY8bI5s2bZeTIkfY2eHq69z6Lp6XZX/f8zg9HlRUEEIingPd+K8az95SFAAIIZBLQyTj6E7mULl1a9u3bJ4UKFbI/kftYRwABBBAQ4dMqVwECCCRSwHMjlInESGXZjFCmUp+6EfC/AJNy/B9jeogAAggggAACCCRUgIQyobwUjgACCCCAAAII+F+AhNL/MaaHCCCAAAIIIIBAQgVIKBPKS+EIIIAAAggggID/BUgo/R9jeogAAggggAACCCRUgIQyobwUjgACCCCAAAII+F+AhNL/MaaHCCCAAAIIIIBAQgVIKBPKS+EIIIAAAggggID/BUgo/R9jeogAAggggAACCCRUgIQyobwUjgACCCCAAAII+F+AhNL/MaaHCCCAAAIIIIBAQgVIKBPKS+EIIIAAAggggID/BdL830V6iAACKRQwKaybqrMK8Ds/qwlbEEAAAQQQQACBwwIZU+tV+3Ny7b8f3uLONW1jxqt1q7uzdbQKAQQQyLsAt7zzbsYZCCDgQoGM12u1ObR3/+dp6eZTFzYvqklpheWTQ+bA0oxXa50VtYM3CCCAAAIIIIAAAqkR0GRy9+RaW/Q1NS3Ie60ZU2q3tm0mqcw7HmcggAACCCCAAALxFPBiMhnqP0llSIJXBBBAAAEEEEAgRQJeTiZDZCSVIQleEUAAAQQQQACBJAv4IZkMkZFUhiR4RQABBBBAAAEEkiTgp2QyRGaTyldr/aF9C23jFQEEEEAAAQQQQCABAn5MJkNMfu5bqI+8IoAAAggggAACKRUIQsIVhD6m9CKicgQQQAABBBAIrkCQEq0g9TW4VzQ9RwABBBBAAIGkCgQxwQpin5N6UVEZAggggAACCARHIMiJVZD7HpwrnJ4igAACCCCAQEIFSKhEMEjoJUbhCCCAAAIIIOBnARKpw9HF4rAFawgggAACCCCAQK4ESKCyMmGS1YQtCCCAAAIIIIBATAESp5gsdiM22duwBwEEEEAAAQQQsAIkTDlfCBjlbMQRCCCAAAIIIBBQARKl3Aceq9xbcSQCCCCAAAIIBESABCnvgcYs72acgQACCCCAAAI+FSAxyn9gscu/HWcigEB8BdLiWxylIYBADgImh/3sTq5AvH8HEt/kxi+n2uId35zqYz8CgRVID2zP6TgCKRIwhpwjRfRR1aalJSbXIL5RzCl7k6j4pqxDVIyAywUKubx9NA8BBBBAAAEEEEDA5QIklC4PEM1DAAEEEEAAAQTcLkBC6fYI0T4EEEAAAQQQQMDlAiSULg8QzUMAAQQQQAABBNwuQELp9gjRPgQQQAABBBBAwOUCJJQuDxDNQwABBBBAAAEE3C5AQun2CNE+BBBAAAEEEEDA5QIklC4PEM1DAAEEEEAAAQTcLkBC6fYI0T4EEEAAAQQQQMDlAiSULg8QzUMAAQQQQAABBNwuQELp9gjRPgSSLPDBBx/ImjVrbK0ZGRmyZcuWhLRg06ZNsm/fvoSUHfRCI2MYdAv6jwACyREgoUyOM7UgEFeBlStXSqFCheSKK66Ia7laWN++feXtt9+25fbu3Vvq1atX4DqWL18uv/32W7gcTVRPPPFEGThwYHgbK7kXaN68uejfqs7888wzz9hCImOYU6mZY6PHa/lNmjSRgwcPxjx9586dUrlyZenevXvM/WxEAIHgCZBQBi/m9NgHAs8995zUrFlTZsyYIZs3b05Yj6699lq56667Clz+ww8/LJ988km4nBIlSsidd94pPXv2DG9jJW8CvXr1krVr10b9XHnllXkrxDk6c2xCBWii+cILL4TeRr0++uijsn79+qhtvEEAgWALkFAGO/703oMCBw4csP+jHzx4sFStWlVefPHFhPXi/PPPj8soYuToZKixw4YNk1atWoXe8ppHgVKlStlRQh0pDP2ULFkyj6VI1Mhx5MktWrSQe+65R3bt2hW5WTZs2CBjxoyxo5hRO3iDAAKBFiChDHT46bwXBWbNmiU7duywtxt1BPHZZ58VY0y4KwMGDLDbbrnlFqlUqZJNNsaPHx/eX6dOHXn//ffl3HPPlTJlykizZs3kyy+/DO+PXBk9enTUbfVff/1VLr74YqlYsaJUr15dNKndu3evaJI7atQo0bI10WnTpo2sWrXK3jLt2LGj6GjX8OHD7fZ58+bZKtq2bSsvv/yyHWXVNuzfvz9c9datW+Wkk06S77//3pY/ZMgQqVGjhk2gu3btmtBR2XAjfLKSn9ho13X0WK+fRx55JErivvvuE42dxji0ZFdHaH9errnQObwigIC3BEgovRUvWouATJgwQTSp0mRQn3HUxG3BggVhGU3GdGTpwgsvlNWrV8u4cePkpptuCieN+vzliBEjbDl6u7xRo0Y2OT106FC4jNCKJq6hSTl79uyRdu3aSe3ate2o1rfffitNmzaVokWL2tufetx7771n69Rb2ppsFi5cWJ566ik56qij5Oabb5ZXXnlFzjzzTFu8TsrZvXu3tG/f3pant+9Di466li1b1j6/edttt8lHH31k+6j9qVu3rvTp0yd0aGBfdeKUJuehn2XLlsW00FvTeY2NFqTP6I4dO1b0Q8W6dets2Zrgv/TSS6K3vCOX7OoIHZOXay50Dq8IIIAAAgggkL2AM5iY/8UZITTORAzjzOINF3LJJZeYLl26hN/36NHDOJMywu91xZlgYR544AG7rUiRIuadd94J7//ll190eNP8+OOPdpszCcc4I5p23UlMzdlnn23Xp02bZo4++mjjjEiGz81uZeLEicYZwQzvPv74481rr70Wfq8rkfX8/e9/D9fjJLamVq1a5l//+pdxZoEbba+TwBjnGUz7M3fuXJOenp6rdkRVmOmN9jn7MOV7T6ZaEvP29NNPN84osTn11FPDP07iHa4s0ja88a+V3MRGyw9dA506dTLOBxd7tl5r/fr1s+vOqLHp1q1b5uLt+8x15HTNxSykgBsTFN98XxiciIDfBdL93kH6h4CfBPT2to4c6ahf6Da2jg7pLWsdbdRb0bGW8uXLi44IxlrKlStnN+v5eps5u0VHQqtUqWJHJGMdo6OkkyZNEh2N2rhxY56+EshJUsRJIsVJau1o5fbt2+0orLZJb4XrrfbQSKnWfccdd0isEdVY7fLrts6dO8uTTz6Zq+4VJDY6GtmgQQNxkkxZuHCh/PzzzzHrzEsdub3mYlbERgQQcKUACaUrw0KjEMgqoImVzrrV29fnnHNO1AH9+/cXZ1RI9FnDzIs+3/bpp5+KTrCJtejtZF10gs+RFt2vtz61PGeEMOpQbddjjz1mJwg5o2YyderUPE3m0ecxO3ToYG/Da0J63XXXSbFixewzfHr7/PLLL7e326Mq5U2uBAoaG/02Ab3m9McZ5Y75oSWvdeT2mstVBzkIAQRcIcAzlK4IA41AIGcBnYyzbds2+3ykToyJ/Mk8Oeezzz6zI3r6jOLIkSPtaGHkd1Y6t43tCN+KFSvsc3I6ySKnhPK8886T4sWLy/33328nAelkHB0l1ToWL14sOiv4tNNOswnn/PnzozpUoUIF+2ylPpP5559/Ru0LvdGEZcqUKfaZwBtvvNFu1tHY66+/XnRGeGiE1blFL6HvWwydy2v2AvGIzb333msnXQ0aNChmRTnVoSfl55qLWRkbEUDAlQIklK4MC41CIKuATsbRL5IO3S6MPEInqeitb50Uo4vOtD7rrLPEeXZRnn/+eZk+fbq9XR06Ryd06O3r+vXr28RSJ8vktJQuXVo0qXWepZRjjz3WzrrW5M55Pk5uuOEGmTlzpp2k07p1aznllFPshJxQmTohRxNRHYnU5CPWogmrtltHUiOT24ceesjORNfJQHrrXvulo6QsuROIR2w09vqYgX6giLXkVIeek59rLlZdbEMAAQQQQAABZyJIopfISTnOdwhmqS40QcL5KyjGGS3Msj83G5y/lJLlMOeWvPn999+NTqqJtTh/HcfoMfldtL3ODPb8np7lPOdi9OyknCydyWFDomOj1R+pjnhcczl0McvuBMWX32EIIJCNQPSDUNkcxGYEEPCmgI74Zbfo7WR9PjE/i34NUOZFn6vUEcTsluxGt7I7PvN2ba+OjLLkXSDRsdEW5VSHHlOQa07PZ0EAAfcKkFC6Nza0DIF8Cejtb70Nnd2iM8Tj8fe5syuf7QhkFuCayyzCewT8J5Dmvy7RIwRcLaC35lzdwKA0zvk+T+1qvH8HEl+XXEAJiq9LekczEHCfAJNy3BcTWoQAAggggAACCHhKgITSU+GisQgggAACCCCAgPsESCjdFxNahAACCCCAAAIIeEqAhNJT4aKxCCCAAAIIIICA+wRIKN0XE1qEAAIIIIAAAgh4SoCE0lPhorEIIIAAAggggID7BEgo3RcTWoQAAggggAACCHhKgITSU+GisQgggAACCCCAgPsE+Es57osJLUIAAQQKJOD8XW1Zv369FCtWTMqUKSMlS5YsUHmcjAACCOQkwAhlTkLsRwABBDwkMH36dPunNe+//37p3Lmz3HXXXUds/ezZs2XXrl32mD///NP+ve05c+ZkOeerr76yf9Lzhx9+yLKPDQgggAAJJdcAAggg4COBQYMGyb///W957rnnpFu3bjn27PHHH5edO3eGj9PRzKFDh8qBAwfC23TljjvukKOOOipqG28QQACBkAAJZUiCVwQCLnDmmWeKJhdNmjSRk08+Wb799lvZunWrNG7cOCwzceJEuffee+37li1bir6vUKGCTJkyRTIyMuS6666Thg0bSqtWrWTJkiXh81hJjkDfvn1lzZo10qdPH5k6dWpUpR9++KG0aNFCqlatKt27d5dDhw7Z0cuPP/5YOnbsKP/4xz/s8cccc4yN3zPPPBM+f968eXZ0sm7duuFtul+vlRNOOEHGjh1rt0+YMEFGjRolHTp0kGrVqsngwYPDx7OCAAIIIIAAAvETMG5dSpcubZzbpbZ548ePNxdddJH5/fffTaVKlcJNHjdunHFGwOz7o48+2jgJgz1m7969Zvjw4aZ///7m4MGDxklqzKmnnho+z40rTkhN/MIaLinlXS1SpIhxkkXbjieeeCIcr4ULF5p169YZ5/lKc9ppp5n58+fbY5zEzzjPW9r13bt3m8qVK5uNGzea6tWrm23bttl4Oh8qzPLly03z5s3N999/b4+dNm2acT5E2Pg7I5fGuW1uRo8ebZwPGnZd39esWdMsXbrUHp/sfxIU33CgWUEAgWgBJuVEe/AOgUALtG/f3vb/0ksvFSdBPKKFjnDdc8894iSi9jgdxXKST7ntttvs+xUrVoiTaNqJIUcsiJ1JEWjTpo2Nhz4DqaOKq1evzrbe4447Tq666ip58MEH7fOY9erVk7/97W9Rx3fq1Em2b98uv/32m5QvX16cJNTu19HpUqVK2fV27dqJk1BKs2bNos7lDQII+E+AhNJ/MaVHCBRYQBOF3CzOaFj4sLS0NOnXr580aNDAbrvzzjtJJsM6qV/RZypff/110UcbNL76geBIiz4zqY8+FC1aVObOnRt1qJ47YMAA2bJlizgj0fZ5y1jl5fY6iiqcNwgg4EkBEkpPho1GI5AYAX1mUkevdOavPm+nz9Pptj/++EPKlSsnv/zyi2jiGGvRRGXRokWio1K6OLdXYx3GthQJ6DOSGhNNEH/++edwK/RDwZ49e8LvQys68qwzxTXmtWrVCm22r998843orO/333/fJpNPPfVUeL9eL7rs2LFDFi9eLMOGDQvvYwUBBPwrQELp39jSMwTyLHDrrbfKypUrRb/HUCd1pKen29m9eruzUaNGUqNGjWxHHXVm8NVXXy2tW7cW5zlKadq0qTjP8OW5DZyQGAF9nEEn31SsWDFqBrdO0NFHHC688EK5++67oyrv1atX1PvQmxNPPNEmjFdeeaWUKFFCqlSpEtplJ2PppBznmUs7Yq3XDQsCCPhfIPZQg//7TQ8RSJWAzk1IVd1HrFe/AHvz5s12BFK/EDty0RGs4sWLR27Kdl2fmyxcuLBNRrM9yAU7/hppjffvQNfGV8l11FBHHjOPMuclvqHQ6XWsXzek101oGTNmjL2GRo4caW+p6weSVC0Jim+qukO9CLheIHX/tbuehgYiECwBHWXS/wlnTiZVIbfJpB4b63zdzpJ6gcjkL7I1eYlv6Dy9VjKXp8nqvn377JejFyrEt9KFrHhFIAgC8f50HgQz+ohAQQRcPYJVkI557dwEjWARX5dcCAmKr0t6RzMQcJ8AHyHdFxNahAACCCCAAAIIeEqAhNJT4aKxCCCAAAIIIICA+wRIKN0XE1qEAAIIIIAAAgh4SoCE0lPhorEIIIAAAggggID7BEgo3RcTWoQAAggggAACCHhKgITSU+GisQgggAACCCCAgPsESCjdFxNahAACCCCAAAIIeEqAhNJT4aKxCCCAAAIIIICA+wRIKN0XE1qEAAIIIIAAAgh4SoCE0lPhorEIIIAAAggggID7BEgo3RcTWoQAAggggAACCHhKgITSU+GisQgggAACCCCAgPsE0tzXJFqEgK8FjK97573Oxft3IPF11zUQ7/i6q3e0BgEEEEAAAQRE/pxc++8Zr9atjkXBBDKm1qumlgUrhbMRQACB/Atwyzv/dpyJAAIFFEgrLJ8cMgeWZrxa66wCFhXY0zNer9Xm0N79n6elm08Di0DHEUAAAQQQQCDYAhlTarfePbnWFpLKvF8HmkxaO+c172dzBgIIIIAAAggg4CMBksq8B5NkMu9mnIEAAggggAACPhcgqcx9gEkmc2/FkQgggAACCCAQMAGSypwDTjKZsxFHIIAAAggggEDABWxS+WqtPzRxCjhFlu6TTGYhYQMCCCCAAAIIIBBbgMQpqwsmWU3YggACCCCAAAIIHFGABOowDxaHLVhDAAEEEEAAAQTyJEAiJYJBni4ZDkYAAQQQQAABBLIKBDmhCnLfs14JbEEAAQQQQAABBAogEMTEKoh9LsAlwqkIIIAAAggggEDOAkFKsILU15wjzxEIIIAAAggggEAcBYKQaAWhj3G8JCgKAQQQQAABBBDIu4CfEy4/9y3vkeYMBBBAAAEEEEAggQJ+TLz82KcEXgIUjQACCCCAAAIIFFzATwmYn/pS8MhSAgIIIIAAAgggkEQBPyRifuhDEkNOVQgggAACCCCAQPwFvJyQebnt8Y8kJSKAAAIIIIAAAikU8GJi5sU2pzDEVI0AAi4XSHN5+2geAgh4W8B4u/m+az2/830XUjqEgDsE0t3RDFqBAAJ+FTCGnNINsU1LI5d0QxxoAwJ+FSjk147RLwQQQAABBBBAAIHkCJBQJseZWhBAAAEEEEAAAd8KkFD6NrR0DAEEEEAAAQQQSI4ACWVynKkFAQQQQAABBBDwrQAJpW9DS8cQQAABBBBAAIHkCJBQJseZWhBAAAEEEEAAAd8KkFD6NrR0DAEEEEAAAQQQSI4ACWVynKkFAQQQQAABBBDwrQAJpW9DS8cQQAABBBBAAIHkCJBQJseZWhBAAAEEEEAAAd8KkFD6NrR0DAEE3Crw4YcfyurVq93aPNqFAAII5FmAhDLPZJyAAAJuF2jevLk0adJEDh48GLOpO3fulMqVK0v37t1j7k/0xn79+sns2bMTXQ3lI4AAAkkTIKFMGjUVIYBAMgWWL18uL7zwQswqH330UVm/fn3MfWxEAAEEEMi7AAll3s04AwEEPCDQokULueeee2TXrl1Rrd2wYYOMGTNGdBSTBQEEEEAgPgIklPFxpBQEEHCZQM+ePaVSpUryyCOPRLXsvvvuk7Zt20qbNm2itv/6669y6aWXSsWKFaVKlSqit6V37Nhhj5k3b5506dLFjng2aNBAjjnmGOnTp48cOHDA7tfXUaNGSZ06daRUqVK27FWrVoXLf/7556V27dpStmxZ6datW5YkN3wgKwgggIBHBUgoPRo4mo0AAkcWKFSokIwdO1ZGjx4t69atswd///338tJLL4ne8o5cMjIypF27dlK/fn07WWb69OnyzTffSK9evexhe/bsEd22adMm0Qk17777rkyZMkUmTZpk9+vt8y1btsh7771nzy9RooQMHjzY7ps/f770799fhg0bJjo6OnDgQNm6dWtk9awjgAACCCCAAAIIHEHApGI5/fTTzfjx423VnTp1Mr1797brl1xyiXFGHu36kCFDjDNaaNfffPNNc+yxx5r9+/fb9/rPrFmzjNMv4ySLZsaMGcYZlQzv05UOHToYJzmM2hZ6M3HiRFO9enX7tnPnzuass84K7bKvDRs2NOPGjYvalug32pcjxIldCCCAQIEE0gt0NicjgAACLhfQ0Ui9Te0kmbJw4UL5+eefs7R45cqV9jZ3evrhX4mnnXaaPS7y1nXkiWXKlJF9+/aFNy1YsMCOWGpZGzduDO/T8y+44ILwcawggAACfhTglrcfo0qfEEAgLFCzZk256aab7M/QoUPtM5LhnX+tVK1a1d6OjvyaoS+++MLu1X05LTqb/Oabb5YbbrjB3vYeMWJE+BR9JnPbtm3h96wggAACfhQgofRjVOkTAghECdx777120sygQYOitofe6Ahi0aJF7QQe59az/PTTT3Ym+HnnnWe/rzJ0XHavixcvFp1VrqOaOkFHn5sMLe3bt7fPW+qkH+eWuji3w235of28IoAAAn4QIKH0QxTpAwIIHFGgdOnScscdd0jx4sVjHqf758yZIzNnzhTnWUpp3Lix6LaXX3455vGZN+rIpJ7btGlTad26tZxyyilSuHBhe1jfvn3l3HPPlbp164rzXKWsXbtWLrvsssxF8B4BBBDwtECap1tP4xFAwO0COtfE7W2Map/O+C5SpIhEPk8ZdUA2b3RkUm9tlytXTtLSsv5q1ZnixYoVi7kvmyLjuvmvNmVtWFxroTAEEAiqAL9cghp5+o1AcgQ8l1AmhyX5tZBQJt+cGhEIkgC3vIMUbfqKAAIIIIAAAggkQICEMgGoFIkAAggggAACCARJgIQySNGmrwgggAACCCCAQAIESCgTgEqRCCCAAAIIIIBAkARIKIMUbfqKAAIIIIAAAggkQICEMgGoFIkAAggggAACCARJgIQySNGmrwgggAACCCCAQAIESCgTgEqRCCCAAAIIIIBAkARIKIMUbfqKAAIIIIAAAggkQICEMgGoFIkAAggggAACCARJgIQySNGmrwgggAACCCCAQAIESCgTgEqRCCCAAAIIIIBAkARIKIMUbfqKAAIIIIAAAggkQICEMgGoFIkAAggggAACCARJIC1InaWvCCCQdAGT9Bqp8EgC/M4/kg77EEAg3wL/D8Ukobmjnv6VAAAAAElFTkSuQmCC)

Figure 10: Monad type class hierarchy

Each type class in the hierarchy represents a particular set of sequencing semantics, introduces a set of characteristic methods, and defines the functionality of its supertypes in terms of them:

- every monad is an applicative;
- every applicative a semigroupal;
- and so on.

Because of the lawful nature of the relationships between the type classes, the inheritance relationships are constant across all instances of a type class. `Apply` defines `product` in terms of `ap` and `map`; `Monad` defines `product`, `ap`, and `map`, in terms of `pure` and `flatMap`.

To illustrate this let’s consider two hypothetical data types:

- `Foo` is a monad. It has an instance of the `Monad` type class that implements `pure` and `flatMap` and inherits standard definitions of `product`, `map`, and `ap`;
- `Bar` is an applicative functor. It has an instance of `Applicative` that implements `pure` and `ap` and inherits standard definitions of `product` and `map`.

What can we say about these two data types without knowing more about their implementation?

We know strictly more about `Foo` than `Bar`: `Monad` is a subtype of `Applicative`, so we can guarantee properties of `Foo` (namely `flatMap`) that we cannot guarantee with `Bar`. Conversely, we know that `Bar` may have a wider range of behaviours than `Foo`. It has fewer laws to obey (no `flatMap`), so it can implement behaviours that `Foo` cannot.

This demonstrates the classic trade-off of power (in the mathematical sense) versus constraint. The more constraints we place on a data type, the more guarantees we have about its behaviour, but the fewer behaviours we can model.

Monads happen to be a sweet spot in this trade-off. They are flexible enough to model a wide range of behaviours and restrictive enough to give strong guarantees about those behaviours. However, there are situations where monads aren’t the right tool for the job. Sometimes we want Thai food, and burritos just won’t satisfy.

Whereas monads impose a strict *sequencing* on the computations they model, applicatives and semigroupals impose no such restriction. This puts them in a different sweet spot in the hierarchy. We can use them to represent classes of parallel / independent computations that monads cannot.

We choose our semantics by choosing our data structures. If we choose a monad, we get strict sequencing. If we choose an applicative, we lose the ability to `flatMap`. This is the trade-off enforced by the consistency laws. So choose your types carefully!

## 6.6 Summary

While monads and functors are the most widely used sequencing data types we’ve covered in this book, semigroupals and applicatives are the most general. These type classes provide a generic mechanism to combine values and apply functions within a context, from which we can fashion monads and a variety of other combinators.

`Semigroupal` and `Applicative` are most commonly used as a means of combining independent values such as the results of validation rules. Cats provides the `Validated` type for this specific purpose, along with apply syntax as a convenient way to express the combination of rules.

We have almost covered all of the functional programming concepts on our agenda for this book. The next chapter covers `Traverse` and `Foldable`, two powerful type classes for converting between data types. After that we’ll look at several case studies that bring together all of the concepts from Part I.

## 7 Foldable and Traverse

In this chapter we’ll look at two type classes that capture iteration over collections:

- `Foldable` abstracts the familiar `foldLeft` and `foldRight` operations;
- `Traverse` is a higher-level abstraction that uses `Applicatives` to iterate with less pain than folding.

We’ll start by looking at `Foldable`, and then examine cases where folding becomes complex and `Traverse` becomes convenient.

## 7.1 Foldable

The `Foldable` type class captures the `foldLeft` and `foldRight` methods we’re used to in sequences like `Lists`, `Vectors`, and `Streams`. Using `Foldable`, we can write generic folds that work with a variety of sequence types. We can also invent new sequences and plug them into our code. `Foldable` gives us great use cases for `Monoids` and the `Eval` monad.

### 7.1.1 Folds and Folding

Let’s start with a quick recap of the general concept of folding. We supply an *accumulator* value and a *binary function* to combine it with each item in the sequence:

```scala
def show[A](list: List[A]): String =
  list.foldLeft("nil")((accum, item) => s"$item then $accum")

show(Nil)
// res0: String = nil

show(List(1, 2, 3))
// res1: String = 3 then 2 then 1 then nil
```

The `foldLeft` method works recursively down the sequence. Our binary function is called repeatedly for each item, the result of each call becoming the accumulator for the next. When we reach the end of the sequence, the final accumulator becomes our final result.

Depending on the operation we’re performing, the order in which we fold may be important. Because of this there are two standard variants of fold:

- `foldLeft` traverses from “left” to “right” (start to finish);
- `foldRight` traverses from “right” to “left” (finish to start).

Figure 11 illustrates each direction.

![Figure 11: Illustration of foldLeft and foldRight](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMjIwMHB4IiBoZWlnaHQ9IjgwMHB4IiB2aWV3Qm94PSIwIDAgMjIwMCA4MDAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQxLjIgKDM1Mzk3KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5mb2xkPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+PC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImZvbGRyaWdodC1zdW0iIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEzMDcuMDAwMDAwLCAwLjAwMDAwMCkiPgogICAgICAgICAgICA8ZWxsaXBzZSBpZD0iT3ZhbC0xIiBmaWxsPSIjMDAwMDAwIiBjeD0iMTMxLjY0NjI1OSIgY3k9IjIyLjMxMjkyNTIiIHJ4PSIyMi4zMTI5MjUyIiByeT0iMjIuMzEyOTI1MiI+PC9lbGxpcHNlPgogICAgICAgICAgICA8dGV4dCBpZD0iMSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0Ni44NTcxNDI5IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI2LjAyNDQ4OTgiIHk9IjE0OC44NzA3NDgiPjE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSIxIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQ2Ljg1NzE0MjkiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjcuMTQwMTM2MDUiIHk9IjY5My4zMDYxMjIiPjE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0xNTMuOTU5MTg0LDQ0LjYyNTg1MDMgTDIyMC44OTc5NTksMTExLjU2NDYyNiIgaWQ9IkxpbmUiIHN0cm9rZT0iI0Y2QTYyMyIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0xMDkuMzMzMzMzLDQ0LjYyNTg1MDMgTDQyLjM5NDU1NzgsMTExLjU2NDYyNiIgaWQ9IkxpbmUiIHN0cm9rZT0iI0Y2QTYyMyIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIj48L3BhdGg+CiAgICAgICAgICAgIDxlbGxpcHNlIGlkPSJPdmFsLTEiIGZpbGw9IiMwMDAwMDAiIGN4PSIyMzkuODYzOTQ2IiBjeT0iMTMzLjg3NzU1MSIgcng9IjIyLjMxMjkyNTIiIHJ5PSIyMi4zMTI5MjUyIj48L2VsbGlwc2U+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0yNjIuMTc2ODcxLDE1Ni4xOTA0NzYgTDMyOS4xMTU2NDYsMjIzLjEyOTI1MiIgaWQ9IkxpbmUiIHN0cm9rZT0iI0Y2QTYyMyIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0yMTcuNTUxMDIsMTU2LjE5MDQ3NiBMMTUwLjYxMjI0NSwyMjMuMTI5MjUyIiBpZD0iTGluZSIgc3Ryb2tlPSIjRjZBNjIzIiBzdHJva2Utd2lkdGg9IjQiIHN0cm9rZS1saW5lY2FwPSJzcXVhcmUiPjwvcGF0aD4KICAgICAgICAgICAgPGNpcmNsZSBpZD0iT3ZhbC0xIiBmaWxsPSIjMDAwMDAwIiBjeD0iMzU1Ljg5MTE1NiIgY3k9IjI0NS40NDIxNzciIHI9IjIyLjMxMjkyNTIiPjwvY2lyY2xlPgogICAgICAgICAgICA8cGF0aCBkPSJNMzc4LjIwNDA4MiwyNjcuNzU1MTAyIEw0MzUuMTEyOTc4LDMyNC42NjM5OTkiIGlkPSJMaW5lIiBzdHJva2U9IiNGNkE2MjMiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSI+PC9wYXRoPgogICAgICAgICAgICA8cGF0aCBkPSJNMzMzLjU3ODIzMSwyNjcuNzU1MTAyIEwyNjYuNjM5NDU2LDMzNC42OTM4NzgiIGlkPSJMaW5lIiBzdHJva2U9IiNGNkE2MjMiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSI+PC9wYXRoPgogICAgICAgICAgICA8cGF0aCBkPSJNNDg4LjY1MzA2MSwzMzQuNjkzODc4IEw0NDQuMDI3MjExLDM3OS4zMTk3MjgiIGlkPSJMaW5lIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iMTAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTQ4OC42NTMwNjEsMzM0LjY5Mzg3OCBMNDQ0LjAyNzIxMSwzNzkuMzE5NzI4IiBpZD0iTGluZSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjEwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg0NjYuMzQwMTM2LCAzNTcuMDA2ODAzKSByb3RhdGUoOTAuMDAwMDAwKSB0cmFuc2xhdGUoLTQ2Ni4zNDAxMzYsIC0zNTcuMDA2ODAzKSAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTIyNC4yNDQ4OTgsNDkwLjg4NDM1NCBDMjI0LjI0NDg5OCw1MDMuNTI4Nzg2IDIzNC4zMDQ0MzgsNTE0LjA0MTI3MSAyNDYuNTU3ODIzLDUxNC4wNDEyNyBDMjU4LjgxMTIwOSw1MTQuMDQxMjY5IDMyNC4yNzcwMDYsNTE0LjA0MTI2OSAzMzUuODA5NTI0LDUxNC4wNDEyNjkgQzM0Ny4zNDIwNDIsNTE0LjA0MTI2OSAzNTguMTIyNDQ5LDUyMy44MzQwOCAzNTguMTIyNDQ5LDUzNS41MTAyMDMiIGlkPSJQYXRoLTI1IiBzdHJva2U9IiM0OTkwRTIiIHN0cm9rZS13aWR0aD0iNCI+PC9wYXRoPgogICAgICAgICAgICA8cGF0aCBkPSJNMzU4LjEyMjQ0OSw0OTAuODg0MzU0IEMzNTguMTIyNDQ5LDUwMy41Mjg3ODYgMzY4LjE4MTk4OSw1MTQuMDQxMjcxIDM4MC40MzUzNzQsNTE0LjA0MTI3IEMzOTIuNjg4NzYsNTE0LjA0MTI2OSA0NTguMTU0NTU3LDUxNC4wNDEyNjkgNDY5LjY4NzA3NSw1MTQuMDQxMjY5IEM0ODEuMjE5NTkzLDUxNC4wNDEyNjkgNDkyLDUyMy44MzQwOCA0OTIsNTM1LjUxMDIwMyIgaWQ9IlBhdGgtMjUiIHN0cm9rZT0iIzQ5OTBFMiIgc3Ryb2tlLXdpZHRoPSI0IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg0MjUuMDYxMjI0LCA1MTMuMTk3Mjc4KSBzY2FsZSgtMSwgMSkgdHJhbnNsYXRlKC00MjUuMDYxMjI0LCAtNTEzLjE5NzI3OCkgIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0yMjQuMjQ0ODk4LDQ5MC44ODQzNTQgQzIyNC4yNDQ4OTgsNTAzLjUyODc4NiAyMzQuMzA0NDM4LDUxNC4wNDEyNzEgMjQ2LjU1NzgyMyw1MTQuMDQxMjcgQzI1OC44MTEyMDksNTE0LjA0MTI2OSAzMjQuMjc3MDA2LDUxNC4wNDEyNjkgMzM1LjgwOTUyNCw1MTQuMDQxMjY5IEMzNDcuMzQyMDQyLDUxNC4wNDEyNjkgMzU4LjEyMjQ0OSw1MjMuODM0MDggMzU4LjEyMjQ0OSw1MzUuNTEwMjAzIiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTM1OC4xMjI0NDksNDkwLjg4NDM1NCBDMzU4LjEyMjQ0OSw1MDMuNTI4Nzg2IDM2OC4xODE5ODksNTE0LjA0MTI3MSAzODAuNDM1Mzc0LDUxNC4wNDEyNyBDMzkyLjY4ODc2LDUxNC4wNDEyNjkgNDU4LjE1NDU1Nyw1MTQuMDQxMjY5IDQ2OS42ODcwNzUsNTE0LjA0MTI2OSBDNDgxLjIxOTU5Myw1MTQuMDQxMjY5IDQ5Miw1MjMuODM0MDggNDkyLDUzNS41MTAyMDMiIGlkPSJQYXRoLTI1IiBzdHJva2U9IiM0OTkwRTIiIHN0cm9rZS13aWR0aD0iNCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNDI1LjA2MTIyNCwgNTEzLjE5NzI3OCkgc2NhbGUoLTEsIDEpIHRyYW5zbGF0ZSgtNDI1LjA2MTIyNCwgLTUxMy4xOTcyNzgpICI+PC9wYXRoPgogICAgICAgICAgICA8cGF0aCBkPSJNMTExLjU2NDYyNiw1OTAuMTc2ODcxIEMxMTEuNTY0NjI2LDYwMi44MjEzMDMgMTIxLjYyNDE2Niw2MTMuMzMzNzg4IDEzMy44Nzc1NTEsNjEzLjMzMzc4NyBDMTQ2LjEzMDkzNiw2MTMuMzMzNzg2IDIxMS41OTY3MzMsNjEzLjMzMzc4NiAyMjMuMTI5MjUyLDYxMy4zMzM3ODYgQzIzNC42NjE3Nyw2MTMuMzMzNzg2IDI0NS40NDIxNzcsNjIzLjEyNjU5NyAyNDUuNDQyMTc3LDYzNC44MDI3MiIgaWQ9IlBhdGgtMjUiIHN0cm9rZT0iIzQ5OTBFMiIgc3Ryb2tlLXdpZHRoPSI0Ij48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0yNDUuNDQyMTc3LDU5MC4xNzY4NzEgQzI0NS40NDIxNzcsNjAyLjgyMTMwMyAyNTUuNTAxNzE3LDYxMy4zMzM3ODggMjY3Ljc1NTEwMiw2MTMuMzMzNzg3IEMyODAuMDA4NDg3LDYxMy4zMzM3ODYgMzQ1LjQ3NDI4NCw2MTMuMzMzNzg2IDM1Ny4wMDY4MDMsNjEzLjMzMzc4NiBDMzY4LjUzOTMyMSw2MTMuMzMzNzg2IDM3OS4zMTk3MjgsNjIzLjEyNjU5NyAzNzkuMzE5NzI4LDYzNC44MDI3MiIgaWQ9IlBhdGgtMjUiIHN0cm9rZT0iIzQ5OTBFMiIgc3Ryb2tlLXdpZHRoPSI0IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgzMTIuMzgwOTUyLCA2MTIuNDg5Nzk1KSBzY2FsZSgtMSwgMSkgdHJhbnNsYXRlKC0zMTIuMzgwOTUyLCAtNjEyLjQ4OTc5NSkgIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0wLDY5OC4zOTQ1NTggQy0yLjYwOTYxNTYyZS0xMSw3MTEuMDM4OTkgMTAuMDU5NTM5OCw3MjEuNTUxNDc1IDIyLjMxMjkyNTIsNzIxLjU1MTQ3NCBDMzQuNTY2MzEwNiw3MjEuNTUxNDczIDEwMC4wMzIxMDgsNzIxLjU1MTQ3MyAxMTEuNTY0NjI2LDcyMS41NTE0NzMgQzEyMy4wOTcxNDQsNzIxLjU1MTQ3MyAxMzMuODc3NTUxLDczMS4zNDQyODQgMTMzLjg3NzU1MSw3NDMuMDIwNDA3IiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTEzMy44Nzc1NTEsNjk4LjM5NDU1OCBDMTMzLjg3NzU1MSw3MTEuMDM4OTkgMTQzLjkzNzA5MSw3MjEuNTUxNDc1IDE1Ni4xOTA0NzYsNzIxLjU1MTQ3NCBDMTY4LjQ0Mzg2Miw3MjEuNTUxNDczIDIzMy45MDk2NTksNzIxLjU1MTQ3MyAyNDUuNDQyMTc3LDcyMS41NTE0NzMgQzI1Ni45NzQ2OTUsNzIxLjU1MTQ3MyAyNjcuNzU1MTAyLDczMS4zNDQyODQgMjY3Ljc1NTEwMiw3NDMuMDIwNDA3IiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDIwMC44MTYzMjcsIDcyMC43MDc0ODMpIHNjYWxlKC0xLCAxKSB0cmFuc2xhdGUoLTIwMC44MTYzMjcsIC03MjAuNzA3NDgzKSAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTI1MS4wMjA0MDgsMzg5LjkxODM2NyBMMjUxLjAyMDQwOCw0MzcuODkxMTU2IiBpZD0iTGluZSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiIHN0cm9rZS1saW5lY2FwPSJzcXVhcmUiIHN0cm9rZS1kYXNoYXJyYXk9IjEwLDEwLDEwLDEwIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0xMzEuNjQ2MjU5LDI3OS40NjkzODggTDEzMS42NDYyNTksNTI2LjU4NzU1MyIgaWQ9IkxpbmUiIHN0cm9rZT0iIzQ5OTBFMiIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIiBzdHJva2UtZGFzaGFycmF5PSIxMCwxMCwxMCwxMCI+PC9wYXRoPgogICAgICAgICAgICA8cGF0aCBkPSJNMjEuMTk3Mjc4OSwxNjUuNjczNDY5IEwyMS4xOTcyNzg5LDYzNy4wMzUzNDEiIGlkPSJMaW5lIiBzdHJva2U9IiM0OTkwRTIiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSIgc3Ryb2tlLWRhc2hhcnJheT0iMTAsMTAsMTAsMTAiPjwvcGF0aD4KICAgICAgICAgICAgPHRleHQgaWQ9IjIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDYuODU3MTQyOSIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTE4LjcwNDc2MiIgeT0iMjY0Ljg5Nzk1OSI+MjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDYuODU3MTQyOSIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTE3LjU4OTExNiIgeT0iNTgwLjYyNTg1Ij4yPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iMyIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0Ni44NTcxNDI5IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIyMzYuOTYzMjY1IiB5PSIzNzguNjkzODc4Ij4zPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iMyIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0Ni44NTcxNDI5IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIyMzYuOTYzMjY1IiB5PSI0ODYuOTExNTY1Ij4zPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iMCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0Ni44NTcxNDI5IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI0NTIuMjgyOTkzIiB5PSI0ODYuOTExNTY1Ij4wPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iMyIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0Ni44NTcxNDI5IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIzNDUuMTgwOTUyIiB5PSI1ODAuNjI1ODUiPjM8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSI1IiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQ2Ljg1NzE0MjkiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjIzMi41MDA2OCIgeT0iNjg5Ljk1OTE4NCI+NTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjYiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDYuODU3MTQyOSIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTE5LjgyMDQwOCIgeT0iNzg4LjEzNjA1NCI+NjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IisiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDYuODU3MTQyOSIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzQ5OTBFMiI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzQyLjk0OTY2IiB5PSI0OTEuMzc0MTUiPis8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSIrIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQ2Ljg1NzE0MjkiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiM0OTkwRTIiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjIzMC4yNjkzODgiIHk9IjU4MC42MjU4NSI+KzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IisiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDYuODU3MTQyOSIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzQ5OTBFMiI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTE4LjcwNDc2MiIgeT0iNjkyLjE5MDQ3NiI+KzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICAgICAgPGcgaWQ9ImZvbGRsZWZ0LXN1bSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMjk5LjAwMDAwMCwgMC4wMDAwMDApIj4KICAgICAgICAgICAgPGVsbGlwc2UgaWQ9Ik92YWwtMSIgZmlsbD0iIzAwMDAwMCIgY3g9IjM4Ny41IiBjeT0iMjQuMjA1NzQ4OSIgcng9IjI0LjIxODc1IiByeT0iMjQuMjA1NzQ4OSI+PC9lbGxpcHNlPgogICAgICAgICAgICA8cGF0aCBkPSJNNDExLjcxODc1LDQ4LjQxMTQ5NzcgTDQ4NC4zNzUsMTIxLjAyODc0NCIgaWQ9IkxpbmUiIHN0cm9rZT0iI0Y2QTYyMyIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0zNjMuMjgxMjUsNDguNDExNDk3NyBMMjkwLjYyNSwxMjEuMDI4NzQ0IiBpZD0iTGluZSIgc3Ryb2tlPSIjRjZBNjIzIiBzdHJva2Utd2lkdGg9IjQiIHN0cm9rZS1saW5lY2FwPSJzcXVhcmUiPjwvcGF0aD4KICAgICAgICAgICAgPGVsbGlwc2UgaWQ9Ik92YWwtMSIgZmlsbD0iIzAwMDAwMCIgY3g9IjUwNC45NjA5MzgiIGN5PSIxNDUuMjM0NDkzIiByeD0iMjQuMjE4NzUiIHJ5PSIyNC4yMDU3NDg5Ij48L2VsbGlwc2U+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik01MjkuMTc5Njg4LDE2OS40NDAyNDIgTDYwMS44MzU5MzgsMjQyLjA1NzQ4OSIgaWQ9IkxpbmUiIHN0cm9rZT0iI0Y2QTYyMyIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik00ODAuNzQyMTg3LDE2OS40NDAyNDIgTDQwOC4wODU5MzgsMjQyLjA1NzQ4OSIgaWQ9IkxpbmUiIHN0cm9rZT0iI0Y2QTYyMyIgc3Ryb2tlLXdpZHRoPSI0IiBzdHJva2UtbGluZWNhcD0ic3F1YXJlIj48L3BhdGg+CiAgICAgICAgICAgIDxlbGxpcHNlIGlkPSJPdmFsLTEiIGZpbGw9IiMwMDAwMDAiIGN4PSI2MzAuODk4NDM4IiBjeT0iMjY2LjI2MzIzOCIgcng9IjI0LjIxODc1IiByeT0iMjQuMjA1NzQ4OSI+PC9lbGxpcHNlPgogICAgICAgICAgICA8cGF0aCBkPSJNNjU1LjExNzE4OCwyOTAuNDY4OTg2IEw3MTYuODg2ODcyLDM1Mi4yMDU1MTEiIGlkPSJMaW5lIiBzdHJva2U9IiNGNkE2MjMiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSI+PC9wYXRoPgogICAgICAgICAgICA8cGF0aCBkPSJNNjA2LjY3OTY4OCwyOTAuNDY4OTg2IEw1MzQuMDIzNDM4LDM2My4wODYyMzMiIGlkPSJMaW5lIiBzdHJva2U9IiNGNkE2MjMiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSI+PC9wYXRoPgogICAgICAgICAgICA8cGF0aCBkPSJNNzc1LDM2My4wODYyMzMgTDcyNi41NjI1LDQxMS40OTc3MzEiIGlkPSJMaW5lIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iMTAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTc3NSwzNjMuMDg2MjMzIEw3MjYuNTYyNSw0MTEuNDk3NzMxIiBpZD0iTGluZSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjEwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg3NTAuNzgxMjUwLCAzODcuMjkxOTgyKSByb3RhdGUoOTAuMDAwMDAwKSB0cmFuc2xhdGUoLTc1MC43ODEyNTAsIC0zODcuMjkxOTgyKSAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTI0Mi4xODc1LDY4OS44NjM4NDMgQzI0Mi4xODc1LDcwMy41ODA5MTIgMjUzLjEwNjI2LDcxNC45ODUxOCAyNjYuNDA2MjUsNzE0Ljk4NTE3OSBDMjc5LjcwNjI0LDcxNC45ODUxNzggMzUwLjc2MzY5OSw3MTQuOTg1MTc4IDM2My4yODEyNSw3MTQuOTg1MTc4IEMzNzUuNzk4ODAxLDcxNC45ODUxNzggMzg3LjUsNzI1LjYwODcyMSAzODcuNSw3MzguMjc1MzM5IiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTM4Ny41LDY4OS44NjM4NDMgQzM4Ny41LDcwMy41ODA5MTIgMzk4LjQxODc2LDcxNC45ODUxOCA0MTEuNzE4NzUsNzE0Ljk4NTE3OSBDNDI1LjAxODc0LDcxNC45ODUxNzggNDk2LjA3NjE5OSw3MTQuOTg1MTc4IDUwOC41OTM3NSw3MTQuOTg1MTc4IEM1MjEuMTExMzAxLDcxNC45ODUxNzggNTMyLjgxMjUsNzI1LjYwODcyMSA1MzIuODEyNSw3MzguMjc1MzM5IiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDQ2MC4xNTYyNTAsIDcxNC4wNjk1OTEpIHNjYWxlKC0xLCAxKSB0cmFuc2xhdGUoLTQ2MC4xNTYyNTAsIC03MTQuMDY5NTkxKSAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTI0Mi4xODc1LDY4OS44NjM4NDMgQzI0Mi4xODc1LDcwMy41ODA5MTIgMjUzLjEwNjI2LDcxNC45ODUxOCAyNjYuNDA2MjUsNzE0Ljk4NTE3OSBDMjc5LjcwNjI0LDcxNC45ODUxNzggMzUwLjc2MzY5OSw3MTQuOTg1MTc4IDM2My4yODEyNSw3MTQuOTg1MTc4IEMzNzUuNzk4ODAxLDcxNC45ODUxNzggMzg3LjUsNzI1LjYwODcyMSAzODcuNSw3MzguMjc1MzM5IiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTM4Ny41LDY4OS44NjM4NDMgQzM4Ny41LDcwMy41ODA5MTIgMzk4LjQxODc2LDcxNC45ODUxOCA0MTEuNzE4NzUsNzE0Ljk4NTE3OSBDNDI1LjAxODc0LDcxNC45ODUxNzggNDk2LjA3NjE5OSw3MTQuOTg1MTc4IDUwOC41OTM3NSw3MTQuOTg1MTc4IEM1MjEuMTExMzAxLDcxNC45ODUxNzggNTMyLjgxMjUsNzI1LjYwODcyMSA1MzIuODEyNSw3MzguMjc1MzM5IiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDQ2MC4xNTYyNTAsIDcxNC4wNjk1OTEpIHNjYWxlKC0xLCAxKSB0cmFuc2xhdGUoLTQ2MC4xNTYyNTAsIC03MTQuMDY5NTkxKSAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTEyMS4wOTM3NSw1NzYuMDk2ODIzIEMxMjEuMDkzNzUsNTg5LjgxMzg5MyAxMzIuMDEyNTEsNjAxLjIxODE2IDE0NS4zMTI1LDYwMS4yMTgxNTkgQzE1OC42MTI0OSw2MDEuMjE4MTU4IDIyOS42Njk5NDksNjAxLjIxODE1OCAyNDIuMTg3NSw2MDEuMjE4MTU4IEMyNTQuNzA1MDUxLDYwMS4yMTgxNTggMjY2LjQwNjI1LDYxMS44NDE3MDEgMjY2LjQwNjI1LDYyNC41MDgzMiIgaWQ9IlBhdGgtMjUiIHN0cm9rZT0iIzQ5OTBFMiIgc3Ryb2tlLXdpZHRoPSI0Ij48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0yNjYuNDA2MjUsNTc2LjA5NjgyMyBDMjY2LjQwNjI1LDU4OS44MTM4OTMgMjc3LjMyNTAxLDYwMS4yMTgxNiAyOTAuNjI1LDYwMS4yMTgxNTkgQzMwMy45MjQ5OSw2MDEuMjE4MTU4IDM3NC45ODI0NDksNjAxLjIxODE1OCAzODcuNSw2MDEuMjE4MTU4IEM0MDAuMDE3NTUxLDYwMS4yMTgxNTggNDExLjcxODc1LDYxMS44NDE3MDEgNDExLjcxODc1LDYyNC41MDgzMiIgaWQ9IlBhdGgtMjUiIHN0cm9rZT0iIzQ5OTBFMiIgc3Ryb2tlLXdpZHRoPSI0IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgzMzkuMDYyNTAwLCA2MDAuMzAyNTcxKSBzY2FsZSgtMSwgMSkgdHJhbnNsYXRlKC0zMzkuMDYyNTAwLCAtNjAwLjMwMjU3MSkgIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik0wLDQ2My41NDAwOTEgQy0yLjgzMjUxMmUtMTEsNDc3LjI1NzE2IDEwLjkxODc2MDIsNDg4LjY2MTQyOCAyNC4yMTg3NSw0ODguNjYxNDI3IEMzNy41MTg3Mzk4LDQ4OC42NjE0MjYgMTA4LjU3NjE5OSw0ODguNjYxNDI2IDEyMS4wOTM3NSw0ODguNjYxNDI2IEMxMzMuNjExMzAxLDQ4OC42NjE0MjYgMTQ1LjMxMjUsNDk5LjI4NDk2OSAxNDUuMzEyNSw1MTEuOTUxNTg4IiBpZD0iUGF0aC0yNSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTE0NS4zMTI1LDQ2My41NDAwOTEgQzE0NS4zMTI1LDQ3Ny4yNTcxNiAxNTYuMjMxMjYsNDg4LjY2MTQyOCAxNjkuNTMxMjUsNDg4LjY2MTQyNyBDMTgyLjgzMTI0LDQ4OC42NjE0MjYgMjUzLjg4ODY5OSw0ODguNjYxNDI2IDI2Ni40MDYyNSw0ODguNjYxNDI2IEMyNzguOTIzODAxLDQ4OC42NjE0MjYgMjkwLjYyNSw0OTkuMjg0OTY5IDI5MC42MjUsNTExLjk1MTU4OCIgaWQ9IlBhdGgtMjUiIHN0cm9rZT0iIzQ5OTBFMiIgc3Ryb2tlLXdpZHRoPSI0IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyMTcuOTY4NzUwLCA0ODcuNzQ1ODM5KSBzY2FsZSgtMSwgMSkgdHJhbnNsYXRlKC0yMTcuOTY4NzUwLCAtNDg3Ljc0NTgzOSkgIj48L3BhdGg+CiAgICAgICAgICAgIDxwYXRoIGQ9Ik01MDguNTkzNzUsNDIyLjk5NTQ2MSBMNTA4LjU5Mzc1LDYyMy40Mjk2MTQiIGlkPSJMaW5lIiBzdHJva2U9IiM0OTkwRTIiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSIgc3Ryb2tlLWRhc2hhcnJheT0iMTAsMTAsMTAsMTAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTM4Ny41LDMwMy4xNzcwMDUgTDM4Ny41LDUwOC4zNzc4NDYiIGlkPSJMaW5lIiBzdHJva2U9IiM0OTkwRTIiIHN0cm9rZS13aWR0aD0iNCIgc3Ryb2tlLWxpbmVjYXA9InNxdWFyZSIgc3Ryb2tlLWRhc2hhcnJheT0iMTAsMTAsMTAsMTAiPjwvcGF0aD4KICAgICAgICAgICAgPHBhdGggZD0iTTI2Ny42MTcxODgsMTc5LjcyNzY4NSBMMjY3LjYxNzE4OCw0MDAuNjA1MTQ0IiBpZD0iTGluZSIgc3Ryb2tlPSIjNDk5MEUyIiBzdHJva2Utd2lkdGg9IjQiIHN0cm9rZS1saW5lY2FwPSJzcXVhcmUiIHN0cm9rZS1kYXNoYXJyYXk9IjEwLDEwLDEwLDEwIj48L3BhdGg+CiAgICAgICAgICAgIDx0ZXh0IGlkPSIxIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjUwLjgzMjA3MjYiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjI1MS4xNTY2MjgiIHk9IjE2MS43NjcwMiI+MTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzcyLjI1MDM3OCIgeT0iMjg2LjQyNjYyNiI+MjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjMiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNDkzLjM0NDEyOCIgeT0iNDA2LjI0NTA4MyI+MzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjEiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjUxLjE1NjYyOCIgeT0iNDUzLjQ0NjI5MyI+MTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzcyLjI1MDM3OCIgeT0iNTU5Ljk1MTU4OSI+MjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjMiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNDkzLjM0NDEyOCIgeT0iNjc5Ljc3MDA0NSI+MzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iOC45NjkxMjgyMSIgeT0iNDUzLjQ0NjI5MyI+MDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjEiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTMwLjA2Mjg3OCIgeT0iNTU5Ljk1MTU4OSI+MTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjMiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjUxLjE1NjYyOCIgeT0iNjc5Ljc3MDA0NSI+MzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IisiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzQ5OTBFMiI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTMwLjA2Mjg3OCIgeT0iNDUzLjQ0NjI5MyI+KzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IisiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzQ5OTBFMiI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjUxLjE1NjYyOCIgeT0iNTU5Ljk1MTU4OSI+KzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IisiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzQ5OTBFMiI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzcyLjI1MDM3OCIgeT0iNjc5Ljc3MDA0NSI+KzwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjYiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNTAuODMyMDcyNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzcyLjI1MDM3OCIgeT0iNzg3LjQ4NTYyOCI+NjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 11: Illustration of foldLeft and foldRight

`foldLeft` and `foldRight` are equivalent if our binary operation is associative. For example, we can sum a `List[Int]` by folding in either direction, using `0` as our accumulator and addition as our operation:

```scala
List(1, 2, 3).foldLeft(0)(_ + _)
// res2: Int = 6

List(1, 2, 3).foldRight(0)(_ + _)
// res3: Int = 6
```

If we provide a non-associative operator the order of evaluation makes a difference. For example, if we fold using subtraction, we get different results in each direction:

```scala
List(1, 2, 3).foldLeft(0)(_ - _)
// res4: Int = -6

List(1, 2, 3).foldRight(0)(_ - _)
// res5: Int = 2
```

### 7.1.2 Exercise: Reflecting on Folds

Try using `foldLeft` and `foldRight` with an empty list as the accumulator and `::` as the binary operator. What results do you get in each case?

Folding from left to right reverses the list:

```scala
List(1, 2, 3).foldLeft(List.empty[Int])((a, i) => i :: a)
// res6: List[Int] = List(3, 2, 1)
```

Folding right to left copies the list, leaving the order intact:

```scala
List(1, 2, 3).foldRight(List.empty[Int])((i, a) => i :: a)
// res7: List[Int] = List(1, 2, 3)
```

Note that we have to carefully specify the type of the accumulator to avoid a type error. We use `List.empty[Int]` to avoid inferring the accumulator type as `Nil.type` or `List[Nothing]`:

```scala
List(1, 2, 3).foldRight(Nil)(_ :: _)
// <console>:13: error: type mismatch;
//  found   : List[Int]
//  required: scala.collection.immutable.Nil.type
//        List(1, 2, 3).foldRight(Nil)(_ :: _)
//                                       ^
```

### 7.1.3 Exercise: Scaf-fold-ing Other Methods

`foldLeft` and `foldRight` are very general methods. We can use them to implement many of the other high-level sequence operations we know. Prove this to yourself by implementing substitutes for `List's` `map`, `flatMap`, `filter`, and `sum` methods in terms of `foldRight`.

Here are the solutions:

```scala
def map[A, B](list: List[A])(func: A => B): List[B] =
  list.foldRight(List.empty[B]) { (item, accum) =>
    func(item) :: accum
  }

map(List(1, 2, 3))(_ * 2)
// res9: List[Int] = List(2, 4, 6)

def flatMap[A, B](list: List[A])(func: A => List[B]): List[B] =
  list.foldRight(List.empty[B]) { (item, accum) =>
    func(item) ::: accum
  }

flatMap(List(1, 2, 3))(a => List(a, a * 10, a * 100))
// res10: List[Int] = List(1, 10, 100, 2, 20, 200, 3, 30, 300)

def filter[A](list: List[A])(func: A => Boolean): List[A] =
  list.foldRight(List.empty[A]) { (item, accum) =>
    if(func(item)) item :: accum else accum
  }

filter(List(1, 2, 3))(_ % 2 == 1)
// res11: List[Int] = List(1, 3)
```

We’ve provided two definitions of `sum`, one using `scala.math.Numeric` (which recreates the built-in functionality accurately)…

```scala
import scala.math.Numeric

def sumWithNumeric[A](list: List[A])
      (implicit numeric: Numeric[A]): A =
  list.foldRight(numeric.zero)(numeric.plus)

sumWithNumeric(List(1, 2, 3))
// res13: Int = 6
```

and one using `cats.Monoid` (which is more appropriate to the content of this book):

```scala
import cats.Monoid

def sumWithMonoid[A](list: List[A])
      (implicit monoid: Monoid[A]): A =
  list.foldRight(monoid.empty)(monoid.combine)

import cats.instances.int._ // for Monoid

sumWithMonoid(List(1, 2, 3))
// res16: Int = 6
```

### 7.1.4 Foldable in Cats

Cats’ `Foldable` abstracts `foldLeft` and `foldRight` into a type class. Instances of `Foldable` define these two methods and inherit a host of derived methods. Cats provides out-of-the-box instances of `Foldable` for a handful of Scala data types: `List`, `Vector`, `Stream`, and `Option`.

We can summon instances as usual using `Foldable.apply` and call their implementations of `foldLeft` directly. Here is an example using `List`:

```scala
import cats.Foldable
import cats.instances.list._ // for Foldable

val ints = List(1, 2, 3)

Foldable[List].foldLeft(ints, 0)(_ + _)
// res1: Int = 6
```

Other sequences like `Vector` and `Stream` work in the same way. Here is an example using `Option`, which is treated like a sequence of zero or one elements:

```scala
import cats.instances.option._ // for Foldable

val maybeInt = Option(123)

Foldable[Option].foldLeft(maybeInt, 10)(_ * _)
// res3: Int = 1230
```

#### 7.1.4.1 Folding Right

`Foldable` defines `foldRight` differently to `foldLeft`, in terms of the `Eval` monad:

```scala
def foldRight[A, B](fa: F[A], lb: Eval[B])
                     (f: (A, Eval[B]) => Eval[B]): Eval[B]
```

Using `Eval` means folding is always *stack safe*, even when the collection’s default definition of `foldRight` is not. For example, the default implementation of `foldRight` for `Stream` is not stack safe. The longer the stream, the larger the stack requirements for the fold. A sufficiently large stream will trigger a `StackOverflowError`:

```scala
import cats.Eval
import cats.Foldable

def bigData = (1 to 100000).toStream

bigData.foldRight(0L)(_ + _)
// java.lang.StackOverflowError ...
```

Using `Foldable` forces us to use stack safe operations, which fixes the overflow exception:

```scala
import cats.instances.stream._ // for Foldable

val eval: Eval[Long] =
  Foldable[Stream].
    foldRight(bigData, Eval.now(0L)) { (num, eval) =>
      eval.map(_ + num)
    }

eval.value
// res7: Long = 5000050000
```

*Stack Safety in the Standard Library*

Stack safety isn’t typically an issue when using the standard library. The most commonly used collection types, such as `List` and `Vector`, provide stack safe implementations of `foldRight`:

```scala
(1 to 100000).toList.foldRight(0L)(_ + _)
// res8: Long = 5000050000

(1 to 100000).toVector.foldRight(0L)(_ + _)
// res9: Long = 5000050000
```

We’ve called out `Stream` because it is an exception to this rule. Whatever data type we’re using, though, it’s useful to know that `Eval` has our back.

#### 7.1.4.2 Folding with Monoids

`Foldable` provides us with a host of useful methods defined on top of `foldLeft`. Many of these are facsimiles of familiar methods from the standard library: `find`, `exists`, `forall`, `toList`, `isEmpty`, `nonEmpty`, and so on:

```scala
Foldable[Option].nonEmpty(Option(42))
// res10: Boolean = true

Foldable[List].find(List(1, 2, 3))(_ % 2 == 0)
// res11: Option[Int] = Some(2)
```

In addition to these familiar methods, Cats provides two methods that make use of `Monoids`:

- `combineAll` (and its alias `fold`) combines all elements in the sequence using their `Monoid`;
- `foldMap` maps a user-supplied function over the sequence and combines the results using a `Monoid`.

For example, we can use `combineAll` to sum over a `List[Int]`:

```scala
import cats.instances.int._ // for Monoid

Foldable[List].combineAll(List(1, 2, 3))
// res12: Int = 6
```

Alternatively, we can use `foldMap` to convert each `Int` to a `String` and concatenate them:

```scala
import cats.instances.string._ // for Monoid

Foldable[List].foldMap(List(1, 2, 3))(_.toString)
// res13: String = 123
```

Finally, we can compose `Foldables` to support deep traversal of nested sequences:

```scala
import cats.instances.vector._ // for Monoid

val ints = List(Vector(1, 2, 3), Vector(4, 5, 6))

(Foldable[List] compose Foldable[Vector]).combineAll(ints)
// res15: Int = 21
```

#### 7.1.4.3 Syntax for Foldable

Every method in `Foldable` is available in syntax form via [`cats.syntax.foldable`](http://typelevel.org/cats/api/cats/syntax/package$$foldable$). In each case, the first argument to the method on `Foldable` becomes the receiver of the method call:

```scala
import cats.syntax.foldable._ // for combineAll and foldMap

List(1, 2, 3).combineAll
// res16: Int = 6

List(1, 2, 3).foldMap(_.toString)
// res17: String = 123
```

*Explicits over Implicits*

Remember that Scala will only use an instance of `Foldable` if the method isn’t explicitly available on the receiver. For example, the following code will use the version of `foldLeft` defined on `List`:

```scala
List(1, 2, 3).foldLeft(0)(_ + _)
// res18: Int = 6
```

whereas the following generic code will use `Foldable`:

```scala
import scala.language.higherKinds

def sum[F[_]: Foldable](values: F[Int]): Int =
  values.foldLeft(0)(_ + _)
// sum: [F[_]](values: F[Int])(implicit evidence$1: cats.Foldable[F])Int
```

We typically don’t need to worry about this distinction. It’s a feature! We call the method we want and the compiler uses a `Foldable` when needed to ensure our code works as expected. If we need a stack-safe implementation of `foldRight`, using `Eval` as the accumulator is enough to force the compiler to select the method from Cats.

## 7.2 Traverse

`foldLeft` and `foldRight` are flexible iteration methods but they require us to do a lot of work to define accumulators and combinator functions. The `Traverse` type class is a higher level tool that leverages `Applicatives` to provide a more convenient, more lawful, pattern for iteration.

### 7.2.1 Traversing with Futures

We can demonstrate `Traverse` using the `Future.traverse` and `Future.sequence` methods in the Scala standard library. These methods provide `Future` -specific implementations of the traverse pattern. As an example, suppose we have a list of server hostnames and a method to poll a host for its uptime:

```scala
import scala.concurrent._
import scala.concurrent.duration._
import scala.concurrent.ExecutionContext.Implicits.global

val hostnames = List(
  "alpha.example.com",
  "beta.example.com",
  "gamma.demo.com"
)

def getUptime(hostname: String): Future[Int] =
  Future(hostname.length * 60) // just for demonstration
```

Now, suppose we want to poll all of the hosts and collect all of their uptimes. We can’t simply `map` over `hostnames` because the result—a `List[Future[Int]]` —would contain more than one `Future`. We need to reduce the results to a single `Future` to get something we can block on. Let’s start by doing this manually using a fold:

```scala
val allUptimes: Future[List[Int]] =
  hostnames.foldLeft(Future(List.empty[Int])) {
    (accum, host) =>
      val uptime = getUptime(host)
      for {
        accum  <- accum
        uptime <- uptime
      } yield accum :+ uptime
  }

Await.result(allUptimes, 1.second)
// res2: List[Int] = List(1020, 960, 840)
```

Intuitively, we iterate over `hostnames`, call `func` for each item, and combine the results into a list. This sounds simple, but the code is fairly unwieldy because of the need to create and combine `Futures` at every iteration. We can improve on things greatly using `Future.traverse`, which is tailor-made for this pattern:

```scala
val allUptimes: Future[List[Int]] =
  Future.traverse(hostnames)(getUptime)

Await.result(allUptimes, 1.second)
// res3: List[Int] = List(1020, 960, 840)
```

This is much clearer and more concise—let’s see how it works. If we ignore distractions like `CanBuildFrom` and `ExecutionContext`, the implementation of `Future.traverse` in the standard library looks like this:

```scala
def traverse[A, B](values: List[A])
    (func: A => Future[B]): Future[List[B]] =
  values.foldLeft(Future(List.empty[B])) { (accum, host) =>
    val item = func(host)
    for {
      accum <- accum
      item  <- item
    } yield accum :+ item
  }
```

This is essentially the same as our example code above. `Future.traverse` is abstracting away the pain of folding and defining accumulators and combination functions. It gives us a clean high-level interface to do what we want:

- start with a `List[A]`;
- provide a function `A => Future[B]`;
- end up with a `Future[List[B]]`.

The standard library also provides another method, `Future.sequence`, that assumes we’re starting with a `List[Future[B]]` and don’t need to provide an identity function:

```scala
object Future {
  def sequence[B](futures: List[Future[B]]): Future[List[B]] =
    traverse(futures)(identity)

  // etc...
}
```

In this case the intuitive understanding is even simpler:

- start with a `List[Future[A]]`;
- end up with a `Future[List[A]]`.

`Future.traverse` and `Future.sequence` solve a very specific problem: they allow us to iterate over a sequence of `Futures` and accumulate a result. The simplified examples above only work with `Lists`, but the real `Future.traverse` and `Future.sequence` work with any standard Scala collection.

Cats’ `Traverse` type class generalises these patterns to work with any type of `Applicative`: `Future`, `Option`, `Validated`, and so on. We’ll approach `Traverse` in the next sections in two steps: first we’ll generalise over the `Applicative`, then we’ll generalise over the sequence type. We’ll end up with an extremely valuable tool that trivialises many operations involving sequences and other data types.

### 7.2.2 Traversing with Applicatives

If we squint, we’ll see that we can rewrite `traverse` in terms of an `Applicative`. Our accumulator from the example above:

```scala
Future(List.empty[Int])
```

is equivalent to `Applicative.pure`:

```scala
import cats.Applicative
import cats.instances.future._   // for Applicative
import cats.syntax.applicative._ // for pure

List.empty[Int].pure[Future]
```

Our combinator, which used to be this:

```scala
def oldCombine(
  accum : Future[List[Int]],
  host  : String
): Future[List[Int]] = {
  val uptime = getUptime(host)
  for {
    accum  <- accum
    uptime <- uptime
  } yield accum :+ uptime
}
```

is now equivalent to `Semigroupal.combine`:

```scala
import cats.syntax.apply._ // for mapN

// Combining accumulator and hostname using an Applicative:
def newCombine(accum: Future[List[Int]],
      host: String): Future[List[Int]] =
  (accum, getUptime(host)).mapN(_ :+ _)
```

By substituting these snippets back into the definition of `traverse` we can generalise it to to work with any `Applicative`:

```scala
import scala.language.higherKinds

def listTraverse[F[_]: Applicative, A, B]
      (list: List[A])(func: A => F[B]): F[List[B]] =
  list.foldLeft(List.empty[B].pure[F]) { (accum, item) =>
    (accum, func(item)).mapN(_ :+ _)
  }

def listSequence[F[_]: Applicative, B]
      (list: List[F[B]]): F[List[B]] =
  listTraverse(list)(identity)
```

We can use `listTraverse` to re-implement our uptime example:

```scala
val totalUptime = listTraverse(hostnames)(getUptime)

Await.result(totalUptime, 1.second)
// res11: List[Int] = List(1020, 960, 840)
```

or we can use it with other `Applicative` data types as shown in the following exercises.

#### 7.2.2.1 Exercise: Traversing with Vectors

What is the result of the following?

```scala
import cats.instances.vector._ // for Applicative

listSequence(List(Vector(1, 2), Vector(3, 4)))
```

The argument is of type `List[Vector[Int]]`, so we’re using the `Applicative` for `Vector` and the return type is going to be `Vector[List[Int]]`.

`Vector` is a monad, so its semigroupal `combine` function is based on `flatMap`. We’ll end up with a `Vector` of `Lists` of all the possible combinations of `List(1, 2)` and `List(3, 4)`:

```scala
listSequence(List(Vector(1, 2), Vector(3, 4)))
// res14: scala.collection.immutable.Vector[List[Int]] = Vector(List(1, 3), List(1, 4), List(2, 3), List(2, 4))
```

What about a list of three parameters?

```scala
listSequence(List(Vector(1, 2), Vector(3, 4), Vector(5, 6)))
```

With three items in the input list, we end up with combinations of three `Ints`: one from the first item, one from the second, and one from the third:

```scala
listSequence(List(Vector(1, 2), Vector(3, 4), Vector(5, 6)))
// res16: scala.collection.immutable.Vector[List[Int]] = Vector(List(1, 3, 5), List(1, 3, 6), List(1, 4, 5), List(1, 4, 6), List(2, 3, 5), List(2, 3, 6), List(2, 4, 5), List(2, 4, 6))
```

#### 7.2.2.2 Exercise: Traversing with Options

Here’s an example that uses `Options`:

```scala
import cats.instances.option._ // for Applicative

def process(inputs: List[Int]) =
  listTraverse(inputs)(n => if(n % 2 == 0) Some(n) else None)
```

What is the return type of this method? What does it produce for the following inputs?

```scala
process(List(2, 4, 6))
process(List(1, 2, 3))
```

The arguments to `listTraverse` are of types `List[Int]` and `Int => Option[Int]`, so the return type is `Option[List[Int]]`. Again, `Option` is a monad, so the semigroupal `combine` function follows from `flatMap`. The semantics are therefore fail-fast error handling: if all inputs are even, we get a list of outputs. Otherwise we get `None`:

```scala
process(List(2, 4, 6))
// res20: Option[List[Int]] = Some(List(2, 4, 6))

process(List(1, 2, 3))
// res21: Option[List[Int]] = None
```

#### 7.2.2.3 Exercise: Traversing with Validated

Finally, here is an example that uses `Validated`:

```scala
import cats.data.Validated
import cats.instances.list._ // for Monoid

type ErrorsOr[A] = Validated[List[String], A]

def process(inputs: List[Int]): ErrorsOr[List[Int]] =
  listTraverse(inputs) { n =>
    if(n % 2 == 0) {
      Validated.valid(n)
    } else {
      Validated.invalid(List(s"$n is not even"))
    }
  }
```

What does this method produce for the following inputs?

```scala
process(List(2, 4, 6))
process(List(1, 2, 3))
```

The return type here is `ErrorsOr[List[Int]]`, which expands to `Validated[List[String], List[Int]]`. The semantics for semigroupal `combine` on validated are accumulating error handling, so the result is either a list of even `Ints`, or a list of errors detailing which `Ints` failed the test:

```scala
process(List(2, 4, 6))
// res26: ErrorsOr[List[Int]] = Valid(List(2, 4, 6))

process(List(1, 2, 3))
// res27: ErrorsOr[List[Int]] = Invalid(List(1 is not even, 3 is not even))
```

### 7.2.3 Traverse in Cats

Our `listTraverse` and `listSequence` methods work with any type of `Applicative`, but they only work with one type of sequence: `List`. We can generalise over different sequence types using a type class, which brings us to Cats’ `Traverse`. Here’s the abbreviated definition:

```scala
package cats

trait Traverse[F[_]] {
  def traverse[G[_]: Applicative, A, B]
      (inputs: F[A])(func: A => G[B]): G[F[B]]

  def sequence[G[_]: Applicative, B]
      (inputs: F[G[B]]): G[F[B]] =
    traverse(inputs)(identity)
}
```

Cats provides instances of `Traverse` for `List`, `Vector`, `Stream`, `Option`, `Either`, and a variety of other types. We can summon instances as usual using `Traverse.apply` and use the `traverse` and `sequence` methods as described in the previous section:

```scala
import cats.Traverse
import cats.instances.future._ // for Applicative
import cats.instances.list._   // for Traverse

val totalUptime: Future[List[Int]] =
  Traverse[List].traverse(hostnames)(getUptime)

Await.result(totalUptime, 1.second)
// res1: List[Int] = List(1020, 960, 840)

val numbers = List(Future(1), Future(2), Future(3))

val numbers2: Future[List[Int]] =
  Traverse[List].sequence(numbers)

Await.result(numbers2, 1.second)
// res3: List[Int] = List(1, 2, 3)
```

There are also syntax versions of the methods, imported via [`cats.syntax.traverse`](http://typelevel.org/cats/api/cats/syntax/package$$traverse$):

```scala
import cats.syntax.traverse._ // for sequence and traverse

Await.result(hostnames.traverse(getUptime), 1.second)
// res4: List[Int] = List(1020, 960, 840)

Await.result(numbers.sequence, 1.second)
// res5: List[Int] = List(1, 2, 3)
```

As you can see, this is much more compact and readable than the `foldLeft` code we started with earlier this chapter!

## 7.3 Summary

In this chapter we were introduced to `Foldable` and `Traverse`, two type classes for iterating over sequences.

`Foldable` abstracts the `foldLeft` and `foldRight` methods we know from collections in the standard library. It adds stack-safe implementations of these methods to a handful of extra data types, and defines a host of situationally useful additions. That said, `Foldable` doesn’t introduce much that we didn’t already know.

The real power comes from `Traverse`, which abstracts and generalises the `traverse` and `sequence` methods we know from `Future`. Using these methods we can turn an `F[G[A]]` into a `G[F[A]]` for any `F` with an instance of `Traverse` and any `G` with an instance of `Applicative`. In terms of the reduction we get in lines of code, `Traverse` is one of the most powerful patterns in this book. We can reduce `folds` of many lines down to a single `foo.traverse`.

---

…and with that, we’ve finished all of the theory in this book. There’s plenty more to come, though, as we put everything we’ve learned into practice in a series of in-depth case studies in Part II!

## 8 Case Study: Testing Asynchronous Code

We’ll start with a straightforward case study: how to simplify unit tests for asynchronous code by making them synchronous.

Let’s return to the example from Chapter 7 where we’re measuring the uptime on a set of servers. We’ll flesh out the code into a more complete structure. There will be two components. The first is an `UptimeClient` that polls remote servers for their uptime:

```scala
import scala.concurrent.Future

trait UptimeClient {
  def getUptime(hostname: String): Future[Int]
}
```

We’ll also have an `UptimeService` that maintains a list of servers and allows the user to poll them for their total uptime:

```scala
import cats.instances.future._ // for Applicative
import cats.instances.list._   // for Traverse
import cats.syntax.traverse._  // for traverse
import scala.concurrent.ExecutionContext.Implicits.global

class UptimeService(client: UptimeClient) {
  def getTotalUptime(hostnames: List[String]): Future[Int] =
    hostnames.traverse(client.getUptime).map(_.sum)
}
```

We’ve modelled `UptimeClient` as a trait because we’re going to want to stub it out in unit tests. For example, we can write a test client that allows us to provide dummy data rather than calling out to actual servers:

```scala
class TestUptimeClient(hosts: Map[String, Int]) extends UptimeClient {
  def getUptime(hostname: String): Future[Int] =
    Future.successful(hosts.getOrElse(hostname, 0))
}
```

Now, suppose we’re writing unit tests for `UptimeService`. We want to test its ability to sum values, regardless of where it is getting them from. Here’s an example:

```scala
def testTotalUptime() = {
  val hosts    = Map("host1" -> 10, "host2" -> 6)
  val client   = new TestUptimeClient(hosts)
  val service  = new UptimeService(client)
  val actual   = service.getTotalUptime(hosts.keys.toList)
  val expected = hosts.values.sum
  assert(actual == expected)
}
// <console>:31: warning: scala.concurrent.Future[Int] and Int are unrelated: they will most likely never compare equal
//          assert(actual == expected)
//                        ^
// error: No warnings can be incurred under -Xfatal-warnings.
```

The code doesn’t compile because we’ve made a classic error [^12]. We forgot that our application code is asynchronous. Our `actual` result is of type `Future[Int]` and our `expected` result is of type `Int`. We can’t compare them directly!

There are a couple of ways to solve this problem. We could alter our test code to accommodate the asynchronousness. However, there is another alternative. Let’s make our service code synchronous so our test works without modification!

## 8.1 Abstracting over Type Constructors

We need to implement two versions of `UptimeClient`: an asynchronous one for use in production and a synchronous one for use in our unit tests:

```scala
trait RealUptimeClient extends UptimeClient {
  def getUptime(hostname: String): Future[Int]
}

trait TestUptimeClient extends UptimeClient {
  def getUptime(hostname: String): Int
}
```

The question is: what result type should we give to the abstract method in `UptimeClient`? We need to abstract over `Future[Int]` and `Int`:

```scala
trait UptimeClient {
  def getUptime(hostname: String): ???
}
```

At first this may seem difficult. We want to retain the `Int` part from each type but “throw away” the `Future` part in the test code. Fortunately, Cats provides a solution in terms of the *identity type*, `Id`, that we discussed way back in Section 4.3. `Id` allows us to “wrap” types in a type constructor without changing their meaning:

```scala
package cats

type Id[A] = A
```

`Id` allows us to abstract over the return types in `UptimeClient`. Implement this now:

- write a trait definition for `UptimeClient` that accepts a type constructor `F[_]` as a parameter;
- extend it with two traits, `RealUptimeClient` and `TestUptimeClient`, that bind `F` to `Future` and `Id` respectively;
- write out the method signature for `getUptime` in each case to verify that it compiles.

Here’s the implementation:

```scala
import scala.language.higherKinds
import cats.Id

trait UptimeClient[F[_]] {
  def getUptime(hostname: String): F[Int]
}

trait RealUptimeClient extends UptimeClient[Future] {
  def getUptime(hostname: String): Future[Int]
}

trait TestUptimeClient extends UptimeClient[Id] {
  def getUptime(hostname: String): Id[Int]
}
```

Note that, because `Id[A]` is just a simple alias for `A`, we don’t need to refer to the type in `TestUptimeClient` as `Id[Int]` —we can simply write `Int` instead:

```scala
trait TestUptimeClient extends UptimeClient[Id] {
  def getUptime(hostname: String): Int
}
```

Of course, technically speaking we don’t need to redeclare `getUptime` in `RealUptimeClient` or `TestUptimeClient`. However, writing everything out helps illustrate the technique.

You should now be able to flesh your definition of `TestUptimeClient` out into a full class based on a `Map[String, Int]` as before.

The final code is similar to our original implementation of `TestUptimeClient`, except we no longer need the call to `Future.successful`:

```scala
class TestUptimeClient(hosts: Map[String, Int])
  extends UptimeClient[Id] {
  def getUptime(hostname: String): Int =
    hosts.getOrElse(hostname, 0)
}
```

## 8.2 Abstracting over Monads

Let’s turn our attention to `UptimeService`. We need to rewrite it to abstract over the two types of `UptimeClient`. We’ll do this in two stages: first we’ll rewrite the class and method signatures, then the method bodies. Starting with the method signatures:

- comment out the body of `getTotalUptime` (replace it with `???` to make everything compile);
- add a type parameter `F[_]` to `UptimeService` and pass it on to `UptimeClient`.

The code should look like this:

```scala
class UptimeService[F[_]](client: UptimeClient[F]) {
  def getTotalUptime(hostnames: List[String]): F[Int] =
    ???
    // hostnames.traverse(client.getUptime).map(_.sum)
}
```

Now uncomment the body of `getTotalUptime`. You should get a compilation error similar to the following:

```scala
// <console>:28: error: could not find implicit value for
//               evidence parameter of type cats.Applicative[F]
//            hostnames.traverse(client.getUptime).map(_.sum)
//                              ^
```

The problem here is that `traverse` only works on sequences of values that have an `Applicative`. In our original code we were traversing a `List[Future[Int]]`. There is an applicative for `Future` so that was fine. In this version we are traversing a `List[F[Int]]`. We need to *prove* to the compiler that `F` has an `Applicative`. Do this by adding an implicit constructor parameter to `UptimeService`.

We can write this as an implicit parameter:

```scala
import cats.Applicative
import cats.syntax.functor._ // for map

class UptimeService[F[_]](client: UptimeClient[F])
    (implicit a: Applicative[F]) {

  def getTotalUptime(hostnames: List[String]): F[Int] =
    hostnames.traverse(client.getUptime).map(_.sum)
}
```

or more tersely as a context bound:

```scala
class UptimeService[F[_]: Applicative]
    (client: UptimeClient[F]) {

  def getTotalUptime(hostnames: List[String]): F[Int] =
    hostnames.traverse(client.getUptime).map(_.sum)
}
```

Note that we need to import `cats.syntax.functor` as well as `cats.Applicative`. This is because we’re switching from using `future.map` to the Cats’ generic extension method that requires an implicit `Functor` parameter.

Finally, let’s turn our attention to our unit tests. Our test code now works as intended without any modification. We create an instance of `TestUptimeClient` and wrap it in an `UptimeService`. This effectively binds `F` to `Id`, allowing the rest of the code to operate synchronously without worrying about monads or applicatives:

```scala
def testTotalUptime() = {
  val hosts    = Map("host1" -> 10, "host2" -> 6)
  val client   = new TestUptimeClient(hosts)
  val service  = new UptimeService(client)
  val actual   = service.getTotalUptime(hosts.keys.toList)
  val expected = hosts.values.sum
  assert(actual == expected)
}

testTotalUptime()
```

## 8.3 Summary

This case study provides an example of how Cats can help us abstract over different computational scenarios. We used the `Applicative` type class to abstract over asynchronous and synchronous code. Leaning on a functional abstraction allows us to specify the sequence of computations we want to perform without worrying about the details of the implementation.

Back in Figure 10, we showed a “stack” of computational type classes that are meant for exactly this kind of abstraction. Type classes like `Functor`, `Applicative`, `Monad`, and `Traverse` provide abstract implementations of patterns such as mapping, zipping, sequencing, and iteration. The mathematical laws on those types ensure that they work together with a consistent set of semantics.

We used `Applicative` in this case study because it was the least powerful type class that did what we needed. If we had required `flatMap`, we could have swapped out `Applicative` for `Monad`. If we had needed to abstract over different sequence types, we could have used `Traverse`. There are also type classes like `ApplicativeError` and `MonadError` that help model failures as well as successful computations.

Let’s move on now to a more complex case study where type classes will help us produce something more interesting: a map-reduce-style framework for parallel processing.

## 9 Case Study: Map-Reduce

In this case study we’re going to implement a simple-but-powerful parallel processing framework using `Monoids`, `Functors`, and a host of other goodies.

If you have used Hadoop or otherwise worked in “big data” you will have heard of [MapReduce](http://research.google.com/archive/map-reduce.html), which is a programming model for doing parallel data processing across clusters of machines (aka “nodes”). As the name suggests, the model is built around a *map* phase, which is the same `map` function we know from Scala and the `Functor` type class, and a *reduce* phase, which we usually call `fold` [^13] in Scala.

## 9.1 Parallelizing map and fold

Recall the general signature for `map` is to apply a function `A => B` to a `F[A]`, returning a `F[B]`:

![Figure 12: Type chart: functor map](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE1NjdweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE1NjcgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MCAoMzM3NjIpIC0gaHR0cDovL3d3dy5ib2hlbWlhbmNvZGluZy5jb20vc2tldGNoIC0tPgogICAgPHRpdGxlPmdlbmVyaWMtbWFwPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMSIgY3g9IjgwIiBjeT0iODAiIHJ4PSI4MCIgcnk9IjgwIj48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTMiIGN4PSI2MzIiIGN5PSIxNDAiIHJ4PSI4MCIgcnk9IjgwIj48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTUiIHBvaW50cz0iOTQ1LjU5NTA4NiAxOTQgODkyLjY5NDQxNCAyMjEuODExNTI5IDkwMi43OTc1NDMgMTYyLjkwNTc2NSA4NjAgMTIxLjE4ODQ3MSA5MTkuMTQ0NzUgMTEyLjU5NDIzNSA5NDUuNTk1MDg2IDU5IDk3Mi4wNDU0MjMgMTEyLjU5NDIzNSAxMDMxLjE5MDE3IDEyMS4xODg0NzEgOTg4LjM5MjYzIDE2Mi45MDU3NjUgOTk4LjQ5NTc1OSAyMjEuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzEuMTkwMTczIiBoZWlnaHQ9IjE2Mi44MTE1MjkiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNyIgcG9pbnRzPSI4NS41OTUwODY1IDEzNSAzMi42OTQ0MTM4IDE2Mi44MTE1MjkgNDIuNzk3NTQzMiAxMDMuOTA1NzY1IC0xLjE3MjM5NTUxZS0xMyA2Mi4xODg0NzA1IDU5LjE0NDc1MDEgNTMuNTk0MjM1MyA4NS41OTUwODY1IDAgMTEyLjA0NTQyMyA1My41OTQyMzUzIDE3MS4xOTAxNzMgNjIuMTg4NDcwNSAxMjguMzkyNjMgMTAzLjkwNTc2NSAxMzguNDk1NzU5IDE2Mi44MTE1MjkiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay04IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3MS4xOTAxNzMiIGhlaWdodD0iMTYyLjgxMTUyOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC05IiBwb2ludHM9Ijc1NCAxMjAgNzk0IDEyMCA3OTQgMTAwIDgzNCAxMzkuNDk3NzY3IDc5NCAxODAgNzk0IDE2MCA3NTQgMTYwIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODAiIGhlaWdodD0iODAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTEiIHg9IjE2NCIgeT0iMzciIHdpZHRoPSIyMDAiIGhlaWdodD0iMjAwIiByeD0iOCI+PC9yZWN0PgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTEyIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xMSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTEzIiB4PSIxMjA0IiB5PSIzNyIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0iZ2VuZXJpYy1tYXAiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE1NjciIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxODQuMDAwMDAwLCA1Ny4wMDAwMDApIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiI+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEiIG1hc2s9InVybCgjbWFzay0yKSIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay00KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay02KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMjIwLjAwMDAwMCwgNTcuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stOCkiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiMwMDAwMDAiIHhsaW5rOmhyZWY9IiNwYXRoLTkiPjwvdXNlPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjEwODQgMTIwIDExMjQgMTIwIDExMjQgMTAwIDExNjQgMTM5LjQ5Nzc2NyAxMTI0IDE4MCAxMTI0IDE2MCAxMDg0IDE2MCI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iRltBXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjEzLjYiIHk9IjMxNCI+RltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkZbQl0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEyNTcuNiIgeT0iMzE0Ij5GW0JdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1CIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI3MjguNCIgeT0iMzE0Ij5BID0mZ3Q7IEI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx1c2UgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xMikiIHN0cm9rZS13aWR0aD0iOCIgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgICAgICA8dXNlIGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTQpIiBzdHJva2Utd2lkdGg9IjgiIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICAgICAgPHRleHQgaWQ9Im1hcCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjQwNC40IiB5PSIxNTUiPm1hcDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 12: Type chart: functor map

`map` transforms each individual element in a sequence independently. We can easily parallelize `map` because there are no dependencies between the transformations applied to different elements (the type signature of the function `A => B` shows us this, assuming we don’t use side-effects not reflected in the types).

What about `fold`? We can implement this step with an instance of `Foldable`. Not every functor also has an instance of foldable but we can implement a map-reduce system on top of any data type that has both of these type classes. Our reduction step becomes a `foldLeft` over the results of the distributed `map`.

![Figure 13: Type chart: fold](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMjQwMHB4IiBoZWlnaHQ9IjM2MHB4IiB2aWV3Qm94PSIwIDAgMjQwMCAzNjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQxLjIgKDM1Mzk3KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5nZW5lcmljLWZvbGRsZWZ0PC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMSIgY3g9IjEzNzMiIGN5PSIxNDAiIHJ4PSI4MCIgcnk9IjgwIj48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTMiIHBvaW50cz0iMjA0Ny41OTUwOSAxOTIgMTk5NC42OTQ0MSAyMTkuODExNTI5IDIwMDQuNzk3NTQgMTYwLjkwNTc2NSAxOTYyIDExOS4xODg0NzEgMjAyMS4xNDQ3NSAxMTAuNTk0MjM1IDIwNDcuNTk1MDkgNTcgMjA3NC4wNDU0MiAxMTAuNTk0MjM1IDIxMzMuMTkwMTcgMTE5LjE4ODQ3MSAyMDkwLjM5MjYzIDE2MC45MDU3NjUgMjEwMC40OTU3NiAyMTkuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzEuMTkwMTczIiBoZWlnaHQ9IjE2Mi44MTE1MjkiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNSIgcG9pbnRzPSIxMTc5LjU5NTA5IDE5NCAxMTI2LjY5NDQxIDIyMS44MTE1MjkgMTEzNi43OTc1NCAxNjIuOTA1NzY1IDEwOTQgMTIxLjE4ODQ3MSAxMTUzLjE0NDc1IDExMi41OTQyMzUgMTE3OS41OTUwOSA1OSAxMjA2LjA0NTQyIDExMi41OTQyMzUgMTI2NS4xOTAxNyAxMjEuMTg4NDcxIDEyMjIuMzkyNjMgMTYyLjkwNTc2NSAxMjMyLjQ5NTc2IDIyMS44MTE1MjkiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay02IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3MS4xOTAxNzMiIGhlaWdodD0iMTYyLjgxMTUyOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC03IiBwb2ludHM9IjE2OTIuNTk1MDkgMTk1IDE2MzkuNjk0NDEgMjIyLjgxMTUyOSAxNjQ5Ljc5NzU0IDE2My45MDU3NjUgMTYwNyAxMjIuMTg4NDcxIDE2NjYuMTQ0NzUgMTEzLjU5NDIzNSAxNjkyLjU5NTA5IDYwIDE3MTkuMDQ1NDIgMTEzLjU5NDIzNSAxNzc4LjE5MDE3IDEyMi4xODg0NzEgMTczNS4zOTI2MyAxNjMuOTA1NzY1IDE3NDUuNDk1NzYgMjIyLjgxMTUyOSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTgiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTcxLjE5MDE3MyIgaGVpZ2h0PSIxNjIuODExNTI5IiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTkiIHBvaW50cz0iOTI2LjU5NTA4NiAxOTQgODczLjY5NDQxNCAyMjEuODExNTI5IDg4My43OTc1NDMgMTYyLjkwNTc2NSA4NDEgMTIxLjE4ODQ3MSA5MDAuMTQ0NzUgMTEyLjU5NDIzNSA5MjYuNTk1MDg2IDU5IDk1My4wNDU0MjMgMTEyLjU5NDIzNSAxMDEyLjE5MDE3IDEyMS4xODg0NzEgOTY5LjM5MjYzIDE2Mi45MDU3NjUgOTc5LjQ5NTc1OSAyMjEuODExNTI5Ij48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTcxLjE5MDE3MyIgaGVpZ2h0PSIxNjIuODExNTI5IiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTExIiBwb2ludHM9IjE0OTggMTIwIDE1MzggMTIwIDE1MzggMTAwIDE1NzggMTM5LjQ5Nzc2NyAxNTM4IDE4MCAxNTM4IDE2MCAxNDk4IDE2MCI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTEyIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjgwIiBoZWlnaHQ9IjgwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xMyIgY3g9IjEyNSIgY3k9IjExOCIgcng9IjgwIiByeT0iODAiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTMiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xNSIgY3g9IjEwMyIgY3k9Ijk4IiByeD0iODAiIHJ5PSI4MCI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE2IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE2MCIgaGVpZ2h0PSIxNjAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTE3IiBjeD0iODAiIGN5PSI4MCIgcng9IjgwIiByeT0iODAiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xOCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIxNjAiIGhlaWdodD0iMTYwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgIDwvZGVmcz4KICAgIDxnIGlkPSJQYWdlLTEiIHN0cm9rZT0ibm9uZSIgc3Ryb2tlLXdpZHRoPSIxIiBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPgogICAgICAgIDxnIGlkPSJnZW5lcmljLWZvbGRsZWZ0Ij4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIyNDAwIiBoZWlnaHQ9IjM2MCI+PC9yZWN0PgogICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTIpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTYpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTgpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTEwKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgPHVzZSBpZD0iUGF0aC0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xMikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iIzAwMDAwMCIgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjE4MjYgMTIwIDE4NjYgMTIwIDE4NjYgMTAwIDE5MDYgMTM5LjQ5Nzc2NyAxODY2IDE4MCAxODY2IDE2MCAxODI2IDE2MCI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iRltBXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzEwLjEiIHk9IjMxNCI+RltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjIwMzYuNCIgeT0iMzE0Ij5CPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iKEIsLUEpLT0mZ3Q7LUIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEzMDMuNCIgeT0iMzE0Ij4oQiwgQSkgPSZndDsgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjkxNy40IiB5PSIzMTQiPkI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMjYxLjAwMDAwMCwgNDAuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBtYXNrPSJ1cmwoI21hc2stMTQpIiB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEiIG1hc2s9InVybCgjbWFzay0xNikiIHhsaW5rOmhyZWY9IiNwYXRoLTE1Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgbWFzaz0idXJsKCNtYXNrLTE4KSIgeGxpbms6aHJlZj0iI3BhdGgtMTciPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJmb2xkTGVmdCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjUwMC44IiB5PSIxNTUiPmZvbGRMZWZ0PC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iLCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEwMzIuNiIgeT0iMTUxIj4sPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 13: Type chart: fold

By distributing the reduce step we lose control over the order of traversal. Our overall reduction may not be entirely left-to-right—we may reduce left-to-right across several subsequences and then combine the results. To ensure correctness we need a reduction operation that is *associative*:

```scala
reduce(a1, reduce(a2, a3)) == reduce(reduce(a1, a2), a3)
```

If we have associativity, we can arbitrarily distribute work between our nodes provided the subsequences at every node stay in the same order as the initial dataset.

Our fold operation requires us to seed the computation with an element of type `B`. Since fold may be split into an arbitrary number of parallel steps, the seed should not affect the result of the computation. This naturally requires the seed to be an *identity* element:

```scala
reduce(seed, a1) == reduce(a1, seed) == a1
```

In summary, our parallel fold will yield the correct results if:

- we require the reducer function to be associative;
- we seed the computation with the identity of this function.

What does this pattern sound like? That’s right, we’ve come full circle back to `Monoid`, the first type class we discussed in this book. We are not the first to recognise the importance of monoids. The [monoid design pattern for map-reduce jobs](http://arxiv.org/abs/1304.7544) is at the core of recent big data systems such as Twitter’s [Summingbird](https://github.com/twitter/summingbird).

In this project we’re going to implement a very simple single-machine map-reduce. We’ll start by implementing a method called `foldMap` to model the data-flow we need.

## 9.2 Implementing foldMap

We saw `foldMap` briefly back when we covered `Foldable`. It is one of the derived operations that sits on top of `foldLeft` and `foldRight`. However, rather than use `Foldable`, we will re-implement `foldMap` here ourselves as it will provide useful insight into the structure of map-reduce.

Start by writing out the signature of `foldMap`. It should accept the following parameters:

- a sequence of type `Vector[A]`;
- a function of type `A => B`, where there is a `Monoid` for `B`;

You will have to add implicit parameters or context bounds to complete the type signature.

```scala
import cats.Monoid

/** Single-threaded map-reduce function.
  * Maps \`func\` over \`values\` and reduces using a \`Monoid[B]\`.
  */
def foldMap[A, B: Monoid](values: Vector[A])(func: A => B): B =
  ???
```

Now implement the body of `foldMap`. Use the flow chart in Figure 14 as a guide to the steps required:

1. start with a sequence of items of type `A`;
2. map over the list to produce a sequence of items of type `B`;
3. use the `Monoid` to reduce the items to a single `B`.
![Figure 14: foldMap algorithm](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTQyMHB4IiBoZWlnaHQ9IjEwNDFweCIgdmlld0JveD0iMCAwIDE0MjAgMTA0MSIgdmVyc2lvbj0iMS4xIiB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHhtbG5zOnhsaW5rPSJodHRwOi8vd3d3LnczLm9yZy8xOTk5L3hsaW5rIj4KICAgIDwhLS0gR2VuZXJhdG9yOiBTa2V0Y2ggNDIgKDM2NzgxKSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5mb2xkLW1hcDwvdGl0bGU+CiAgICA8ZGVzYz5DcmVhdGVkIHdpdGggU2tldGNoLjwvZGVzYz4KICAgIDxkZWZzPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTEiIHg9IjAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItMiI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMyIgcG9pbnRzPSI1MC41OTUwODY1IDc2LjE4MDY4NjUgMjQuMjY5ODc1MyA5MC4wMjA2NjkxIDI5LjI5NzU0MzIgNjAuNzA3MTE1NiA4IDM5Ljk0NzE0MTggMzcuNDMyNDgwOSAzNS42NzAzNTIgNTAuNTk1MDg2NSA5IDYzLjc1NzY5MjEgMzUuNjcwMzUyIDkzLjE5MDE3MjkgMzkuOTQ3MTQxOCA3MS44OTI2Mjk3IDYwLjcwNzExNTYgNzYuOTIwMjk3NyA5MC4wMjA2NjkxIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtNSIgeD0iMCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci02Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC03IiB4PSIxMDAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItOCI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtOSIgeD0iMjAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTEwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0xMSIgcG9pbnRzPSI1MC41OTUwODY1IDc2LjE4MDY4NjUgMjQuMjY5ODc1MyA5MC4wMjA2NjkxIDI5LjI5NzU0MzIgNjAuNzA3MTE1NiA4IDM5Ljk0NzE0MTggMzcuNDMyNDgwOSAzNS42NzAzNTIgNTAuNTk1MDg2NSA5IDYzLjc1NzY5MjEgMzUuNjcwMzUyIDkzLjE5MDE3MjkgMzkuOTQ3MTQxOCA3MS44OTI2Mjk3IDYwLjcwNzExNTYgNzYuOTIwMjk3NyA5MC4wMjA2NjkxIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTIiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODUuMTkwMTcyOSIgaGVpZ2h0PSI4MS4wMjA2NjkxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0xMyIgcG9pbnRzPSIxNDkuNTk1MDg2IDc2LjE4MDY4NjUgMTIzLjI2OTg3NSA5MC4wMjA2NjkxIDEyOC4yOTc1NDMgNjAuNzA3MTE1NiAxMDcgMzkuOTQ3MTQxOCAxMzYuNDMyNDgxIDM1LjY3MDM1MiAxNDkuNTk1MDg2IDkgMTYyLjc1NzY5MiAzNS42NzAzNTIgMTkyLjE5MDE3MyAzOS45NDcxNDE4IDE3MC44OTI2MyA2MC43MDcxMTU2IDE3NS45MjAyOTggOTAuMDIwNjY5MSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE0IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9Ijg1LjE5MDE3MjkiIGhlaWdodD0iODEuMDIwNjY5MSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMTUiIHBvaW50cz0iMjQ5LjU5NTA4NiA3Ni4xODA2ODY1IDIyMy4yNjk4NzUgOTAuMDIwNjY5MSAyMjguMjk3NTQzIDYwLjcwNzExNTYgMjA3IDM5Ljk0NzE0MTggMjM2LjQzMjQ4MSAzNS42NzAzNTIgMjQ5LjU5NTA4NiA5IDI2Mi43NTc2OTIgMzUuNjcwMzUyIDI5Mi4xOTAxNzMgMzkuOTQ3MTQxOCAyNzAuODkyNjMgNjAuNzA3MTE1NiAyNzUuOTIwMjk4IDkwLjAyMDY2OTEiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTE3IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTE4Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xOSIgeD0iMTAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTIwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0yMSIgeD0iMjAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTIyIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0yMyIgY3g9IjUwLjUiIGN5PSI1MC41IiByeD0iMzYuNSIgcnk9IjM2LjUiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0yNCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI3MyIgaGVpZ2h0PSI3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTIzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMjUiIGN4PSIxNTAuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTI2IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMjUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0yNyIgY3g9IjI1MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMjgiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNzMiIGhlaWdodD0iNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0yNyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgPC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImZvbGQtbWFwIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0zIiBmaWxsPSIjRkZGRkZGIiB4PSIwIiB5PSIwIiB3aWR0aD0iMTQyMCIgaGVpZ2h0PSIxMDQxIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJyZWR1Y2VkLUIiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDY1Mi4wMDAwMDAsIDc4MC4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItMikiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHktMTgiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxnIGlkPSJtYXBwZWQtQiIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNTUyLjAwMDAwMCwgNDgwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9IlJlY3RhbmdsZSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci02KSIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTgpIiB4bGluazpocmVmPSIjcGF0aC03Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC03Ij48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItMTApIiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMS1Db3B5LTIyIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xMikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHktMjYiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTE0KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS0zMCIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTYpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTE1Ij48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8ZyBpZD0iSW5pdGlhbC1BIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg1NTIuMDAwMDAwLCAxODAuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMTciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0xOCkiIHhsaW5rOmhyZWY9IiNwYXRoLTE3Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0xNyI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMTkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0yMCkiIHhsaW5rOmhyZWY9IiNwYXRoLTE5Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0xOSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMjEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0yMikiIHhsaW5rOmhyZWY9IiNwYXRoLTIxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0yMSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weS0yMCIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMjQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTIzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTIxIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0yNikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMjUiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHktMjIiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTI4KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0yNyI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHRleHQgaWQ9InJlc3VsdC1sYWJlbCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTkzLjQ1NjA1NSIgeT0iOTgwIj40LiBGaW5hbCByZXN1bHQ8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxnIGlkPSJyZWR1Y2UtbGFiZWwiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDU0Ny4wMDAwMDAsIDY0OC4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJhcnJvdyIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTU0LjA3MTYxOCwgNDAuMDAwMDAwKSByb3RhdGUoLTI3MC4wMDAwMDApIHRyYW5zbGF0ZSgtMTU0LjA3MTYxOCwgLTQwLjAwMDAwMCkgIiBwb2ludHM9IjExNC4wNzE2MTggMjAgMTU0LjA3MTYxOCAyMCAxNTQuMDcxNjE4IDMuNTUyNzEzNjhlLTE1IDE5NC4wNzE2MTggMzkuNDk3NzY3MSAxNTQuMDcxNjE4IDgwIDE1NC4wNzE2MTggNjAgMTE0LjA3MTYxOCA2MCI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHRleHQgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjAuNDEwMTU2MjUiIHk9IjQ0Ij4zLiBGb2xkL3JlZHVjZSBzdGVwPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8ZyBpZD0ibWFwLWxhYmVsIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg2MDcuMDAwMDAwLCAzNTAuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iYXJyb3ciIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDk5LjAwMDAwMCwgNDAuMDAwMDAwKSByb3RhdGUoLTI3MC4wMDAwMDApIHRyYW5zbGF0ZSgtOTkuMDAwMDAwLCAtNDAuMDAwMDAwKSAiIHBvaW50cz0iNTkgMjAgOTkgMjAgOTkgMy41NTI3MTM2OGUtMTUgMTM5IDM5LjQ5Nzc2NzEgOTkgODAgOTkgNjAgNTkgNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDx0ZXh0IGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iMzYiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIwLjQ0ODI0MjE4OCIgeT0iNDIiPjIuIE1hcCBzdGVwPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iaW5pdGlhbC1sYWJlbCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTE2LjM2NzE4OCIgeT0iOTQiPjEuIEluaXRpYWwgZGF0YSBzZXF1ZW5jZTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 14: *foldMap* algorithm

Here’s some sample output for reference:

```scala
import cats.instances.int._ // for Monoid

foldMap(Vector(1, 2, 3))(identity)
// res2: Int = 6

import cats.instances.string._ // for Monoid

// Mapping to a String uses the concatenation monoid:
foldMap(Vector(1, 2, 3))(_.toString + "! ")
// res4: String = "1! 2! 3! "

// Mapping over a String to produce a String:
foldMap("Hello world!".toVector)(_.toString.toUpperCase)
// res6: String = HELLO WORLD!
```

We have to modify the type signature to accept a `Monoid` for `B`. With that change we can use the `Monoid` `empty` and `|+|` syntax as described in Section 2.5.3:

```scala
import cats.Monoid
import cats.instances.int._    // for Monoid
import cats.instances.string._ // for Monoid
import cats.syntax.semigroup._ // for |+|

def foldMap[A, B : Monoid](as: Vector[A])(func: A => B): B =
  as.map(func).foldLeft(Monoid[B].empty)(_ |+| _)
```

We can make a slight alteration to this code to do everything in one step:

```scala
def foldMap[A, B : Monoid](as: Vector[A])(func: A => B): B =
  as.foldLeft(Monoid[B].empty)(_ |+| func(_))
```

## 9.3 Parallelising foldMap

Now we have a working single-threaded implementation of `foldMap`, let’s look at distributing work to run in parallel. We’ll use our single-threaded version of `foldMap` as a building block.

We’ll write a multi-CPU implementation that simulates the way we would distribute work in a map-reduce cluster as shown in Figure 15:

1. we start with an initial list of all the data we need to process;
2. we divide the data into batches, sending one batch to each CPU;
3. the CPUs run a batch-level map phase in parallel;
4. the CPUs run a batch-level reduce phase in parallel, producing a local result for each batch;
5. we reduce the results for each batch to a single final result.
![Figure 15: parallelFoldMap algorithm](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTQyMHB4IiBoZWlnaHQ9IjE2NDBweCIgdmlld0JveD0iMCAwIDE0MjAgMTY0MCIgdmVyc2lvbj0iMS4xIiB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHhtbG5zOnhsaW5rPSJodHRwOi8vd3d3LnczLm9yZy8xOTk5L3hsaW5rIj4KICAgIDwhLS0gR2VuZXJhdG9yOiBTa2V0Y2ggNDIgKDM2NzgxKSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5wYXJhbGxlbC1mb2xkLW1hcDwvdGl0bGU+CiAgICA8ZGVzYz5DcmVhdGVkIHdpdGggU2tldGNoLjwvZGVzYz4KICAgIDxkZWZzPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTEiIHg9IjAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItMiI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMyIgcG9pbnRzPSI1MC41OTUwODY1IDc2LjY3MDM1MiAyNC4yNjk4NzUzIDkwLjUxMDMzNDUgMjkuMjk3NTQzMiA2MS4xOTY3ODExIDggNDAuNDM2ODA3MyAzNy40MzI0ODA5IDM2LjE2MDAxNzQgNTAuNTk1MDg2NSA5LjQ4OTY2NTQ1IDYzLjc1NzY5MjEgMzYuMTYwMDE3NCA5My4xOTAxNzI5IDQwLjQzNjgwNzMgNzEuODkyNjI5NyA2MS4xOTY3ODExIDc2LjkyMDI5NzcgOTAuNTEwMzM0NSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODUuMTkwMTcyOSIgaGVpZ2h0PSI4MS4wMjA2NjkxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTUiIHg9Ii0xLjQyMTA4NTQ3ZS0xNCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci02Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC03IiB4PSI3MjAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItOCI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtOSIgeD0iMzYwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTEwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xMSIgeD0iMTA4MCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci0xMiI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMTMiIHBvaW50cz0iNTAuNTk1MDg2NSA3Ni4xODA2ODY1IDI0LjI2OTg3NTMgOTAuMDIwNjY5MSAyOS4yOTc1NDMyIDYwLjcwNzExNTYgOCAzOS45NDcxNDE4IDM3LjQzMjQ4MDkgMzUuNjcwMzUyIDUwLjU5NTA4NjUgOSA2My43NTc2OTIxIDM1LjY3MDM1MiA5My4xOTAxNzI5IDM5Ljk0NzE0MTggNzEuODkyNjI5NyA2MC43MDcxMTU2IDc2LjkyMDI5NzcgOTAuMDIwNjY5MSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE0IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9Ijg1LjE5MDE3MjkiIGhlaWdodD0iODEuMDIwNjY5MSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMTUiIHBvaW50cz0iNDEwLjU5NTA4NiA3Ni4xODA2ODY1IDM4NC4yNjk4NzUgOTAuMDIwNjY5MSAzODkuMjk3NTQzIDYwLjcwNzExNTYgMzY4IDM5Ljk0NzE0MTggMzk3LjQzMjQ4MSAzNS42NzAzNTIgNDEwLjU5NTA4NiA5IDQyMy43NTc2OTIgMzUuNjcwMzUyIDQ1My4xOTAxNzMgMzkuOTQ3MTQxOCA0MzEuODkyNjMgNjAuNzA3MTE1NiA0MzYuOTIwMjk4IDkwLjAyMDY2OTEiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTE3IiBwb2ludHM9Ijc3MC41OTUwODYgNzYuMTgwNjg2NSA3NDQuMjY5ODc1IDkwLjAyMDY2OTEgNzQ5LjI5NzU0MyA2MC43MDcxMTU2IDcyOCAzOS45NDcxNDE4IDc1Ny40MzI0ODEgMzUuNjcwMzUyIDc3MC41OTUwODYgOSA3ODMuNzU3NjkyIDM1LjY3MDM1MiA4MTMuMTkwMTczIDM5Ljk0NzE0MTggNzkxLjg5MjYzIDYwLjcwNzExNTYgNzk2LjkyMDI5OCA5MC4wMjA2NjkxIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTgiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODUuMTkwMTcyOSIgaGVpZ2h0PSI4MS4wMjA2NjkxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC0xOSIgcG9pbnRzPSIxMTMwLjU5NTA5IDc2LjE4MDY4NjUgMTEwNC4yNjk4OCA5MC4wMjA2NjkxIDExMDkuMjk3NTQgNjAuNzA3MTE1NiAxMDg4IDM5Ljk0NzE0MTggMTExNy40MzI0OCAzNS42NzAzNTIgMTEzMC41OTUwOSA5IDExNDMuNzU3NjkgMzUuNjcwMzUyIDExNzMuMTkwMTcgMzkuOTQ3MTQxOCAxMTUxLjg5MjYzIDYwLjcwNzExNTYgMTE1Ni45MjAzIDkwLjAyMDY2OTEiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0yMCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xOSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTIxIiB4PSIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTIyIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0yMyIgeD0iNzIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTI0Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0yNSIgeD0iMTAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTI2Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0yNyIgeD0iODIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTI4Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0yOSIgeD0iMjAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTMwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0zMSIgeD0iOTIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTMyIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0zMyIgeD0iMzYwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTM0Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0zNSIgeD0iMTA4MCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci0zNiI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMzciIHg9IjQ2MCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci0zOCI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMzkiIHg9IjExODAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItNDAiPgogICAgICAgICAgICA8ZmVHYXVzc2lhbkJsdXIgc3RkRGV2aWF0aW9uPSIxLjUiIGluPSJTb3VyY2VBbHBoYSIgcmVzdWx0PSJzaGFkb3dCbHVySW5uZXIxIj48L2ZlR2F1c3NpYW5CbHVyPgogICAgICAgICAgICA8ZmVPZmZzZXQgZHg9IjAiIGR5PSIxIiBpbj0ic2hhZG93Qmx1cklubmVyMSIgcmVzdWx0PSJzaGFkb3dPZmZzZXRJbm5lcjEiPjwvZmVPZmZzZXQ+CiAgICAgICAgICAgIDxmZUNvbXBvc2l0ZSBpbj0ic2hhZG93T2Zmc2V0SW5uZXIxIiBpbjI9IlNvdXJjZUFscGhhIiBvcGVyYXRvcj0iYXJpdGhtZXRpYyIgazI9Ii0xIiBrMz0iMSIgcmVzdWx0PSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbXBvc2l0ZT4KICAgICAgICAgICAgPGZlQ29sb3JNYXRyaXggdmFsdWVzPSIwIDAgMCAwIDAgICAwIDAgMCAwIDAgICAwIDAgMCAwIDAgIDAgMCAwIDAuNSAwIiB0eXBlPSJtYXRyaXgiIGluPSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbG9yTWF0cml4PgogICAgICAgIDwvZmlsdGVyPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTQxIiB4PSI1NjAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItNDIiPgogICAgICAgICAgICA8ZmVHYXVzc2lhbkJsdXIgc3RkRGV2aWF0aW9uPSIxLjUiIGluPSJTb3VyY2VBbHBoYSIgcmVzdWx0PSJzaGFkb3dCbHVySW5uZXIxIj48L2ZlR2F1c3NpYW5CbHVyPgogICAgICAgICAgICA8ZmVPZmZzZXQgZHg9IjAiIGR5PSIxIiBpbj0ic2hhZG93Qmx1cklubmVyMSIgcmVzdWx0PSJzaGFkb3dPZmZzZXRJbm5lcjEiPjwvZmVPZmZzZXQ+CiAgICAgICAgICAgIDxmZUNvbXBvc2l0ZSBpbj0ic2hhZG93T2Zmc2V0SW5uZXIxIiBpbjI9IlNvdXJjZUFscGhhIiBvcGVyYXRvcj0iYXJpdGhtZXRpYyIgazI9Ii0xIiBrMz0iMSIgcmVzdWx0PSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbXBvc2l0ZT4KICAgICAgICAgICAgPGZlQ29sb3JNYXRyaXggdmFsdWVzPSIwIDAgMCAwIDAgICAwIDAgMCAwIDAgICAwIDAgMCAwIDAgIDAgMCAwIDAuNSAwIiB0eXBlPSJtYXRyaXgiIGluPSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbG9yTWF0cml4PgogICAgICAgIDwvZmlsdGVyPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTQzIiB4PSIxMjgwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTQ0Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC00NSIgcG9pbnRzPSI1MC41OTUwODY1IDc2LjE4MDY4NjUgMjQuMjY5ODc1MyA5MC4wMjA2NjkxIDI5LjI5NzU0MzIgNjAuNzA3MTE1NiA4IDM5Ljk0NzE0MTggMzcuNDMyNDgwOSAzNS42NzAzNTIgNTAuNTk1MDg2NSA5IDYzLjc1NzY5MjEgMzUuNjcwMzUyIDkzLjE5MDE3MjkgMzkuOTQ3MTQxOCA3MS44OTI2Mjk3IDYwLjcwNzExNTYgNzYuOTIwMjk3NyA5MC4wMjA2NjkxIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNDYiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODUuMTkwMTcyOSIgaGVpZ2h0PSI4MS4wMjA2NjkxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNDUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC00NyIgcG9pbnRzPSI0MTAuNTk1MDg2IDc2LjE4MDY4NjUgMzg0LjI2OTg3NSA5MC4wMjA2NjkxIDM4OS4yOTc1NDMgNjAuNzA3MTE1NiAzNjggMzkuOTQ3MTQxOCAzOTcuNDMyNDgxIDM1LjY3MDM1MiA0MTAuNTk1MDg2IDkgNDIzLjc1NzY5MiAzNS42NzAzNTIgNDUzLjE5MDE3MyAzOS45NDcxNDE4IDQzMS44OTI2MyA2MC43MDcxMTU2IDQzNi45MjAyOTggOTAuMDIwNjY5MSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTQ4IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9Ijg1LjE5MDE3MjkiIGhlaWdodD0iODEuMDIwNjY5MSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTQ3Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNDkiIHBvaW50cz0iNzcwLjU5NTA4NiA3Ni4xODA2ODY1IDc0NC4yNjk4NzUgOTAuMDIwNjY5MSA3NDkuMjk3NTQzIDYwLjcwNzExNTYgNzI4IDM5Ljk0NzE0MTggNzU3LjQzMjQ4MSAzNS42NzAzNTIgNzcwLjU5NTA4NiA5IDc4My43NTc2OTIgMzUuNjcwMzUyIDgxMy4xOTAxNzMgMzkuOTQ3MTQxOCA3OTEuODkyNjMgNjAuNzA3MTE1NiA3OTYuOTIwMjk4IDkwLjAyMDY2OTEiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay01MCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC00OSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTUxIiBwb2ludHM9IjExMzAuNTk1MDkgNzYuMTgwNjg2NSAxMTA0LjI2OTg4IDkwLjAyMDY2OTEgMTEwOS4yOTc1NCA2MC43MDcxMTU2IDEwODggMzkuOTQ3MTQxOCAxMTE3LjQzMjQ4IDM1LjY3MDM1MiAxMTMwLjU5NTA5IDkgMTE0My43NTc2OSAzNS42NzAzNTIgMTE3My4xOTAxNyAzOS45NDcxNDE4IDExNTEuODkyNjMgNjAuNzA3MTE1NiAxMTU2LjkyMDMgOTAuMDIwNjY5MSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTUyIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9Ijg1LjE5MDE3MjkiIGhlaWdodD0iODEuMDIwNjY5MSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTUxIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNTMiIHBvaW50cz0iMTQ5LjU5NTA4NiA3Ni4xODA2ODY1IDEyMy4yNjk4NzUgOTAuMDIwNjY5MSAxMjguMjk3NTQzIDYwLjcwNzExNTYgMTA3IDM5Ljk0NzE0MTggMTM2LjQzMjQ4MSAzNS42NzAzNTIgMTQ5LjU5NTA4NiA5IDE2Mi43NTc2OTIgMzUuNjcwMzUyIDE5Mi4xOTAxNzMgMzkuOTQ3MTQxOCAxNzAuODkyNjMgNjAuNzA3MTE1NiAxNzUuOTIwMjk4IDkwLjAyMDY2OTEiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay01NCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC01MyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTU1IiBwb2ludHM9IjUwOS41OTUwODYgNzYuMTgwNjg2NSA0ODMuMjY5ODc1IDkwLjAyMDY2OTEgNDg4LjI5NzU0MyA2MC43MDcxMTU2IDQ2NyAzOS45NDcxNDE4IDQ5Ni40MzI0ODEgMzUuNjcwMzUyIDUwOS41OTUwODYgOSA1MjIuNzU3NjkyIDM1LjY3MDM1MiA1NTIuMTkwMTczIDM5Ljk0NzE0MTggNTMwLjg5MjYzIDYwLjcwNzExNTYgNTM1LjkyMDI5OCA5MC4wMjA2NjkxIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNTYiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODUuMTkwMTcyOSIgaGVpZ2h0PSI4MS4wMjA2NjkxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC01NyIgcG9pbnRzPSI4NjkuNTk1MDg2IDc2LjE4MDY4NjUgODQzLjI2OTg3NSA5MC4wMjA2NjkxIDg0OC4yOTc1NDMgNjAuNzA3MTE1NiA4MjcgMzkuOTQ3MTQxOCA4NTYuNDMyNDgxIDM1LjY3MDM1MiA4NjkuNTk1MDg2IDkgODgyLjc1NzY5MiAzNS42NzAzNTIgOTEyLjE5MDE3MyAzOS45NDcxNDE4IDg5MC44OTI2MyA2MC43MDcxMTU2IDg5NS45MjAyOTggOTAuMDIwNjY5MSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTU4IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9Ijg1LjE5MDE3MjkiIGhlaWdodD0iODEuMDIwNjY5MSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTU3Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNTkiIHBvaW50cz0iMTIyOS41OTUwOSA3Ni4xODA2ODY1IDEyMDMuMjY5ODggOTAuMDIwNjY5MSAxMjA4LjI5NzU0IDYwLjcwNzExNTYgMTE4NyAzOS45NDcxNDE4IDEyMTYuNDMyNDggMzUuNjcwMzUyIDEyMjkuNTk1MDkgOSAxMjQyLjc1NzY5IDM1LjY3MDM1MiAxMjcyLjE5MDE3IDM5Ljk0NzE0MTggMTI1MC44OTI2MyA2MC43MDcxMTU2IDEyNTUuOTIwMyA5MC4wMjA2NjkxIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNjAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODUuMTkwMTcyOSIgaGVpZ2h0PSI4MS4wMjA2NjkxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNTkiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC02MSIgcG9pbnRzPSIyNDkuNTk1MDg2IDc2LjE4MDY4NjUgMjIzLjI2OTg3NSA5MC4wMjA2NjkxIDIyOC4yOTc1NDMgNjAuNzA3MTE1NiAyMDcgMzkuOTQ3MTQxOCAyMzYuNDMyNDgxIDM1LjY3MDM1MiAyNDkuNTk1MDg2IDkgMjYyLjc1NzY5MiAzNS42NzAzNTIgMjkyLjE5MDE3MyAzOS45NDcxNDE4IDI3MC44OTI2MyA2MC43MDcxMTU2IDI3NS45MjAyOTggOTAuMDIwNjY5MSI+PC9wb2x5Z29uPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTYyIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9Ijg1LjE5MDE3MjkiIGhlaWdodD0iODEuMDIwNjY5MSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTYxIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNjMiIHBvaW50cz0iNjA5LjU5NTA4NiA3Ni4xODA2ODY1IDU4My4yNjk4NzUgOTAuMDIwNjY5MSA1ODguMjk3NTQzIDYwLjcwNzExNTYgNTY3IDM5Ljk0NzE0MTggNTk2LjQzMjQ4MSAzNS42NzAzNTIgNjA5LjU5NTA4NiA5IDYyMi43NTc2OTIgMzUuNjcwMzUyIDY1Mi4xOTAxNzMgMzkuOTQ3MTQxOCA2MzAuODkyNjMgNjAuNzA3MTE1NiA2MzUuOTIwMjk4IDkwLjAyMDY2OTEiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay02NCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC02MyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTY1IiBwb2ludHM9Ijk2OS41OTUwODYgNzYuMTgwNjg2NSA5NDMuMjY5ODc1IDkwLjAyMDY2OTEgOTQ4LjI5NzU0MyA2MC43MDcxMTU2IDkyNyAzOS45NDcxNDE4IDk1Ni40MzI0ODEgMzUuNjcwMzUyIDk2OS41OTUwODYgOSA5ODIuNzU3NjkyIDM1LjY3MDM1MiAxMDEyLjE5MDE3IDM5Ljk0NzE0MTggOTkwLjg5MjYzIDYwLjcwNzExNTYgOTk1LjkyMDI5OCA5MC4wMjA2NjkxIj48L3BvbHlnb24+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stNjYiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iODUuMTkwMTcyOSIgaGVpZ2h0PSI4MS4wMjA2NjkxIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtNjUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC02NyIgcG9pbnRzPSIxMzI5LjU5NTA5IDc2LjE4MDY4NjUgMTMwMy4yNjk4OCA5MC4wMjA2NjkxIDEzMDguMjk3NTQgNjAuNzA3MTE1NiAxMjg3IDM5Ljk0NzE0MTggMTMxNi40MzI0OCAzNS42NzAzNTIgMTMyOS41OTUwOSA5IDEzNDIuNzU3NjkgMzUuNjcwMzUyIDEzNzIuMTkwMTcgMzkuOTQ3MTQxOCAxMzUwLjg5MjYzIDYwLjcwNzExNTYgMTM1NS45MjAzIDkwLjAyMDY2OTEiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay02OCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4NS4xOTAxNzI5IiBoZWlnaHQ9IjgxLjAyMDY2OTEiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC02NyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTY5IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTcwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC03MSIgeD0iNzIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTcyIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC03MyIgeD0iMTAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTc0Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC03NSIgeD0iODIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTc2Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC03NyIgeD0iMjAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTc4Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC03OSIgeD0iOTIwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTgwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC04MSIgeD0iMzYwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTgyIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC04MyIgeD0iMTA4MCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci04NCI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtODUiIHg9IjQ2MCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci04NiI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtODciIHg9IjExODAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItODgiPgogICAgICAgICAgICA8ZmVHYXVzc2lhbkJsdXIgc3RkRGV2aWF0aW9uPSIxLjUiIGluPSJTb3VyY2VBbHBoYSIgcmVzdWx0PSJzaGFkb3dCbHVySW5uZXIxIj48L2ZlR2F1c3NpYW5CbHVyPgogICAgICAgICAgICA8ZmVPZmZzZXQgZHg9IjAiIGR5PSIxIiBpbj0ic2hhZG93Qmx1cklubmVyMSIgcmVzdWx0PSJzaGFkb3dPZmZzZXRJbm5lcjEiPjwvZmVPZmZzZXQ+CiAgICAgICAgICAgIDxmZUNvbXBvc2l0ZSBpbj0ic2hhZG93T2Zmc2V0SW5uZXIxIiBpbjI9IlNvdXJjZUFscGhhIiBvcGVyYXRvcj0iYXJpdGhtZXRpYyIgazI9Ii0xIiBrMz0iMSIgcmVzdWx0PSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbXBvc2l0ZT4KICAgICAgICAgICAgPGZlQ29sb3JNYXRyaXggdmFsdWVzPSIwIDAgMCAwIDAgICAwIDAgMCAwIDAgICAwIDAgMCAwIDAgIDAgMCAwIDAuNSAwIiB0eXBlPSJtYXRyaXgiIGluPSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbG9yTWF0cml4PgogICAgICAgIDwvZmlsdGVyPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTg5IiB4PSI1NjAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItOTAiPgogICAgICAgICAgICA8ZmVHYXVzc2lhbkJsdXIgc3RkRGV2aWF0aW9uPSIxLjUiIGluPSJTb3VyY2VBbHBoYSIgcmVzdWx0PSJzaGFkb3dCbHVySW5uZXIxIj48L2ZlR2F1c3NpYW5CbHVyPgogICAgICAgICAgICA8ZmVPZmZzZXQgZHg9IjAiIGR5PSIxIiBpbj0ic2hhZG93Qmx1cklubmVyMSIgcmVzdWx0PSJzaGFkb3dPZmZzZXRJbm5lcjEiPjwvZmVPZmZzZXQ+CiAgICAgICAgICAgIDxmZUNvbXBvc2l0ZSBpbj0ic2hhZG93T2Zmc2V0SW5uZXIxIiBpbjI9IlNvdXJjZUFscGhhIiBvcGVyYXRvcj0iYXJpdGhtZXRpYyIgazI9Ii0xIiBrMz0iMSIgcmVzdWx0PSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbXBvc2l0ZT4KICAgICAgICAgICAgPGZlQ29sb3JNYXRyaXggdmFsdWVzPSIwIDAgMCAwIDAgICAwIDAgMCAwIDAgICAwIDAgMCAwIDAgIDAgMCAwIDAuNSAwIiB0eXBlPSJtYXRyaXgiIGluPSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbG9yTWF0cml4PgogICAgICAgIDwvZmlsdGVyPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTkxIiB4PSIxMjgwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTkyIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC05MyIgY3g9IjExMjkuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTk0IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOTMiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC05NSIgY3g9IjEyMjkuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTk2IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC05NyIgY3g9IjEzMjkuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTk4IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC05OSIgY3g9Ijc3MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTAwIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOTkiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xMDEiIGN4PSI4NzAuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTEwMiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI3MyIgaGVpZ2h0PSI3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEwMSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTEwMyIgY3g9Ijk3MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTA0IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTAzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTA1IiBjeD0iNDEwLjUiIGN5PSI1MC41IiByeD0iMzYuNSIgcnk9IjM2LjUiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xMDYiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNzMiIGhlaWdodD0iNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xMDUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xMDciIGN4PSI1MTAuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTEwOCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI3MyIgaGVpZ2h0PSI3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEwNyI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTEwOSIgY3g9IjYxMC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTEwIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTA5Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTExIiBjeD0iNTAuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTExMiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI3MyIgaGVpZ2h0PSI3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTExMSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTExMyIgY3g9IjE1MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTE0IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTE1IiBjeD0iMjUwLjUiIGN5PSI1MC41IiByeD0iMzYuNSIgcnk9IjM2LjUiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xMTYiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNzMiIGhlaWdodD0iNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xMTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xMTciIHg9IjAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItMTE4Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xMTkiIHg9IjYwMCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci0xMjAiPgogICAgICAgICAgICA8ZmVHYXVzc2lhbkJsdXIgc3RkRGV2aWF0aW9uPSIxLjUiIGluPSJTb3VyY2VBbHBoYSIgcmVzdWx0PSJzaGFkb3dCbHVySW5uZXIxIj48L2ZlR2F1c3NpYW5CbHVyPgogICAgICAgICAgICA8ZmVPZmZzZXQgZHg9IjAiIGR5PSIxIiBpbj0ic2hhZG93Qmx1cklubmVyMSIgcmVzdWx0PSJzaGFkb3dPZmZzZXRJbm5lcjEiPjwvZmVPZmZzZXQ+CiAgICAgICAgICAgIDxmZUNvbXBvc2l0ZSBpbj0ic2hhZG93T2Zmc2V0SW5uZXIxIiBpbjI9IlNvdXJjZUFscGhhIiBvcGVyYXRvcj0iYXJpdGhtZXRpYyIgazI9Ii0xIiBrMz0iMSIgcmVzdWx0PSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbXBvc2l0ZT4KICAgICAgICAgICAgPGZlQ29sb3JNYXRyaXggdmFsdWVzPSIwIDAgMCAwIDAgICAwIDAgMCAwIDAgICAwIDAgMCAwIDAgIDAgMCAwIDAuNSAwIiB0eXBlPSJtYXRyaXgiIGluPSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbG9yTWF0cml4PgogICAgICAgIDwvZmlsdGVyPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTEyMSIgeD0iMTAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTEyMiI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTIzIiB4PSI3MDAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItMTI0Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xMjUiIHg9IjIwMCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci0xMjYiPgogICAgICAgICAgICA8ZmVHYXVzc2lhbkJsdXIgc3RkRGV2aWF0aW9uPSIxLjUiIGluPSJTb3VyY2VBbHBoYSIgcmVzdWx0PSJzaGFkb3dCbHVySW5uZXIxIj48L2ZlR2F1c3NpYW5CbHVyPgogICAgICAgICAgICA8ZmVPZmZzZXQgZHg9IjAiIGR5PSIxIiBpbj0ic2hhZG93Qmx1cklubmVyMSIgcmVzdWx0PSJzaGFkb3dPZmZzZXRJbm5lcjEiPjwvZmVPZmZzZXQ+CiAgICAgICAgICAgIDxmZUNvbXBvc2l0ZSBpbj0ic2hhZG93T2Zmc2V0SW5uZXIxIiBpbjI9IlNvdXJjZUFscGhhIiBvcGVyYXRvcj0iYXJpdGhtZXRpYyIgazI9Ii0xIiBrMz0iMSIgcmVzdWx0PSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbXBvc2l0ZT4KICAgICAgICAgICAgPGZlQ29sb3JNYXRyaXggdmFsdWVzPSIwIDAgMCAwIDAgICAwIDAgMCAwIDAgICAwIDAgMCAwIDAgIDAgMCAwIDAuNSAwIiB0eXBlPSJtYXRyaXgiIGluPSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbG9yTWF0cml4PgogICAgICAgIDwvZmlsdGVyPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTEyNyIgeD0iODAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTEyOCI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTI5IiB4PSIzMDAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItMTMwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xMzEiIHg9IjkwMCIgeT0iMCIgd2lkdGg9IjEwMCIgaGVpZ2h0PSIxMDAiPjwvcmVjdD4KICAgICAgICA8ZmlsdGVyIHg9Ii01MCUiIHk9Ii01MCUiIHdpZHRoPSIyMDAlIiBoZWlnaHQ9IjIwMCUiIGZpbHRlclVuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgaWQ9ImZpbHRlci0xMzIiPgogICAgICAgICAgICA8ZmVHYXVzc2lhbkJsdXIgc3RkRGV2aWF0aW9uPSIxLjUiIGluPSJTb3VyY2VBbHBoYSIgcmVzdWx0PSJzaGFkb3dCbHVySW5uZXIxIj48L2ZlR2F1c3NpYW5CbHVyPgogICAgICAgICAgICA8ZmVPZmZzZXQgZHg9IjAiIGR5PSIxIiBpbj0ic2hhZG93Qmx1cklubmVyMSIgcmVzdWx0PSJzaGFkb3dPZmZzZXRJbm5lcjEiPjwvZmVPZmZzZXQ+CiAgICAgICAgICAgIDxmZUNvbXBvc2l0ZSBpbj0ic2hhZG93T2Zmc2V0SW5uZXIxIiBpbjI9IlNvdXJjZUFscGhhIiBvcGVyYXRvcj0iYXJpdGhtZXRpYyIgazI9Ii0xIiBrMz0iMSIgcmVzdWx0PSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbXBvc2l0ZT4KICAgICAgICAgICAgPGZlQ29sb3JNYXRyaXggdmFsdWVzPSIwIDAgMCAwIDAgICAwIDAgMCAwIDAgICAwIDAgMCAwIDAgIDAgMCAwIDAuNSAwIiB0eXBlPSJtYXRyaXgiIGluPSJzaGFkb3dJbm5lcklubmVyMSI+PC9mZUNvbG9yTWF0cml4PgogICAgICAgIDwvZmlsdGVyPgogICAgICAgIDxyZWN0IGlkPSJwYXRoLTEzMyIgeD0iNDAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTEzNCI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTM1IiB4PSIxMDAwIiB5PSIwIiB3aWR0aD0iMTAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgIDxmaWx0ZXIgeD0iLTUwJSIgeT0iLTUwJSIgd2lkdGg9IjIwMCUiIGhlaWdodD0iMjAwJSIgZmlsdGVyVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiBpZD0iZmlsdGVyLTEzNiI+CiAgICAgICAgICAgIDxmZUdhdXNzaWFuQmx1ciBzdGREZXZpYXRpb249IjEuNSIgaW49IlNvdXJjZUFscGhhIiByZXN1bHQ9InNoYWRvd0JsdXJJbm5lcjEiPjwvZmVHYXVzc2lhbkJsdXI+CiAgICAgICAgICAgIDxmZU9mZnNldCBkeD0iMCIgZHk9IjEiIGluPSJzaGFkb3dCbHVySW5uZXIxIiByZXN1bHQ9InNoYWRvd09mZnNldElubmVyMSI+PC9mZU9mZnNldD4KICAgICAgICAgICAgPGZlQ29tcG9zaXRlIGluPSJzaGFkb3dPZmZzZXRJbm5lcjEiIGluMj0iU291cmNlQWxwaGEiIG9wZXJhdG9yPSJhcml0aG1ldGljIiBrMj0iLTEiIGszPSIxIiByZXN1bHQ9InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29tcG9zaXRlPgogICAgICAgICAgICA8ZmVDb2xvck1hdHJpeCB2YWx1ZXM9IjAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgIDAgMCAwIDAgMCAgMCAwIDAgMC41IDAiIHR5cGU9Im1hdHJpeCIgaW49InNoYWRvd0lubmVySW5uZXIxIj48L2ZlQ29sb3JNYXRyaXg+CiAgICAgICAgPC9maWx0ZXI+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTM3IiB4PSI1MDAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItMTM4Ij4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8cmVjdCBpZD0icGF0aC0xMzkiIHg9IjExMDAiIHk9IjAiIHdpZHRoPSIxMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgPGZpbHRlciB4PSItNTAlIiB5PSItNTAlIiB3aWR0aD0iMjAwJSIgaGVpZ2h0PSIyMDAlIiBmaWx0ZXJVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIGlkPSJmaWx0ZXItMTQwIj4KICAgICAgICAgICAgPGZlR2F1c3NpYW5CbHVyIHN0ZERldmlhdGlvbj0iMS41IiBpbj0iU291cmNlQWxwaGEiIHJlc3VsdD0ic2hhZG93Qmx1cklubmVyMSI+PC9mZUdhdXNzaWFuQmx1cj4KICAgICAgICAgICAgPGZlT2Zmc2V0IGR4PSIwIiBkeT0iMSIgaW49InNoYWRvd0JsdXJJbm5lcjEiIHJlc3VsdD0ic2hhZG93T2Zmc2V0SW5uZXIxIj48L2ZlT2Zmc2V0PgogICAgICAgICAgICA8ZmVDb21wb3NpdGUgaW49InNoYWRvd09mZnNldElubmVyMSIgaW4yPSJTb3VyY2VBbHBoYSIgb3BlcmF0b3I9ImFyaXRobWV0aWMiIGsyPSItMSIgazM9IjEiIHJlc3VsdD0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb21wb3NpdGU+CiAgICAgICAgICAgIDxmZUNvbG9yTWF0cml4IHZhbHVlcz0iMCAwIDAgMCAwICAgMCAwIDAgMCAwICAgMCAwIDAgMCAwICAwIDAgMCAwLjUgMCIgdHlwZT0ibWF0cml4IiBpbj0ic2hhZG93SW5uZXJJbm5lcjEiPjwvZmVDb2xvck1hdHJpeD4KICAgICAgICA8L2ZpbHRlcj4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xNDEiIGN4PSI1MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTQyIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTQxIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTQzIiBjeD0iMTUwLjUiIGN5PSI1MC41IiByeD0iMzYuNSIgcnk9IjM2LjUiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNDQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNzMiIGhlaWdodD0iNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNDMiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xNDUiIGN4PSIyNTAuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE0NiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI3MyIgaGVpZ2h0PSI3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTE0NSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTE0NyIgY3g9IjM1MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTQ4IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTQ3Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTQ5IiBjeD0iNjUwLjUiIGN5PSI1MC41IiByeD0iMzYuNSIgcnk9IjM2LjUiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNTAiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNzMiIGhlaWdodD0iNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNDkiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xNTEiIGN4PSI5NTAuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE1MiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI3MyIgaGVpZ2h0PSI3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTE1MSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTE1MyIgY3g9IjQ1MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTU0IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTUzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTU1IiBjeD0iNzUwLjUiIGN5PSI1MC41IiByeD0iMzYuNSIgcnk9IjM2LjUiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNTYiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNzMiIGhlaWdodD0iNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNTUiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xNTciIGN4PSIxMDUwLjUiIGN5PSI1MC41IiByeD0iMzYuNSIgcnk9IjM2LjUiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0xNTgiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iNzMiIGhlaWdodD0iNzMiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xNTkiIGN4PSI1NTAuNSIgY3k9IjUwLjUiIHJ4PSIzNi41IiByeT0iMzYuNSI+PC9lbGxpcHNlPgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE2MCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI3MyIgaGVpZ2h0PSI3MyIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTE1OSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTE2MSIgY3g9Ijg1MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTYyIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTYxIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTYzIiBjeD0iMTE1MC41IiBjeT0iNTAuNSIgcng9IjM2LjUiIHJ5PSIzNi41Ij48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTY0IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjczIiBoZWlnaHQ9IjczIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtMTYzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0icGFyYWxsZWwtZm9sZC1tYXAiPgogICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTMiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNDIwIiBoZWlnaHQ9IjE2NDAiPjwvcmVjdD4KICAgICAgICAgICAgPGcgaWQ9ImZpbmFsLUIiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDY2MC4wMDAwMDAsIDEzNjAuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNCI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0yKSIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iOCIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS0xNCIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stNCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMyI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9InJlZHVjZWQtYmF0Y2hlcy1vZi1CIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMjAuMDAwMDAwLCAxMDYwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9IlJlY3RhbmdsZSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci02KSIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iOCIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNCI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci04KSIgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iOCIgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHkiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItMTApIiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiB4bGluazpocmVmPSIjcGF0aC05Ij48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weS03Ij4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0xMikiIHhsaW5rOmhyZWY9IiNwYXRoLTExIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiB4bGluazpocmVmPSIjcGF0aC0xMSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS0xMyIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMS1Db3B5LTE0IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xNikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTUiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHktMTUiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTE4KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xNyI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS0xNiIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMjApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTE5Ij48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8ZyBpZD0iYmF0Y2hlcy1vZi1CIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyMC4wMDAwMDAsIDc2MC4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0zIj4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTIxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTIyKSIgeGxpbms6aHJlZj0iI3BhdGgtMjEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0yMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weS0zIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTIzIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTI0KSIgeGxpbms6aHJlZj0iI3BhdGgtMjMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0yMyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMjUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItMjYpIiB4bGluazpocmVmPSIjcGF0aC0yNSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTI1Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IlJlY3RhbmdsZS1Db3B5LTQiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMjciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItMjgpIiB4bGluazpocmVmPSIjcGF0aC0yNyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTI3Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IlJlY3RhbmdsZSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0yOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0zMCkiIHhsaW5rOmhyZWY9IiNwYXRoLTI5Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMjkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0zMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0zMikiIHhsaW5rOmhyZWY9IiNwYXRoLTMxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMzEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTMzIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTM0KSIgeGxpbms6aHJlZj0iI3BhdGgtMzMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0zMyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weS02Ij4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTM1Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTM2KSIgeGxpbms6aHJlZj0iI3BhdGgtMzUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0zNSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0zNyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0zOCkiIHhsaW5rOmhyZWY9IiNwYXRoLTM3Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMzciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNyI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0zOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci00MCkiIHhsaW5rOmhyZWY9IiNwYXRoLTM5Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMzkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktMiI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC00MSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci00MikiIHhsaW5rOmhyZWY9IiNwYXRoLTQxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtNDEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktOCI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC00MyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci00NCkiIHhsaW5rOmhyZWY9IiNwYXRoLTQzIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtNDMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMiIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiIHN0cm9rZS1saW5lam9pbj0icm91bmQiIHg9IjAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSIzNjAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSI3MjAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSIxMDgwIiB5PSIwIiB3aWR0aD0iMzAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHkiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTQ2KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC00NSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS00IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay00OCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtNDciPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHktNyIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stNTApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTQ5Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMS1Db3B5LTEwIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay01MikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtNTEiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHktMiIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stNTQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTUzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMS1Db3B5LTUiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTU2KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC01NSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS04IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay01OCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtNTciPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHktMTEiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTYwKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC01OSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS0zIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay02MikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtNjEiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xLUNvcHktNiIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stNjQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTYzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9IlN0YXItMS1Db3B5LTkiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTY2KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC02NSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJTdGFyLTEtQ29weS0xMiIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stNjgpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTY3Ij48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8ZyBpZD0iYmF0Y2hlcy1vZi1BIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyMC4wMDAwMDAsIDQ2MC4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIj4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTY5Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTcwKSIgeGxpbms6aHJlZj0iI3BhdGgtNjkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC02OSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weS0zIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTcxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTcyKSIgeGxpbms6aHJlZj0iI3BhdGgtNzEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC03MSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNzMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItNzQpIiB4bGluazpocmVmPSIjcGF0aC03MyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTczIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IlJlY3RhbmdsZS1Db3B5LTQiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNzUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItNzYpIiB4bGluazpocmVmPSIjcGF0aC03NSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTc1Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IlJlY3RhbmdsZSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC03NyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci03OCkiIHhsaW5rOmhyZWY9IiNwYXRoLTc3Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtNzciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC03OSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci04MCkiIHhsaW5rOmhyZWY9IiNwYXRoLTc5Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtNzkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTgxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTgyKSIgeGxpbms6aHJlZj0iI3BhdGgtODEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC04MSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weS02Ij4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTgzIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTg0KSIgeGxpbms6aHJlZj0iI3BhdGgtODMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC04MyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC04NSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci04NikiIHhsaW5rOmhyZWY9IiNwYXRoLTg1Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtODUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNyI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC04NyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci04OCkiIHhsaW5rOmhyZWY9IiNwYXRoLTg3Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtODciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktMiI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC04OSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci05MCkiIHhsaW5rOmhyZWY9IiNwYXRoLTg5Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtODkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktOCI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC05MSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci05MikiIHhsaW5rOmhyZWY9IiNwYXRoLTkxIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtOTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMiIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiIHN0cm9rZS1saW5lam9pbj0icm91bmQiIHg9IjAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSIzNjAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSI3MjAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSIxMDgwIiB5PSIwIiB3aWR0aD0iMzAwIiBoZWlnaHQ9IjEwMCI+PC9yZWN0PgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHktOCIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stOTQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTkzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTkiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTk2KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC05NSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weS0xMCIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stOTgpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTk3Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTgiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTEwMCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtOTkiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHktOSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTAyKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xMDEiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHktMTAiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTEwNCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTAzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTgiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTEwNikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTA1Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTkiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTEwOCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTA3Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTEwIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xMTApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTEwOSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weS04IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xMTIpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTExMSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weS05IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xMTQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTExMyI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weS0xMCIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTE2KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xMTUiPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxnIGlkPSJpbml0aWFsLUEiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDExMC4wMDAwMDAsIDE2MC4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xMTciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0xMTgpIiB4bGluazpocmVmPSIjcGF0aC0xMTciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTExNyI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktMyI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTExOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTEyMCkiIHhsaW5rOmhyZWY9IiNwYXRoLTExOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMTE5Ij48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xMjEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0xMjIpIiB4bGluazpocmVmPSIjcGF0aC0xMjEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTEyMSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNCI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEyMyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTEyNCkiIHhsaW5rOmhyZWY9IiNwYXRoLTEyMyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMTIzIj48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xMjUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0xMjYpIiB4bGluazpocmVmPSIjcGF0aC0xMjUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTEyNSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEyNyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTEyOCkiIHhsaW5rOmhyZWY9IiNwYXRoLTEyNyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMTI3Ij48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xMjkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0xMzApIiB4bGluazpocmVmPSIjcGF0aC0xMjkiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTEyOSI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktNiI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEzMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTEzMikiIHhsaW5rOmhyZWY9IiNwYXRoLTEzMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMTMxIj48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEzMyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTEzNCkiIHhsaW5rOmhyZWY9IiNwYXRoLTEzMyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMTMzIj48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJSZWN0YW5nbGUtQ29weS03Ij4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMTM1Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9ImJsYWNrIiBmaWxsLW9wYWNpdHk9IjEiIGZpbHRlcj0idXJsKCNmaWx0ZXItMTM2KSIgeGxpbms6aHJlZj0iI3BhdGgtMTM1Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8dXNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4bGluazpocmVmPSIjcGF0aC0xMzUiPjwvdXNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9IlJlY3RhbmdsZS1Db3B5LTIiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xMzciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iYmxhY2siIGZpbGwtb3BhY2l0eT0iMSIgZmlsdGVyPSJ1cmwoI2ZpbHRlci0xMzgpIiB4bGluazpocmVmPSIjcGF0aC0xMzciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDx1c2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHhsaW5rOmhyZWY9IiNwYXRoLTEzNyI+PC91c2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iUmVjdGFuZ2xlLUNvcHktOCI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEzOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSJibGFjayIgZmlsbC1vcGFjaXR5PSIxIiBmaWx0ZXI9InVybCgjZmlsdGVyLTE0MCkiIHhsaW5rOmhyZWY9IiNwYXRoLTEzOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeGxpbms6aHJlZj0iI3BhdGgtMTM5Ij48L3VzZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMiIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiIHN0cm9rZS1saW5lam9pbj0icm91bmQiIHg9IjAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSIzMDAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSI2MDAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTIiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4IiBzdHJva2UtbGluZWpvaW49InJvdW5kIiB4PSI5MDAiIHk9IjAiIHdpZHRoPSIzMDAiIGhlaWdodD0iMTAwIj48L3JlY3Q+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTQyKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xNDEiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHkiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTE0NCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTQzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xNDYpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTE0NSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTQ4KSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xNDciPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHktMiIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTUwKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xNDkiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHktNSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTUyKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xNTEiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xLUNvcHkiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTE1NCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTUzIj48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTMiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTE1NikiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTU1Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5LTYiIHN0cm9rZT0iIzAwMDAwMCIgbWFzaz0idXJsKCNtYXNrLTE1OCkiIHN0cm9rZS13aWR0aD0iOCIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTU3Ij48L3VzZT4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMS1Db3B5IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xNjApIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTE1OSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weS00IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xNjIpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTE2MSI+PC91c2U+CiAgICAgICAgICAgICAgICA8dXNlIGlkPSJPdmFsLTEtQ29weS03IiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0xNjQpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTE2MyI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHRleHQgaWQ9InJlc3VsdC1sYWJlbCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNjAyLjQ1NjA1NSIgeT0iMTU3MiI+Ni4gRmluYWwgcmVzdWx0PC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8ZyBpZD0icmVkdWNlLWFsbC1sYWJlbCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMjcxLjAwMDAwMCwgMTIxMS4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg1Ni41Njg1NDIsIDU2LjU2ODU0Mikgcm90YXRlKC0zMTUuMDAwMDAwKSB0cmFuc2xhdGUoLTU2LjU2ODU0MiwgLTU2LjU2ODU0MikgIiBwb2ludHM9IjE2LjU2ODU0MjUgMzYuNTY4NTQyNSA1Ni41Njg1NDI1IDM2LjU2ODU0MjUgNTYuNTY4NTQyNSAxNi41Njg1NDI1IDk2LjU2ODU0MjUgNTYuMDY2MzA5NiA1Ni41Njg1NDI1IDk2LjU2ODU0MjUgNTYuNTY4NTQyNSA3Ni41Njg1NDI1IDE2LjU2ODU0MjUgNzYuNTY4NTQyNSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDM0OS40NDk0MzksIDU3LjQ0OTQzOSkgcm90YXRlKC0yOTMuMDAwMDAwKSB0cmFuc2xhdGUoLTM0OS40NDk0MzksIC01Ny40NDk0MzkpICIgcG9pbnRzPSIzMDkuNDQ5NDM5IDM3LjQ0OTQzOTMgMzQ5LjQ0OTQzOSAzNy40NDk0MzkzIDM0OS40NDk0MzkgMTcuNDQ5NDM5MyAzODkuNDQ5NDM5IDU2Ljk0NzIwNjQgMzQ5LjQ0OTQzOSA5Ny40NDk0MzkzIDM0OS40NDk0MzkgNzcuNDQ5NDM5MyAzMDkuNDQ5NDM5IDc3LjQ0OTQzOTMiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg1NTMuNDQ5NDM5LCA1Ny40NDk0MzkpIHJvdGF0ZSgtMjQ3LjAwMDAwMCkgdHJhbnNsYXRlKC01NTMuNDQ5NDM5LCAtNTcuNDQ5NDM5KSAiIHBvaW50cz0iNTEzLjQ0OTQzOSAzNy40NDk0MzkzIDU1My40NDk0MzkgMzcuNDQ5NDM5MyA1NTMuNDQ5NDM5IDE3LjQ0OTQzOTMgNTkzLjQ0OTQzOSA1Ni45NDcyMDY0IDU1My40NDk0MzkgOTcuNDQ5NDM5MyA1NTMuNDQ5NDM5IDc3LjQ0OTQzOTMgNTEzLjQ0OTQzOSA3Ny40NDk0MzkzIj48L3BvbHlnb24+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMyIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoODE5LjU2ODU0MiwgNTcuNTY4NTQyKSByb3RhdGUoLTIyNS4wMDAwMDApIHRyYW5zbGF0ZSgtODE5LjU2ODU0MiwgLTU3LjU2ODU0MikgIiBwb2ludHM9Ijc3OS41Njg1NDIgMzcuNTY4NTQyNSA4MTkuNTY4NTQyIDM3LjU2ODU0MjUgODE5LjU2ODU0MiAxNy41Njg1NDI1IDg1OS41Njg1NDIgNTcuMDY2MzA5NiA4MTkuNTY4NTQyIDk3LjU2ODU0MjUgODE5LjU2ODU0MiA3Ny41Njg1NDI1IDc3OS41Njg1NDIgNzcuNTY4NTQyNSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHRleHQgaWQ9IjUuLVJlZHVjZS10aGUtYmF0Y2hlIiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjM2IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjU5LjM3Njk1MyIgeT0iNjEiPjUuIFJlZHVjZSB0aGUgYmF0Y2hlczwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9InJlZHVjZS1iYXRjaGVzLWxhYmVsIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMzAuMDAwMDAwLCA5MjguMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNDAuMDcxNjE4LCA0MC4wMDAwMDApIHJvdGF0ZSgtMjcwLjAwMDAwMCkgdHJhbnNsYXRlKC00MC4wNzE2MTgsIC00MC4wMDAwMDApICIgcG9pbnRzPSIwLjA3MTYxNzkxOTMgMjAgNDAuMDcxNjE3OSAyMCA0MC4wNzE2MTc5IDMuNTUyNzEzNjhlLTE1IDgwLjA3MTYxNzkgMzkuNDk3NzY3MSA0MC4wNzE2MTc5IDgwIDQwLjA3MTYxNzkgNjAgMC4wNzE2MTc5MTkzIDYwIj48L3BvbHlnb24+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNDAxLjE3NzY0NywgNDAuMTA2MDI5KSByb3RhdGUoLTI3MC4wMDAwMDApIHRyYW5zbGF0ZSgtNDAxLjE3NzY0NywgLTQwLjEwNjAyOSkgIiBwb2ludHM9IjM2MS4xNzc2NDcgMjAuMTA2MDI4OSA0MDEuMTc3NjQ3IDIwLjEwNjAyODkgNDAxLjE3NzY0NyAwLjEwNjAyODg2OSA0NDEuMTc3NjQ3IDM5LjYwMzc5NiA0MDEuMTc3NjQ3IDgwLjEwNjAyODkgNDAxLjE3NzY0NyA2MC4xMDYwMjg5IDM2MS4xNzc2NDcgNjAuMTA2MDI4OSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDc2MS4xNzc2NDcsIDQwLjEwNjAyOSkgcm90YXRlKC0yNzAuMDAwMDAwKSB0cmFuc2xhdGUoLTc2MS4xNzc2NDcsIC00MC4xMDYwMjkpICIgcG9pbnRzPSI3MjEuMTc3NjQ3IDIwLjEwNjAyODkgNzYxLjE3NzY0NyAyMC4xMDYwMjg5IDc2MS4xNzc2NDcgMC4xMDYwMjg4NjkgODAxLjE3NzY0NyAzOS42MDM3OTYgNzYxLjE3NzY0NyA4MC4xMDYwMjg5IDc2MS4xNzc2NDcgNjAuMTA2MDI4OSA3MjEuMTc3NjQ3IDYwLjEwNjAyODkiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0zIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMTIxLjAwMDAwMCwgNDAuMDAwMDAwKSByb3RhdGUoLTI3MC4wMDAwMDApIHRyYW5zbGF0ZSgtMTEyMS4wMDAwMDAsIC00MC4wMDAwMDApICIgcG9pbnRzPSIxMDgxIDIwIDExMjEgMjAgMTEyMSAzLjU1MjcxMzY4ZS0xNSAxMTYxIDM5LjQ5Nzc2NzEgMTEyMSA4MCAxMTIxIDYwIDEwODEgNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSI0Li1SZWR1Y2UtZWFjaC1iYXRjaCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjMyMy4zMzIwMzEiIHk9IjQ0Ij40LiBSZWR1Y2UgZWFjaCBiYXRjaCBpbiBwYXJhbGxlbDwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Im1hcC1sYWJlbCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTMwLjAwMDAwMCwgNjMwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDQwLjAwMDAwMCwgNDAuMDAwMDAwKSByb3RhdGUoLTI3MC4wMDAwMDApIHRyYW5zbGF0ZSgtNDAuMDAwMDAwLCAtNDAuMDAwMDAwKSAiIHBvaW50cz0iMCAyMCA0MCAyMCA0MCAzLjU1MjcxMzY4ZS0xNSA4MCAzOS40OTc3NjcxIDQwIDgwIDQwIDYwIDAgNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg0MDEuMDAwMDAwLCA0MC4wMDAwMDApIHJvdGF0ZSgtMjcwLjAwMDAwMCkgdHJhbnNsYXRlKC00MDEuMDAwMDAwLCAtNDAuMDAwMDAwKSAiIHBvaW50cz0iMzYxIDIwIDQwMSAyMCA0MDEgMy41NTI3MTM2OGUtMTUgNDQxIDM5LjQ5Nzc2NzEgNDAxIDgwIDQwMSA2MCAzNjEgNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg3NjEuMDAwMDAwLCA0MC4wMDAwMDApIHJvdGF0ZSgtMjcwLjAwMDAwMCkgdHJhbnNsYXRlKC03NjEuMDAwMDAwLCAtNDAuMDAwMDAwKSAiIHBvaW50cz0iNzIxIDIwIDc2MSAyMCA3NjEgMy41NTI3MTM2OGUtMTUgODAxIDM5LjQ5Nzc2NzEgNzYxIDgwIDc2MSA2MCA3MjEgNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0zIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMTIxLjAwMDAwMCwgNDAuMDAwMDAwKSByb3RhdGUoLTI3MC4wMDAwMDApIHRyYW5zbGF0ZSgtMTEyMS4wMDAwMDAsIC00MC4wMDAwMDApICIgcG9pbnRzPSIxMDgxIDIwIDExMjEgMjAgMTEyMSAzLjU1MjcxMzY4ZS0xNSAxMTYxIDM5LjQ5Nzc2NzEgMTEyMSA4MCAxMTIxIDYwIDEwODEgNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSIzLi1NYXAtb3Zlci10aGUtYmF0YyIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjMwNS4zNDA4MiIgeT0iNDIiPjMuIE1hcCBvdmVyIHRoZSBiYXRjaGVzIGluIHBhcmFsbGVsPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8ZyBpZD0iZGl2aWRlLWxhYmVsIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxNTYuMDAwMDAwLCAzMTYuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNTIuMDcxNjE4LCA1Mi4wNzE2MTgpIHJvdGF0ZSgtMjQ4LjAwMDAwMCkgdHJhbnNsYXRlKC01Mi4wNzE2MTgsIC01Mi4wNzE2MTgpICIgcG9pbnRzPSIxMi4wNzE2MTc5IDMyLjA3MTYxNzkgNTIuMDcxNjE3OSAzMi4wNzE2MTc5IDUyLjA3MTYxNzkgMTIuMDcxNjE3OSA5Mi4wNzE2MTc5IDUxLjU2OTM4NSA1Mi4wNzE2MTc5IDkyLjA3MTYxNzkgNTIuMDcxNjE3OSA3Mi4wNzE2MTc5IDEyLjA3MTYxNzkgNzIuMDcxNjE3OSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDM4OC4wMDAwMDAsIDUyLjAwMDAwMCkgcm90YXRlKC0yNjIuMDAwMDAwKSB0cmFuc2xhdGUoLTM4OC4wMDAwMDAsIC01Mi4wMDAwMDApICIgcG9pbnRzPSIzNDggMzIgMzg4IDMyIDM4OCAxMiA0MjggNTEuNDk3NzY3MSAzODggOTIgMzg4IDcyIDM0OCA3MiI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDcyMC4wMDAwMDAsIDUyLjAwMDAwMCkgcm90YXRlKC0yNzguMDAwMDAwKSB0cmFuc2xhdGUoLTcyMC4wMDAwMDAsIC01Mi4wMDAwMDApICIgcG9pbnRzPSI2ODAgMzIgNzIwIDMyIDcyMCAxMiA3NjAgNTEuNDk3NzY3MSA3MjAgOTIgNzIwIDcyIDY4MCA3MiI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTMiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEwNTMuNDc1OTYyLCA1Mi40NzU5NjIpIHJvdGF0ZSgtMjkwLjAwMDAwMCkgdHJhbnNsYXRlKC0xMDUzLjQ3NTk2MiwgLTUyLjQ3NTk2MikgIiBwb2ludHM9IjEwMTMuNDc1OTYgMzIuNDc1OTYyMSAxMDUzLjQ3NTk2IDMyLjQ3NTk2MjEgMTA1My40NzU5NiAxMi40NzU5NjIxIDEwOTMuNDc1OTYgNTEuOTczNzI5MiAxMDUzLjQ3NTk2IDkyLjQ3NTk2MjEgMTA1My40NzU5NiA3Mi40NzU5NjIxIDEwMTMuNDc1OTYgNzIuNDc1OTYyMSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHRleHQgaWQ9IjIuLURpdmlkZS1pbnRvLWJhdGNoIiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjM2IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjY5LjM1NjQ0NSIgeT0iNTYiPjIuIERpdmlkZSBpbnRvIGJhdGNoZXMgZm9yIGVhY2ggQ1BVPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iaW5pdGlhbC1sYWJlbCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTI1LjM2NzE4OCIgeT0iOTEiPjEuIEluaXRpYWwgZGF0YSBzZXF1ZW5jZTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 15: *parallelFoldMap* algorithm

Scala provides some simple tools to distribute work amongst threads. We could use the [parallel collections library](http://docs.scala-lang.org/overviews/parallel-collections/overview.html) to implement a solution, but let’s challenge ourselves by diving a bit deeper and implementing the algorithm ourselves using `Futures`.

### 9.3.1 Futures, Thread Pools, and ExecutionContexts

We already know a fair amount about the monadic nature of `Futures`. Let’s take a moment for a quick recap, and to describe how Scala futures are scheduled behind the scenes.

`Futures` run on a thread pool, determined by an implicit `ExecutionContext` parameter. Whenever we create a `Future`, whether through a call to `Future.apply` or some other combinator, we must have an implicit `ExecutionContext` in scope:

```scala
import scala.concurrent.Future
import scala.concurrent.ExecutionContext.Implicits.global

val future1 = Future {
  (1 to 100).toList.foldLeft(0)(_ + _)
}
// future1: scala.concurrent.Future[Int] = Future(<not completed>)

val future2 = Future {
  (100 to 200).toList.foldLeft(0)(_ + _)
}
// future2: scala.concurrent.Future[Int] = Future(<not completed>)
```

In this example we’ve imported a `ExecutionContext.Implicits.global`. This default context allocates a thread pool with one thread per CPU in our machine. When we create a `Future` the `ExecutionContext` schedules it for execution. If there is a free thread in the pool, the `Future` starts executing immediately. Most modern machines have at least two CPUs, so in our example it is likely that `future1` and `future2` will execute in parellel.

Some combinators create new `Futures` that schedule work based on the results of other `Futures`. The `map` and `flatMap` methods, for example, schedule computations that run as soon as their input values are computed and a CPU is available:

```scala
val future3 = future1.map(_.toString)
// future3: scala.concurrent.Future[String] = Future(<not completed>)

val future4 = for {
  a <- future1
  b <- future2
} yield a + b
// future4: scala.concurrent.Future[Int] = Future(<not completed>)
```

As we saw in Section 7.2, we can convert a `List[Future[A]]` to a `Future[List[A]]` using `Future.sequence`:

```scala
Future.sequence(List(Future(1), Future(2), Future(3)))
// res8: scala.concurrent.Future[List[Int]] = Future(<not completed>)
```

or an instance of `Traverse`:

```scala
import cats.instances.future._ // for Applicative
import cats.instances.list._   // for Traverse
import cats.syntax.traverse._  // for sequence

List(Future(1), Future(2), Future(3)).sequence
// res9: scala.concurrent.Future[List[Int]] = Future(<not completed>)
```

An `ExecutionContext` is required in either case. Finally, we can use `Await.result` to block on a `Future` until a result is available:

```scala
import scala.concurrent._
import scala.concurrent.duration._

Await.result(Future(1), 1.second) // wait for the result
// res10: Int = 1
```

There are also `Monad` and `Monoid` implementations for `Future` available from `cats.instances.future`:

```scala
import cats.{Monad, Monoid}
import cats.instances.int._    // for Monoid
import cats.instances.future._ // for Monad and Monoid

Monad[Future].pure(42)

Monoid[Future[Int]].combine(Future(1), Future(2))
```

### 9.3.2 Dividing Work

Now we’ve refreshed our memory of `Futures`, let’s look at how we can divide work into batches. We can query the number of available CPUs on our machine using an API call from the Java standard library:

```scala
Runtime.getRuntime.availableProcessors
// res15: Int = 2
```

We can partition a sequence (actually anything that implements `Vector`) using the `grouped` method. We’ll use this to split off batches of work for each CPU:

```scala
(1 to 10).toList.grouped(3).toList
// res16: List[List[Int]] = List(List(1, 2, 3), List(4, 5, 6), List(7, 8, 9), List(10))
```

### 9.3.3 Implementing parallelFoldMap

Implement a parallel version of `foldMap` called `parallelFoldMap`. Here is the type signature:

```scala
def parallelFoldMap[A, B : Monoid]
      (values: Vector[A])
      (func: A => B): Future[B] = ???
```

Use the techniques described above to split the work into batches, one batch per CPU. Process each batch in a parallel thread. Refer back to Figure 15 if you need to review the overall algorithm.

For bonus points, process the batches for each CPU using your implementation of `foldMap` from above.

Here is an annotated solution that splits out each `map` and `fold` into a separate line of code:

```scala
import scala.concurrent.duration.Duration

def parallelFoldMap[A, B: Monoid]
      (values: Vector[A])
      (func: A => B): Future[B] = {
  // Calculate the number of items to pass to each CPU:
  val numCores  = Runtime.getRuntime.availableProcessors
  val groupSize = (1.0 * values.size / numCores).ceil.toInt

  // Create one group for each CPU:
  val groups: Iterator[Vector[A]] =
    values.grouped(groupSize)

  // Create a future to foldMap each group:
  val futures: Iterator[Future[B]] =
    groups map { group =>
      Future {
        group.foldLeft(Monoid[B].empty)(_ |+| func(_))
      }
    }

  // foldMap over the groups to calculate a final result:
  Future.sequence(futures) map { iterable =>
    iterable.foldLeft(Monoid[B].empty)(_ |+| _)
  }
}

val result: Future[Int] =
  parallelFoldMap((1 to 1000000).toVector)(identity)

Await.result(result, 1.second)
// res19: Int = 1784293664
```

We can re-use our definition of `foldMap` for a more concise solution. Note that the local maps and reduces in steps 3 and 4 of Figure 15 are actually equivalent to a single call to `foldMap`, shortening the entire algorithm as follows:

```scala
def parallelFoldMap[A, B: Monoid]
      (values: Vector[A])
      (func: A => B): Future[B] = {
  val numCores  = Runtime.getRuntime.availableProcessors
  val groupSize = (1.0 * values.size / numCores).ceil.toInt

  val groups: Iterator[Vector[A]] =
    values.grouped(groupSize)

  val futures: Iterator[Future[B]] =
    groups.map(group => Future(foldMap(group)(func)))

  Future.sequence(futures) map { iterable =>
    iterable.foldLeft(Monoid[B].empty)(_ |+| _)
  }
}

val result: Future[Int] =
  parallelFoldMap((1 to 1000000).toVector)(identity)

Await.result(result, 1.second)
// res21: Int = 1784293664
```

Although we implemented `foldMap` ourselves above, the method is also available as part of the `Foldable` type class we discussed in Section 7.1.

Reimplement `parallelFoldMap` using Cats’ `Foldable` and `Traverseable` type classes.

We’ll restate all of the necessary imports for completeness:

```scala
import cats.Monoid
import cats.Foldable
import cats.Traverse

import cats.instances.int._    // for Monoid
import cats.instances.future._ // for Applicative and Monad
import cats.instances.vector._ // for Foldable and Traverse

import cats.syntax.semigroup._ // for |+|
import cats.syntax.foldable._  // for combineAll and foldMap
import cats.syntax.traverse._  // for traverse

import scala.concurrent._
import scala.concurrent.duration._
import scala.concurrent.ExecutionContext.Implicits.global
```

Here’s the implementation of `parallelFoldMap` delegating as much of the method body to Cats as possible:

```scala
def parallelFoldMap[A, B: Monoid]
      (values: Vector[A])
      (func: A => B): Future[B] = {
  val numCores  = Runtime.getRuntime.availableProcessors
  val groupSize = (1.0 * values.size / numCores).ceil.toInt

  values
    .grouped(groupSize)
    .toVector
    .traverse(group => Future(group.toVector.foldMap(func)))
    .map(_.combineAll)
}

val future: Future[Int] =
  parallelFoldMap((1 to 1000).toVector)(_ * 1000)

Await.result(future, 1.second)
// res3: Int = 500500000
```

The call to `vector.grouped` returns an `Iterable[Iterator[Int]]`. We sprinkle calls to `toVector` through the code to convert the data back to a form that Cats can understand. The call to `traverse` creates a `Future[Vector[Int]]` containing one `Int` per batch. The call to `map` then combines the `match` using the `combineAll` method from `Foldable`.

## 9.4 Summary

In this case study we implemented a system that imitates map-reduce as performed on a cluster. Our algorithm followed three steps:

1. batch the data and send one batch to each “node”;
2. perform a local map-reduce on each batch;
3. combine the results using monoid addition.

Our toy system emulates the batching behaviour of real-world map-reduce systems such as Hadoop. However, in reality we are running all of our work on a single machine where communcation between nodes is negligible. We don’t actually need to batch data to gain efficient parallel processing of a list. We can simply map using a `Functor` and reduce using a `Monoid`.

Regardless of the batching strategy, mapping and reducing with `Monoids` is a powerful and general framework that isn’t limited to simple tasks like addition and string concatenation. Most of the tasks data scientists perform in their day-to-day analyses can be cast as monoids. There are monoids for all the following:

- approximate sets such as the Bloom filter;
- set cardinality estimators, such as the HyperLogLog algorithm;
- vectors and vector operations like stochastic gradient descent;
- quantile estimators such as the t-digest

to name but a few.

## 10 Case Study: Data Validation

In this case study we will build a library for validation. What do we mean by validation? Almost all programs must check their input meets certain criteria. Usernames must not be blank, email addresses must be valid, and so on. This type of validation often occurs in web forms, but it could be performed on configuration files, on web service responses, and any other case where we have to deal with data that we can’t guarantee is correct. Authentication, for example, is just a specialised form of validation.

We want to build a library that performs these checks. What design goals should we have? For inspiration, let’s look at some examples of the types of checks we want to perform:

- A user must be over 18 years old or must have parental consent.
- A `String` ID must be parsable as a `Int` and the `Int` must correspond to a valid record ID.
- A bid in an auction must apply to one or more items and have a positive value.
- A username must contain at least four characters and all characters must be alphanumeric.
- An email address must contain a single `@` sign. Split the string at the `@`. The string to the left must not be empty. The string to the right must be at least three characters long and contain a dot.

With these examples in mind we can state some goals:

- We should be able to associate meaningful messages with each validation failure, so the user knows why their data is not valid.
- We should be able to combine small checks into larger ones. Taking the username example above, we should be able to express this by combining a check of length and a check for alphanumeric values.
- We should be able to transform data while we are checking it. There is an example above requiring we parse data, changing its type from `String` to `Int`.
- Finally, we should be able to accumulate all the failures in one go, so the user can correct all the issues before resubmitting.

These goals assume we’re checking a single piece of data. We will also need to combine checks across multiple pieces of data. For a login form, for example, we’ll need to combine the check results for the username and the password. This will turn out to be quite a small component of the library, so the majority of our time will focus on checking a single data item.

## 10.1 Sketching the Library Structure

Let’s start at the bottom, checking individual pieces of data. Before we start coding let’s try to develop a feel for what we’ll be building. We can use a graphical notation to help us. We’ll go through our goals one by one.

**Providing error messages**

Our first goal requires us to associate useful error messages with a check failure. The output of a check could be either the value being checked, if it passed the check, or some kind of error message. We can abstractly represent this as a value in a context, where the context is the possibility of an error message as shown in Figure 16.

![Figure 16: A validation result](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTkyMXB4IiBoZWlnaHQ9IjM2MHB4IiB2aWV3Qm94PSIwIDAgMTkyMSAzNjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5yZXN1bHQ8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8Y2lyY2xlIGlkPSJwYXRoLTEiIGN4PSIxMDAiIGN5PSIxMDAiIHI9IjgwIj48L2NpcmNsZT4KICAgIDwvZGVmcz4KICAgIDxnIGlkPSJQYWdlLTEiIHN0cm9rZT0ibm9uZSIgc3Ryb2tlLXdpZHRoPSIxIiBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPgogICAgICAgIDxnIGlkPSJyZXN1bHQiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE5MjEiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0yIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg4NjEuMDAwMDAwLCAzOC4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSJGW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTAuMSIgeT0iMjc2Ij5GW0FdPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC0xMSI+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPGNpcmNsZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9IjEwMCIgY3k9IjEwMCIgcj0iNzgiPjwvY2lyY2xlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSIyIiB5PSIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPC9nPgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 16: A validation result

A check itself is therefore a function that transforms a value into a value in a context as shown in Figure 17.

![Figure 17: A validation check](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTkyMXB4IiBoZWlnaHQ9IjM2MHB4IiB2aWV3Qm94PSIwIDAgMTkyMSAzNjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5jaGVjazwvdGl0bGU+CiAgICA8ZGVzYz5DcmVhdGVkIHdpdGggU2tldGNoLjwvZGVzYz4KICAgIDxkZWZzPgogICAgICAgIDxjaXJjbGUgaWQ9InBhdGgtMSIgY3g9IjgwIiBjeT0iMTAwIiByPSI4MCI+PC9jaXJjbGU+CiAgICAgICAgPGNpcmNsZSBpZD0icGF0aC0yIiBjeD0iMTAwIiBjeT0iMTAwIiByPSI4MCI+PC9jaXJjbGU+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0iY2hlY2siPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE5MjEiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0zIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg3MDIuMDAwMDAwLCA0MC4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8Y2lyY2xlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iODAiIGN5PSIxMDAiIHI9Ijc4Ij48L2NpcmNsZT4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMzE4LjAwMDAwMCwgMC4wMDAwMDApIj4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTIiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8Y2lyY2xlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iMTAwIiBjeT0iMTAwIiByPSI3OCI+PC9jaXJjbGU+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjIiIHk9IjIiIHdpZHRoPSIxOTYiIGhlaWdodD0iMTk2IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIyMDAgODAgMjQwIDgwIDI0MCA2MCAyODAgOTkuNDk3NzY3MSAyNDAgMTQwIDI0MCAxMjAgMjAwIDEyMCI+PC9wb2x5Z29uPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBLT0mZ3Q7LUZbQV0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijg0Ny4xIiB5PSIzMTQiPkEgPSZndDsgRltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 17: A validation check

**Combine checks**

How do we combine smaller checks into larger ones? Is this an applicative or semigroupal as shown in Figure 18?

![Figure 18: Applicative combination of checks](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMjAxN3B4IiBoZWlnaHQ9IjI3MnB4IiB2aWV3Qm94PSIwIDAgMjAxNyAyNzIiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5hcHBsaWNhdGl2ZTwvdGl0bGU+CiAgICA8ZGVzYz5DcmVhdGVkIHdpdGggU2tldGNoLjwvZGVzYz4KICAgIDxkZWZzPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTEiIGN4PSI2OC4xMjM5ODA0IiBjeT0iODUuMjEwNTI2MyIgcng9IjY4LjEyMzk4MDQiIHJ5PSI2OC4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMiIgY3g9Ijg2LjEyMzk4MDQiIGN5PSI4NS4yMTA1MjYzIiByeD0iNjguMTIzOTgwNCIgcnk9IjY4LjIxMDUyNjMiPjwvZWxsaXBzZT4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0zIiBjeD0iNjguMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2OC4xMjM5ODA0IiByeT0iNjguMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTQiIGN4PSI4NS4xMjM5ODA0IiBjeT0iODYuMjEwNTI2MyIgcng9IjY4LjEyMzk4MDQiIHJ5PSI2OC4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtNSIgY3g9IjY4LjEyMzk4MDQiIGN5PSI4NS4yMTA1MjYzIiByeD0iNjguMTIzOTgwNCIgcnk9IjY4LjIxMDUyNjMiPjwvZWxsaXBzZT4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC02IiBjeD0iODkuMTIzOTgwNCIgY3k9Ijg2LjIxMDUyNjMiIHJ4PSI2OC4xMjM5ODA0IiByeT0iNjguMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTciIGN4PSIyNDAuMTIzOTgiIGN5PSI4Ni4yMTA1MjYzIiByeD0iNjguMTIzOTgwNCIgcnk9IjY4LjIxMDUyNjMiPjwvZWxsaXBzZT4KICAgIDwvZGVmcz4KICAgIDxnIGlkPSJQYWdlLTEiIHN0cm9rZT0ibm9uZSIgc3Ryb2tlLXdpZHRoPSIxIiBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPgogICAgICAgIDxnIGlkPSJhcHBsaWNhdGl2ZSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoLTQ0LjAwMDAwMCwgLTYwLjAwMDAwMCkiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgeD0iMCIgeT0iMCIgd2lkdGg9IjIxMDUiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC03IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg4NC4wMDAwMDAsIDYxLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNjguMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2Ni4xMjM5ODA0IiByeT0iNjYuMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyNzIuMDAwMDAwLCAwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMiI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iODYuMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2Ni4xMjM5ODA0IiByeT0iNjYuMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSIyIiB5PSIyIiB3aWR0aD0iMTY2LjMwOTk1MSIgaGVpZ2h0PSIxNjYuNTI2MzE2IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxNzEgNzAuMDUyNjMxNiAyMDUuMDYxOTkgNzAuMDUyNjMxNiAyMDUuMDYxOTkgNTMgMjM5LjEyMzk4IDg2LjY3NzA0MzYgMjA1LjA2MTk5IDEyMS4yMTA1MjYgMjA1LjA2MTk5IDEwNC4xNTc4OTUgMTcxIDEwNC4xNTc4OTUiPjwvcG9seWdvbj4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxOTEuOTM2ODY4IiB5PSIzMjUiPkEgPSZndDsgRltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTYiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDU4NC4wMDAwMDAsIDYwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNjguMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2Ni4xMjM5ODA0IiByeT0iNjYuMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyNzMuMDAwMDAwLCAwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjIiIHk9IjIiIHdpZHRoPSIxNjYuMzA5OTUxIiBoZWlnaHQ9IjE2Ni41MjYzMTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC00Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPGVsbGlwc2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI4NS4xMjM5ODA0IiBjeT0iODYuMjEwNTI2MyIgcng9IjY2LjEyMzk4MDQiIHJ5PSI2Ni4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxNzIgNzEuMDUyNjMxNiAyMDYuMDYxOTkgNzEuMDUyNjMxNiAyMDYuMDYxOTkgNTQgMjQwLjEyMzk4IDg3LjY3NzA0MzYgMjA2LjA2MTk5IDEyMi4yMTA1MjYgMjA2LjA2MTk5IDEwNS4xNTc4OTUgMTcyIDEwNS4xNTc4OTUiPjwvcG9seWdvbj4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI2OTEuMzUxMjIzIiB5PSIzMjQiPkEgPSZndDsgRltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstRlsoQSwtQSldIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxNTgzLjYzNDI2IiB5PSIzMjQiPkEgPSZndDsgRlsoQSwgQSldPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAtNSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTQ2MC4wMDAwMDAsIDYwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNjguMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2Ni4xMjM5ODA0IiByeT0iNjYuMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxNzEgNjguMDUyNjMxNiAyMDUuMDYxOTkgNjguMDUyNjMxNiAyMDUuMDYxOTkgNTEgMjM5LjEyMzk4IDg0LjY3NzA0MzYgMjA1LjA2MTk5IDExOS4yMTA1MjYgMjA1LjA2MTk5IDEwMi4xNTc4OTUgMTcxIDEwMi4xNTc4OTUiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDxnIGlkPSJHcm91cC00IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyNzIuMDAwMDAwLCAwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjIuNjkwMDQ4OTQiIHk9IjIiIHdpZHRoPSIzMjMuNjQ0MzcyIiBoZWlnaHQ9IjE2Ni41MjYzMTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC02Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPGVsbGlwc2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI4OS4xMjM5ODA0IiBjeT0iODYuMjEwNTI2MyIgcng9IjY2LjEyMzk4MDQiIHJ5PSI2Ni4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNyI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iMjQwLjEyMzk4IiBjeT0iODYuMjEwNTI2MyIgcng9IjY2LjEyMzk4MDQiIHJ5PSI2Ni4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiNGNkE2MjMiIHBvaW50cz0iMTM0NCAxMjcgMTM4NCAxMjcgMTM4NCAxMDcgMTQyNCAxNDYuNDk3NzY3IDEzODQgMTg3IDEzODQgMTY3IDEzNDQgMTY3Ij48L3BvbHlnb24+CiAgICAgICAgICAgIDx0ZXh0IGlkPSIsIiBmb250LWZhbWlseT0iRmlyYU1vbm8tQm9sZCwgRmlyYSBNb25vIiBmb250LXNpemU9IjU2IiBmb250LXdlaWdodD0iYm9sZCIgZmlsbD0iI0Y2QTYyMyI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTQwLjIiIHk9IjE2OSI+LDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IikudHVwbGVkIiBmb250LWZhbWlseT0iRmlyYU1vbm8tQm9sZCwgRmlyYSBNb25vIiBmb250LXNpemU9IjU2IiBmb250LXdlaWdodD0iYm9sZCIgZmlsbD0iI0Y2QTYyMyI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTA0My4xIiB5PSIxNjkiPikudHVwbGVkPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iKCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI1NiIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjM5LjIiIHk9IjE2OSI+KDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 18: Applicative combination of checks

Not really. With applicative combination, both checks are applied to the same value and result in a tuple with the value repeated. What we want feels more like a monoid as shown in Figure 19. We can define a sensible identity—a check that always passes—and two binary combination operators— *and* and *or*:

![Figure 19: Monoid combination of checks](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTY0M3B4IiBoZWlnaHQ9IjI3MHB4IiB2aWV3Qm94PSIwIDAgMTY0MyAyNzAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5tb25vaWQ8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC0xIiBjeD0iNjguMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2OC4xMjM5ODA0IiByeT0iNjguMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTIiIGN4PSI4Ni4xMjM5ODA0IiBjeT0iODUuMjEwNTI2MyIgcng9IjY4LjEyMzk4MDQiIHJ5PSI2OC4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMyIgY3g9IjY4LjEyMzk4MDQiIGN5PSI4NS4yMTA1MjYzIiByeD0iNjguMTIzOTgwNCIgcnk9IjY4LjIxMDUyNjMiPjwvZWxsaXBzZT4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC00IiBjeD0iODUuMTIzOTgwNCIgY3k9Ijg2LjIxMDUyNjMiIHJ4PSI2OC4xMjM5ODA0IiByeT0iNjguMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTUiIGN4PSI2OC4xMjM5ODA0IiBjeT0iODUuMjEwNTI2MyIgcng9IjY4LjEyMzk4MDQiIHJ5PSI2OC4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtNiIgY3g9Ijg1LjEyMzk4MDQiIGN5PSI4Ni4yMTA1MjYzIiByeD0iNjguMTIzOTgwNCIgcnk9IjY4LjIxMDUyNjMiPjwvZWxsaXBzZT4KICAgIDwvZGVmcz4KICAgIDxnIGlkPSJQYWdlLTEiIHN0cm9rZT0ibm9uZSIgc3Ryb2tlLXdpZHRoPSIxIiBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPgogICAgICAgIDxnIGlkPSJtb25vaWQiIHRyYW5zZm9ybT0idHJhbnNsYXRlKC0xMzkuMDAwMDAwLCAtNjAuMDAwMDAwKSI+CiAgICAgICAgICAgIDxyZWN0IGlkPSJCYWNrZ3JvdW5kIiB4PSIwIiB5PSIwIiB3aWR0aD0iMTkyMSIgaGVpZ2h0PSIzNjAiPjwvcmVjdD4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTciIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEzOS4wMDAwMDAsIDYxLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNjguMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2Ni4xMjM5ODA0IiByeT0iNjYuMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyNzIuMDAwMDAwLCAwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMiI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iODYuMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2Ni4xMjM5ODA0IiByeT0iNjYuMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSIyIiB5PSIyIiB3aWR0aD0iMTY2LjMwOTk1MSIgaGVpZ2h0PSIxNjYuNTI2MzE2IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxNzEgNzAuMDUyNjMxNiAyMDUuMDYxOTkgNzAuMDUyNjMxNiAyMDUuMDYxOTkgNTMgMjM5LjEyMzk4IDg2LjY3NzA0MzYgMjA1LjA2MTk5IDEyMS4yMTA1MjYgMjA1LjA2MTk5IDEwNC4xNTc4OTUgMTcxIDEwNC4xNTc4OTUiPjwvcG9seWdvbj4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIyNDYuOTM2ODY4IiB5PSIzMjUiPkEgPSZndDsgRltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTYiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDczOS4wMDAwMDAsIDYwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNjguMTIzOTgwNCIgY3k9Ijg1LjIxMDUyNjMiIHJ4PSI2Ni4xMjM5ODA0IiByeT0iNjYuMjEwNTI2MyI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgyNzMuMDAwMDAwLCAwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjIiIHk9IjIiIHdpZHRoPSIxNjYuMzA5OTUxIiBoZWlnaHQ9IjE2Ni41MjYzMTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC00Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPGVsbGlwc2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI4NS4xMjM5ODA0IiBjeT0iODYuMjEwNTI2MyIgcng9IjY2LjEyMzk4MDQiIHJ5PSI2Ni4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxNzIgNzEuMDUyNjMxNiAyMDYuMDYxOTkgNzEuMDUyNjMxNiAyMDYuMDYxOTkgNTQgMjQwLjEyMzk4IDg3LjY3NzA0MzYgMjA2LjA2MTk5IDEyMi4yMTA1MjYgMjA2LjA2MTk5IDEwNS4xNTc4OTUgMTcyIDEwNS4xNTc4OTUiPjwvcG9seWdvbj4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI4NDYuMzUxMjIzIiB5PSIzMjQiPkEgPSZndDsgRltBXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstRltBXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTQ0Ni42MzQyNiIgeT0iMzI0Ij5BID0mZ3Q7IEZbQV08L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC01IiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMzM5LjAwMDAwMCwgNjAuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPGVsbGlwc2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI2OC4xMjM5ODA0IiBjeT0iODUuMjEwNTI2MyIgcng9IjY2LjEyMzk4MDQiIHJ5PSI2Ni4yMTA1MjYzIj48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjMDAwMDAwIiBwb2ludHM9IjE3MSA2OC4wNTI2MzE2IDIwNS4wNjE5OSA2OC4wNTI2MzE2IDIwNS4wNjE5OSA1MSAyMzkuMTIzOTggODQuNjc3MDQzNiAyMDUuMDYxOTkgMTE5LjIxMDUyNiAyMDUuMDYxOTkgMTAyLjE1Nzg5NSAxNzEgMTAyLjE1Nzg5NSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTQiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDI3Mi4wMDAwMDAsIDAuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iMi42OTAwNDg5NCIgeT0iMiIgd2lkdGg9IjE2Ni4zMDk5NTEiIGhlaWdodD0iMTY2LjUyNjMxNiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTYiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8ZWxsaXBzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9Ijg1LjEyMzk4MDQiIGN5PSI4Ni4yMTA1MjYzIiByeD0iNjYuMTIzOTgwNCIgcnk9IjY2LjIxMDUyNjMiPjwvZWxsaXBzZT4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIxMjIxIDEyNyAxMjYxIDEyNyAxMjYxIDEwNyAxMzAxIDE0Ni40OTc3NjcgMTI2MSAxODcgMTI2MSAxNjcgMTIyMSAxNjciPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9InwrfCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI1NiIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYxMS4xIiB5PSIxNjkiPnwrfDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 19: Monoid combination of checks

We’ll probably be using *and* and *or* about equally often with our validation library and it will be annoying to continuously switch between two monoids for combining rules. We consequently won’t actually use the monoid API: we’ll use two separate methods, `and` and `or`, instead.

**Accumulating errors as we check**

Monoids also feel like a good mechanism for accumulating error messages. If we store messages as a `List` or `NonEmptyList`, we can even use a pre-existing monoid from inside Cats.

**Transforming data as we check it**

In addition to checking data, we also have the goal of transforming it. This seems like it should be a `map` or a `flatMap` depending on whether the transform can fail or not, so it seems we also want checks to be a monad as shown in Figure 20.

![Figure 20: Monadic combination of checks](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTYxNHB4IiBoZWlnaHQ9IjU0MnB4IiB2aWV3Qm94PSIwIDAgMTYxNCA1NDIiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5tb25hZDwvdGl0bGU+CiAgICA8ZGVzYz5DcmVhdGVkIHdpdGggU2tldGNoLjwvZGVzYz4KICAgIDxkZWZzPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTEiIHBvaW50cz0iMjc5LjM4NTY2MyAxMDAuMDEzNDcxIDI0NS4xNTEyNTcgMTE3Ljg5NTggMjUxLjY4OTQ0NyA4MC4wMjA0MTk2IDIyMy45OTMyMyA1My4xOTY5MjY1IDI2Mi4yNjg0NiA0Ny42NzA5ODMxIDI3OS4zODU2NjMgMTMuMjEwODIzOSAyOTYuNTAyODY3IDQ3LjY3MDk4MzEgMzM0Ljc3ODA5NyA1My4xOTY5MjY1IDMwNy4wODE4OCA4MC4wMjA0MTk2IDMxMy42MjAwNyAxMTcuODk1OCI+PC9wb2x5Z29uPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTIiIGN4PSI1My4xNjgzMjkiIGN5PSI2Ni4xMDQyODUzIiByeD0iNTMuMTY4MzI5IiByeT0iNTIuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTMiIHBvaW50cz0iMjY3LjAyNjg2MyA5OC4xMzYyNDk2IDIzMi43OTI0NTYgMTE2LjAxODU3OCAyMzkuMzMwNjQ2IDc4LjE0MzE5ODMgMjExLjYzNDQyOSA1MS4zMTk3MDUyIDI0OS45MDk2NTkgNDUuNzkzNzYxNyAyNjcuMDI2ODYzIDExLjMzMzYwMjYgMjg0LjE0NDA2NiA0NS43OTM3NjE3IDMyMi40MTkyOTYgNTEuMzE5NzA1MiAyOTQuNzIzMDc5IDc4LjE0MzE5ODMgMzAxLjI2MTI2OSAxMTYuMDE4NTc4Ij48L3BvbHlnb24+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtNCIgY3g9IjUzLjI5Njk1NTciIGN5PSI2Ny4zMjg4NDExIiByeD0iNTMuMTY4MzI5IiByeT0iNTIuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTUiIGN4PSI1My40MjI2ODEiIGN5PSI2Ni4zMjg4NDExIiByeD0iNTMuMTY4MzI5IiByeT0iNTIuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTYiIGN4PSI1My42MjY3NDI5IiBjeT0iNjYuMzUxNDU4MiIgcng9IjUzLjE2ODMyOSIgcnk9IjUyLjg5MzQ2MTQiPjwvZWxsaXBzZT4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC03IiBwb2ludHM9IjI3OS44NDQwNzcgOTkuNDg1MTk5NSAyNDUuNjA5NjcxIDExNy4zNjc1MjggMjUyLjE0Nzg2MSA3OS40OTIxNDgyIDIyNC40NTE2NDQgNTIuNjY4NjU1MSAyNjIuNzI2ODc0IDQ3LjE0MjcxMTcgMjc5Ljg0NDA3NyAxMi42ODI1NTI1IDI5Ni45NjEyODEgNDcuMTQyNzExNyAzMzUuMjM2NTExIDUyLjY2ODY1NTEgMzA3LjU0MDI5NCA3OS40OTIxNDgyIDMxNC4wNzg0ODQgMTE3LjM2NzUyOCI+PC9wb2x5Z29uPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTgiIGN4PSI1My4xODM4MDI5IiBjeT0iNjYuNTc2MDEzOSIgcng9IjUzLjE2ODMyOSIgcnk9IjUyLjg5MzQ2MTQiPjwvZWxsaXBzZT4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC05IiBwb2ludHM9IjU1LjY0MDk4MjYgODcuMjYwNjQzOCAyMS40MDY1NzYxIDEwNS4xNDI5NzMgMjcuOTQ0NzY2IDY3LjI2NzU5MjUgMC4yNDg1NDkzMjMgNDAuNDQ0MDk5NCAzOC41MjM3Nzk0IDM0LjkxODE1NTkgNTUuNjQwOTgyNiAwLjQ1Nzk5Njc2OSA3Mi43NTgxODU4IDM0LjkxODE1NTkgMTExLjAzMzQxNiA0MC40NDQwOTk0IDgzLjMzNzE5OTIgNjcuMjY3NTkyNSA4OS44NzUzODkxIDEwNS4xNDI5NzMiPjwvcG9seWdvbj4KICAgIDwvZGVmcz4KICAgIDxnIGlkPSJQYWdlLTEiIHN0cm9rZT0ibm9uZSIgc3Ryb2tlLXdpZHRoPSIxIiBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPgogICAgICAgIDxnIGlkPSJtb25hZCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoLTE1NS4wMDAwMDAsIC0zNy4wMDAwMDApIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIHg9IjAiIHk9IjAiIHdpZHRoPSIxOTIxIiBoZWlnaHQ9IjYyMSI+PC9yZWN0PgogICAgICAgICAgICA8ZyBpZD0iZmxhdG1hcCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTU1LjAwMDAwMCwgMzU4LjAwMDAwMCkiPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTEwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgwLjAwMDAwMCwgMi4wMDAwMDApIj4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iU3Rhci0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTEiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTI0Ny44MTAwOTUsMTE0LjI1MDU0NSBMMjUzLjY2MDI5OCw4MC4zNjA2MzUzIEwyNTMuODQwMDk1LDc5LjMxOTA3ODcgTDI1My4wODA4NDQsNzguNTgzNzUyMSBMMjI4LjMxMDg4Myw1NC41OTQzMDY2IEwyNjIuNTU0MjQ1LDQ5LjY1MDQ1OTUgTDI2My41OTI4MzMsNDkuNTAwNTE0NSBMMjY0LjA1OTY1NSw0OC41NjA3MTM0IEwyNzkuMzg1NjYzLDE3LjcwNjU2NzkgTDI5NC43MTE2NzIsNDguNTYwNzEzNCBMMjk1LjE3ODQ5NCw0OS41MDA1MTQ1IEwyOTYuMjE3MDgyLDQ5LjY1MDQ1OTUgTDMzMC40NjA0NDQsNTQuNTk0MzA2NiBMMzA1LjY5MDQ4Myw3OC41ODM3NTIxIEwzMDQuOTMxMjMyLDc5LjMxOTA3ODcgTDMwNS4xMTEwMjksODAuMzYwNjM1MyBMMzEwLjk2MTIzMiwxMTQuMjUwNTQ1IEwyODAuMzExNjQ2LDk4LjI0MDc0NTMgTDI3OS4zODU2NjMsOTcuNzU3MDU4NyBMMjc4LjQ1OTY4MSw5OC4yNDA3NDUzIEwyNDcuODEwMDk1LDExNC4yNTA1NDUgWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTIiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8ZWxsaXBzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9IjUzLjE2ODMyOSIgY3k9IjY2LjEwNDI4NTMiIHJ4PSI1MS4xNjgzMjkiIHJ5PSI1MC44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjIxNC4yODYyNjciIHk9IjIuMDI4MjcxNDEiIHdpZHRoPSIxMjguOTIwODIzIiBoZWlnaHQ9IjEyOC4yMzM2NTQiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxMzMuNDU5MzgxIDU0LjM1MDE4MjggMTYwLjA0MzU0NiA1NC4zNTAxODI4IDE2MC4wNDM1NDYgNDEuMTI2ODE3NCAxODYuNjI3NzEgNjcuMjQxNDg3NyAxNjAuMDQzNTQ2IDk0LjAyMDI3ODkgMTYwLjA0MzU0NiA4MC43OTY5MTM1IDEzMy40NTkzODEgODAuNzk2OTEzNSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTgiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDU4Ni4wMDAwMDAsIDAuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9IlN0YXItMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPHBhdGggc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGQ9Ik0yMzUuNDUxMjk0LDExMi4zNzMzMjMgTDI0MS4zMDE0OTcsNzguNDgzNDE0IEwyNDEuNDgxMjk0LDc3LjQ0MTg1NzQgTDI0MC43MjIwNDMsNzYuNzA2NTMwOCBMMjE1Ljk1MjA4Miw1Mi43MTcwODUyIEwyNTAuMTk1NDQ0LDQ3Ljc3MzIzODIgTDI1MS4yMzQwMzIsNDcuNjIzMjkzMiBMMjUxLjcwMDg1NSw0Ni42ODM0OTIxIEwyNjcuMDI2ODYzLDE1LjgyOTM0NjYgTDI4Mi4zNTI4NzEsNDYuNjgzNDkyMSBMMjgyLjgxOTY5Myw0Ny42MjMyOTMyIEwyODMuODU4MjgxLDQ3Ljc3MzIzODIgTDMxOC4xMDE2NDMsNTIuNzE3MDg1MiBMMjkzLjMzMTY4Miw3Ni43MDY1MzA4IEwyOTIuNTcyNDMxLDc3LjQ0MTg1NzQgTDI5Mi43NTIyMjgsNzguNDgzNDE0IEwyOTguNjAyNDMxLDExMi4zNzMzMjMgTDI2Ny45NTI4NDUsOTYuMzYzNTI0IEwyNjcuMDI2ODYzLDk1Ljg3OTgzNzMgTDI2Ni4xMDA4OCw5Ni4zNjM1MjQgTDIzNS40NTEyOTQsMTEyLjM3MzMyMyBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiMwMDAwMDAiIHBvaW50cz0iMzQ3LjQzNTIwMyA1My4yNDg0MDU3IDM3NC4wMTkzNjggNTMuMjQ4NDA1NyAzNzQuMDE5MzY4IDQwLjAyNTA0MDQgNDAwLjYwMzUzMiA2Ni4xMzk3MTA3IDM3NC4wMTkzNjggOTIuOTE4NTAxOCAzNzQuMDE5MzY4IDc5LjY5NTEzNjUgMzQ3LjQzNTIwMyA3OS42OTUxMzY1Ij48L3BvbHlnb24+CiAgICAgICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iNDI4LjgwMDY0NyIgeT0iMi40NzczODI4OCIgd2lkdGg9IjEyOC45MjA4MjMiIGhlaWdodD0iMTI4LjIzMzY1NCIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTQiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8ZWxsaXBzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9IjUzLjI5Njk1NTciIGN5PSI2Ny4zMjg4NDExIiByeD0iNTEuMTY4MzI5IiByeT0iNTAuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjMDAwMDAwIiBwb2ludHM9IjEzMy41ODgwMDggNTUuNTc0NzM4NSAxNjAuMTcyMTcyIDU1LjU3NDczODUgMTYwLjE3MjE3MiA0Mi4zNTEzNzMyIDE4Ni43NTYzMzcgNjguNDY2MDQzNSAxNjAuMTcyMTcyIDk1LjI0NDgzNDYgMTYwLjE3MjE3MiA4Mi4wMjE0NjkzIDEzMy41ODgwMDggODIuMDIxNDY5MyI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQb2x5Z29uIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZmlsbD0iI0ZGRkZGRiIgcG9pbnRzPSI0OTMuMDgyNTk3IDIzIDUzOS4xNjUxOTQgNTYuMjY1NjE2NyA1MjEuNTYzMjA4IDExMC4wOTA1MTUgNDY0LjYwMTk4NiAxMTAuMDkwNTE1IDQ0NyA1Ni4yNjU2MTY3Ij48L3BvbHlnb24+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0JdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTkuNDY3MDIxMyIgeT0iMjE1Ij5BID0mZ3Q7IEZbQl08L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9IkItPSZndDstKEEtPSZndDstRltDXSkiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI2NjQuNTcwNjk2IiB5PSIyMTUiPkIgPSZndDsgKEEgPSZndDsgRltDXSk8L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstRltDXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEzMjcuMTEwMyIgeT0iMjE1Ij5BID0mZ3Q7IEZbQ108L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTkiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEyNjguMDAwMDAwLCAxLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNTMuNDIyNjgxIiBjeT0iNjYuMzI4ODQxMSIgcng9IjUxLjE2ODMyOSIgcnk9IjUwLjg5MzQ2MTQiPjwvZWxsaXBzZT4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxMzMuNzEzNzMzIDUzLjAyMzg1IDE2MC4yOTc4OTggNTMuMDIzODUgMTYwLjI5Nzg5OCAzOS44MDA0ODQ3IDE4Ni44ODIwNjIgNjUuOTE1MTU0OSAxNjAuMjk3ODk4IDkyLjY5Mzk0NjEgMTYwLjI5Nzg5OCA3OS40NzA1ODA3IDEzMy43MTM3MzMgNzkuNDcwNTgwNyI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjIxNS4wNzkxNzciIHk9IjIuMjUyODI3MTQiIHdpZHRoPSIxMjguOTIwODIzIiBoZWlnaHQ9IjEyOC4yMzM2NTQiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBvbHlnb24iIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBmaWxsPSIjRkZGRkZGIiBwb2ludHM9IjI4MC4wODI1OTcgMjMgMzI2LjE2NTE5NCA1Ni4yNjU2MTY3IDMwOC41NjMyMDggMTEwLjA5MDUxNSAyNTEuNjAxOTg2IDExMC4wOTA1MTUgMjM0IDU2LjI2NTYxNjciPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiNGNkE2MjMiIHBvaW50cz0iMTE3OC41MDA5NyA1My4yMDc1OTI5IDEyMDkuNzE5NTQgNTMuMjA3NTkyOSAxMjA5LjcxOTU0IDM3LjY5ODcwNzYgMTI0MC45MzgxIDY4LjMyNzAyNDYgMTIwOS43MTk1NCA5OS43MzQyNDg4IDEyMDkuNzE5NTQgODQuMjI1MzYzNSAxMTc4LjUwMDk3IDg0LjIyNTM2MzUiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSJmbGF0TWFwIiBmb250LWZhbWlseT0iRmlyYU1vbm8tQm9sZCwgRmlyYSBNb25vIiBmb250LXNpemU9IjQ1IiBmb250LXdlaWdodD0iYm9sZCIgZmlsbD0iI0Y2QTYyMyI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjM3NS43ODE2NzMiIHk9IjgyIj5mbGF0TWFwPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8ZyBpZD0ibWFwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgzMjAuMDAwMDAwLCAzNy4wMDAwMDApIj4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSJBLT0mZ3Q7LUZbQl0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI2NS4xMzc4MTQzIiB5PSIyMTQiPkEgPSZndDsgRltCXTwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtMTQiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDAuMDAwMDAwLCAxLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNiI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNTMuNjI2NzQyOSIgY3k9IjY2LjM1MTQ1ODIiIHJ4PSI1MS4xNjgzMjkiIHJ5PSI1MC44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjIxNC43NDQ2ODEiIHk9IjIuMjc1NDQ0MjYiIHdpZHRoPSIxMjguOTIwODIzIiBoZWlnaHQ9IjEyOC4yMzM2NTQiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIxMzMuOTE3Nzk1IDU0LjU5NzM1NTcgMTYwLjUwMTk1OSA1NC41OTczNTU3IDE2MC41MDE5NTkgNDEuMzczOTkwMyAxODcuMDg2MTI0IDY3LjQ4ODY2MDYgMTYwLjUwMTk1OSA5NC4yNjc0NTE3IDE2MC41MDE5NTkgODEuMDQ0MDg2NCAxMzMuOTE3Nzk1IDgxLjA0NDA4NjQiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iU3Rhci0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTI0OC4yNjg1MDksMTEzLjcyMjI3MyBMMjU0LjExODcxMiw3OS44MzIzNjM5IEwyNTQuMjk4NTA5LDc4Ljc5MDgwNzMgTDI1My41MzkyNTgsNzguMDU1NDgwNyBMMjI4Ljc2OTI5Nyw1NC4wNjYwMzUyIEwyNjMuMDEyNjU5LDQ5LjEyMjE4ODEgTDI2NC4wNTEyNDcsNDguOTcyMjQzMSBMMjY0LjUxODA2OSw0OC4wMzI0NDIgTDI3OS44NDQwNzcsMTcuMTc4Mjk2NSBMMjk1LjE3MDA4Niw0OC4wMzI0NDIgTDI5NS42MzY5MDgsNDguOTcyMjQzMSBMMjk2LjY3NTQ5Niw0OS4xMjIxODgxIEwzMzAuOTE4ODU4LDU0LjA2NjAzNTIgTDMwNi4xNDg4OTcsNzguMDU1NDgwNyBMMzA1LjM4OTY0Niw3OC43OTA4MDczIEwzMDUuNTY5NDQzLDc5LjgzMjM2MzkgTDMxMS40MTk2NDYsMTEzLjcyMjI3MyBMMjgwLjc3MDA2LDk3LjcxMjQ3MzkgTDI3OS44NDQwNzcsOTcuMjI4Nzg3MiBMMjc4LjkxODA5NSw5Ny43MTI0NzM5IEwyNDguMjY4NTA5LDExMy43MjIyNzMgWiI+PC9wYXRoPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSJCLT0mZ3Q7LUMiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI1NzAuOTAwNjE2IiB5PSIyMTQiPkIgPSZndDsgQzwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0NdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTAwMS41MTAzIiB5PSIyMTQiPkEgPSZndDsgRltDXTwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjgzNy4xMTYwNTQgNTIuNDU0NzY1OCA4NjguMzM0NjIzIDUyLjQ1NDc2NTggODY4LjMzNDYyMyAzNi45NDU4ODA1IDg5OS41NTMxOTEgNjcuNTc0MTk3NSA4NjguMzM0NjIzIDk4Ljk4MTQyMTYgODY4LjMzNDYyMyA4My40NzI1MzYzIDgzNy4xMTYwNTQgODMuNDcyNTM2MyI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHRleHQgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0NSIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIzODAuMjM4Mzk1IiB5PSI4MS42MTk1NDc3Ij5tYXA8L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwLTEyIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg5MzcuMDAwMDAwLCAwLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtOCI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNTMuMTgzODAyOSIgY3k9IjY2LjU3NjAxMzkiIHJ4PSI1MS4xNjgzMjkiIHJ5PSI1MC44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiMwMDAwMDAiIHBvaW50cz0iMTMzLjQ3NDg1NSA1My4yNzEwMjI5IDE2MC4wNTkwMTkgNTMuMjcxMDIyOSAxNjAuMDU5MDE5IDQwLjA0NzY1NzUgMTg2LjY0MzE4NCA2Ni4xNjIzMjc4IDE2MC4wNTkwMTkgOTIuOTQxMTE5IDE2MC4wNTkwMTkgNzkuNzE3NzUzNiAxMzMuNDc0ODU1IDc5LjcxNzc1MzYiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSIyMTQuODQwMjk5IiB5PSIyLjUiIHdpZHRoPSIxMjguOTIwODIzIiBoZWlnaHQ9IjEyOC4yMzM2NTQiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBvbHlnb24iIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBmaWxsPSIjRkZGRkZGIiBwb2ludHM9IjI3OS41OTc0NDcgMjMuMDgyNzY2IDMyNS42ODAwNDQgNTYuMzQ4MzgyNyAzMDguMDc4MDU4IDExMC4xNzMyODEgMjUxLjExNjgzNiAxMTAuMTczMjgxIDIzMy41MTQ4NSA1Ni4zNDgzODI3Ij48L3BvbHlnb24+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtMTMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDQ4OC4wMDAwMDAsIDE0LjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNMjQuMDY1NDEzOSwxMDEuNDk3NzE3IEwyOS45MTU2MTY5LDY3LjYwNzgwODIgTDMwLjA5NTQxNDMsNjYuNTY2MjUxNiBMMjkuMzM2MTYzMyw2NS44MzA5MjUgTDQuNTY2MjAyMTQsNDEuODQxNDc5NCBMMzguODA5NTY0MSwzNi44OTc2MzI0IEwzOS44NDgxNTIzLDM2Ljc0NzY4NzQgTDQwLjMxNDk3NDQsMzUuODA3ODg2MyBMNTUuNjQwOTgyNiw0Ljk1Mzc0MDc2IEw3MC45NjY5OTA4LDM1LjgwNzg4NjMgTDcxLjQzMzgxMjksMzYuNzQ3Njg3NCBMNzIuNDcyNDAxMSwzNi44OTc2MzI0IEwxMDYuNzE1NzYzLDQxLjg0MTQ3OTQgTDgxLjk0NTgwMTksNjUuODMwOTI1IEw4MS4xODY1NTA5LDY2LjU2NjI1MTYgTDgxLjM2NjM0ODMsNjcuNjA3ODA4MiBMODcuMjE2NTUxMywxMDEuNDk3NzE3IEw1Ni41NjY5NjUyLDg1LjQ4NzkxODEgTDU1LjY0MDk4MjYsODUuMDA0MjMxNSBMNTQuNzE1LDg1LjQ4NzkxODEgTDI0LjA2NTQxMzksMTAxLjQ5NzcxNyBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiMwMDAwMDAiIHBvaW50cz0iMTM2LjgyOTc4NyA0MS41OTczNTU3IDE2My40MTM5NTIgNDEuNTk3MzU1NyAxNjMuNDEzOTUyIDI4LjM3Mzk5MDMgMTg5Ljk5ODExNiA1NC40ODg2NjA2IDE2My40MTM5NTIgODEuMjY3NDUxNyAxNjMuNDEzOTUyIDY4LjA0NDA4NjQgMTM2LjgyOTc4NyA2OC4wNDQwODY0Ij48L3BvbHlnb24+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBvbHlnb24iIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBmaWxsPSIjRkZGRkZGIiBwb2ludHM9IjI2My4zMDAxOTkgOC4yMTI0Mzk0MiAzMDkuMzgyNzk2IDQxLjQ3ODA1NjEgMjkxLjc4MDgxIDk1LjMwMjk1NDUgMjM0LjgxOTU4NyA5NS4zMDI5NTQ1IDIxNy4yMTc2MDIgNDEuNDc4MDU2MSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8L2c+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 20: Monadic combination of checks

We’ve now broken down our library into familiar abstractions and are in a good position to begin development.

## 10.2 The Check Datatype

Our design revolves around a `Check`, which we said was a function from a value to a value in a context. As soon as you see this description you should think of something like

```scala
type Check[A] = A => Either[String, A]
```

Here we’ve represented the error message as a `String`. This is probably not the best representation. We may want to accumulate messages in a `List`, for example, or even use a different representation that allows for internationalization or standard error codes.

We could attempt to build some kind of `ErrorMessage` type that holds all the information we can think of. However, we can’t predict the user’s requirements. Instead let’s let the user specify what they want. We can do this by adding a second type parameter to `Check`:

```scala
type Check[E, A] = A => Either[E, A]
```

We will probably want to add custom methods to `Check` so let’s declare it as a `trait` instead of a type alias:

```scala
trait Check[E, A] {
  def apply(value: A): Either[E, A]

  // other methods...
}
```

As we said in [Essential Scala](http://underscore.io/books/essential-scala), there are two functional programming patterns that we should consider when defining a trait:

- we can make it a typeclass, or;
- we can make it an algebraic data type (and hence seal it).

Type classes allow us to unify disparate data types with a common interface. This doesn’t seem like what we’re trying to do here. That leaves us with an algebraic data type. Let’s keep that thought in mind as we explore the design a bit further.

## 10.3 Basic Combinators

Let’s add some combinator methods to `Check`, starting with `and`. This method combines two checks into one, succeeding only if both checks succeed. Think about implementing this method now. You should hit some problems. Read on when you do!

```scala
trait Check[E, A] {
  def and(that: Check[E, A]): Check[E, A] =
    ???

  // other methods...
}
```

The problem is: what do you do when *both* checks fail? The correct thing to do is to return both errors, but we don’t currently have any way to combine `Es`. We need a *type class* that abstracts over the concept of “accumulating” errors as shown in Figure 21 What type class do we know that looks like this? What method or operator should we use to implement the `•` operation?

Figure 21: Combining error messages

We need a `Semigroup` for `E`. Then we can combine values of `E` using the `combine` method or its associated `|+|` syntax:

```scala
import cats.Semigroup
import cats.instances.list._   // for Semigroup
import cats.syntax.semigroup._ // for |+|

val semigroup = Semigroup[List[String]]

// Combination using methods on Semigroup
semigroup.combine(List("Badness"), List("More badness"))
// res2: List[String] = List(Badness, More badness)

// Combination using Semigroup syntax
List("Oh noes") |+| List("Fail happened")
// res4: List[String] = List(Oh noes, Fail happened)
```

Note we don’t need a full `Monoid` because we don’t need the identity element. We should always try to keep our constraints as small as possible!

There is another semantic issue that will come up quite quickly: should `and` short-circuit if the first check fails. What do you think the most useful behaviour is?

We want to report all the errors we can, so we should prefer *not* short-circuiting whenever possible.

In the case of the `and` method, the two checks we’re combining are independent of one another. We can always run both rules and combine any errors we see.

Use this knowledge to implement `and`. Make sure you end up with the behaviour you expect!

There are at least two implementation strategies.

In the first we represent checks as functions. The `Check` data type becomes a simple wrapper for a function that provides our library of combinator methods. For the sake of disambiguation, we’ll call this implementation `CheckF`:

```scala
import cats.Semigroup
import cats.syntax.either._    // for asLeft and asRight
import cats.syntax.semigroup._ // for |+|

final case class CheckF[E, A](func: A => Either[E, A]) {
  def apply(a: A): Either[E, A] =
    func(a)

  def and(that: CheckF[E, A])
        (implicit s: Semigroup[E]): CheckF[E, A] =
    CheckF { a =>
      (this(a), that(a)) match {
        case (Left(e1),  Left(e2))  => (e1 |+| e2).asLeft
        case (Left(e),   Right(a))  => e.asLeft
        case (Right(a),  Left(e))   => e.asLeft
        case (Right(a1), Right(a2)) => a.asRight
      }
    }
}
```

Let’s test the behaviour we get. First we’ll setup some checks:

```scala
import cats.instances.list._ // for Semigroup

val a: CheckF[List[String], Int] =
  CheckF { v =>
    if(v > 2) v.asRight
    else List("Must be > 2").asLeft
  }

val b: CheckF[List[String], Int] =
  CheckF { v =>
    if(v < -2) v.asRight
    else List("Must be < -2").asLeft
  }

val check: CheckF[List[String], Int] =
  a and b
```

Now run the check with some data:

```scala
check(5)
// res8: Either[List[String],Int] = Left(List(Must be < -2))

check(0)
// res9: Either[List[String],Int] = Left(List(Must be > 2, Must be < -2))
```

Excellent! Everything works as expected! We’re running both checks and accumulating errors as required.

What happens if we try to create checks that fail with a type that we can’t accumulate? For example, there is no `Semigroup` instance for `Nothing`. What happens if we create instances of `CheckF[Nothing, A]`?

```scala
val a: CheckF[Nothing, Int] =
  CheckF(v => v.asRight)

val b: CheckF[Nothing, Int] =
  CheckF(v => v.asRight)
```

We can create checks just fine but when we come to combine them we get an error we might expect:

```scala
val check = a and b
// <console>:31: error: could not find implicit value for parameter s: cats.Semigroup[Nothing]
//        val check = a and b
//                      ^
```

Now let’s see another implementation strategy. In this approach we model checks as an algebraic data type, with an explicit data type for each combinator. We’ll call this implementation `Check`:

```scala
sealed trait Check[E, A] {
  def and(that: Check[E, A]): Check[E, A] =
    And(this, that)

  def apply(a: A)(implicit s: Semigroup[E]): Either[E, A] =
    this match {
      case Pure(func) =>
        func(a)

      case And(left, right) =>
        (left(a), right(a)) match {
          case (Left(e1),  Left(e2))  => (e1 |+| e2).asLeft
          case (Left(e),   Right(a))  => e.asLeft
          case (Right(a),  Left(e))   => e.asLeft
          case (Right(a1), Right(a2)) => a.asRight
        }
    }
}

final case class And[E, A](
  left: Check[E, A],
  right: Check[E, A]) extends Check[E, A]

final case class Pure[E, A](
  func: A => Either[E, A]) extends Check[E, A]
```

Let’s see an example:

```scala
val a: Check[List[String], Int] =
  Pure { v =>
    if(v > 2) v.asRight
    else List("Must be > 2").asLeft
  }

val b: Check[List[String], Int] =
  Pure { v =>
    if(v < -2) v.asRight
    else List("Must be < -2").asLeft
  }

val check: Check[List[String], Int] =
  a and b
```

While the ADT implementation is more verbose than the function wrapper implementation, it has the advantage of cleanly separating the structure of the computation (the ADT instance we create) from the process that gives it meaning (the `apply` method). From here we have a number of options:

- inspect and refactor checks after they are created;
- move the `apply` “interpreter” out into its own module;
- implement alternative interpreters providing other functionality (for example visualizing checks).

Because of its flexibility, we will use the ADT implementation for the rest of this case study.

Strictly speaking, `Either[E, A]` is the wrong abstraction for the output of our check. Why is this the case? What other data type could we use instead? Switch your implementation over to this new data type.

The implementation of `apply` for `And` is using the pattern for applicative functors. `Either` has an `Applicative` instance, but it doesn’t have the semantics we want. It fails fast instead of accumulating errors.

If we want to accumulate errors `Validated` is a more appropriate abstraction. As a bonus, we get more code reuse because we can lean on the applicative instance of `Validated` in the implementation of `apply`.

Here’s the complete implementation:

```scala
import cats.Semigroup
import cats.data.Validated
import cats.syntax.semigroup._ // for |+|
import cats.syntax.apply._     // for mapN

sealed trait Check[E, A] {
  def and(that: Check[E, A]): Check[E, A] =
    And(this, that)

  def apply(a: A)(implicit s: Semigroup[E]): Validated[E, A] =
    this match {
      case Pure(func) =>
        func(a)

      case And(left, right) =>
        (left(a), right(a)).mapN((_, _) => a)
    }
}

final case class And[E, A](
  left: Check[E, A],
  right: Check[E, A]) extends Check[E, A]

final case class Pure[E, A](
  func: A => Validated[E, A]) extends Check[E, A]
```

Our implementation is looking pretty good now. Implement an `or` combinator to complement `and`.

This reuses the same technique for `and`. We have to do a bit more work in the `apply` method. Note that it’s OK to short-circuit in this case because the choice of rules is implicit in the semantics of “or”.

```scala
import cats.Semigroup
import cats.data.Validated
import cats.syntax.semigroup._ // for |+|
import cats.syntax.apply._     // for mapN
import cats.data.Validated._   // for Valid and Invalid

sealed trait Check[E, A] {
  def and(that: Check[E, A]): Check[E, A] =
    And(this, that)

  def or(that: Check[E, A]): Check[E, A] =
    Or(this, that)

  def apply(a: A)(implicit s: Semigroup[E]): Validated[E, A] =
    this match {
      case Pure(func) =>
        func(a)

      case And(left, right) =>
        (left(a), right(a)).mapN((_, _) => a)

      case Or(left, right) =>
        left(a) match {
          case Valid(a)    => Valid(a)
          case Invalid(e1) =>
            right(a) match {
              case Valid(a)    => Valid(a)
              case Invalid(e2) => Invalid(e1 |+| e2)
            }
        }
    }
}

final case class And[E, A](
  left: Check[E, A],
  right: Check[E, A]) extends Check[E, A]

final case class Or[E, A](
  left: Check[E, A],
  right: Check[E, A]) extends Check[E, A]

final case class Pure[E, A](
  func: A => Validated[E, A]) extends Check[E, A]
```

With `and` and `or` we can implement many of checks we’ll want in practice. However, we still have a few more methods to add. We’ll turn to `map` and related methods next.

## 10.4 Transforming Data

One of our requirements is the ability to transform data. This allows us to support additional scenarios like parsing input. In this section we’ll extend our check library with this additional functionality.

The obvious starting point is `map`. When we try to implement this, we immediately run into a wall. Our current definition of `Check` requires the input and output types to be the same:

```scala
type Check[E, A] = A => Either[E, A]
```

When we map over a check, what type do we assign to the result? It can’t be `A` and it can’t be `B`. We are at an impasse:

```scala
def map(check: Check[E, A])(func: A => B): Check[E, ???]
```

To implement `map` we need to change the definition of `Check`. Specifically, we need to a new type variable to separate the input type from the output:

```scala
type Check[E, A, B] = A => Either[E, B]
```

Checks can now represent operations like parsing a `String` as an `Int`:

```scala
val parseInt: Check[List[String], String, Int] =
  // etc...
```

However, splitting our input and output types raises another issue. Up until now we have operated under the assumption that a `Check` always returns its input when successful. We used this in `and` and `or` to ignore the output of the left and right rules and simply return the original input on success:

```scala
(this(a), that(a)) match {
  case And(left, right) =>
    (left(a), right(a))
      .mapN((result1, result2) => Right(a))

  // etc...
}
```

In our new formulation we can’t return `Right(a)` because its type is `Either[E, A]` not `Either[E, B]`. We’re forced to make an arbitrary choice between returning `Right(result1)` and `Right(result2)`. The same is true of the `or` method. From this we can derive two things:

- we should strive to make the laws we adhere to explicit; and
- the code is telling us we have the wrong abstraction in `Check`.

### 10.4.1 Predicates

We can make progress by pulling apart the concept of a *predicate*, which can be combined using logical operations such as *and* and *or*, and the concept of a *check*, which can transform data.

What we have called `Check` so far we will call `Predicate`. For `Predicate` we can state the following *identity law* encoding the notion that a predicate always returns its input if it succeeds:

> For a predicate `p` of type `Predicate[E, A]` and elements `a1` and `a2` of type `A`, if `p(a1) == Success(a2)` then `a1 == a2`.

Making this change gives us the following code:

```scala
import cats.Semigroup
import cats.data.Validated
import cats.syntax.semigroup._ // for |+|
import cats.syntax.apply._     // for mapN
import cats.data.Validated._   // for Valid and Invalid

sealed trait Predicate[E, A] {
  def and(that: Predicate[E, A]): Predicate[E, A] =
    And(this, that)

  def or(that: Predicate[E, A]): Predicate[E, A] =
    Or(this, that)

  def apply(a: A)(implicit s: Semigroup[E]): Validated[E, A] =
    this match {
      case Pure(func) =>
        func(a)

      case And(left, right) =>
        (left(a), right(a)).mapN((_, _) => a)

      case Or(left, right) =>
        left(a) match {
          case Valid(a1)   => Valid(a)
          case Invalid(e1) =>
            right(a) match {
              case Valid(a2)   => Valid(a)
              case Invalid(e2) => Invalid(e1 |+| e2)
            }
        }
    }
}

final case class And[E, A](
  left: Predicate[E, A],
  right: Predicate[E, A]) extends Predicate[E, A]

final case class Or[E, A](
  left: Predicate[E, A],
  right: Predicate[E, A]) extends Predicate[E, A]

final case class Pure[E, A](
  func: A => Validated[E, A]) extends Predicate[E, A]
```

### 10.4.2 Checks

We’ll use `Check` to represent a structure we build from a `Predicate` that also allows transformation of its input. Implement `Check` with the following interface:

```scala
sealed trait Check[E, A, B] {
  def apply(a: A): Validated[E, B] =
    ???

  def map[C](func: B => C): Check[E, A, C] =
    ???
}
```

If you follow the same strategy as `Predicate` you should be able to create code similar to the below:

```scala
import cats.Semigroup
import cats.data.Validated

sealed trait Check[E, A, B] {
  def apply(in: A)(implicit s: Semigroup[E]): Validated[E, B]

  def map[C](f: B => C): Check[E, A, C] =
    Map[E, A, B, C](this, f)
}

object Check {
  def apply[E, A](pred: Predicate[E, A]): Check[E, A, A] =
    Pure(pred)
}

final case class Map[E, A, B, C](
  check: Check[E, A, B],
  func: B => C) extends Check[E, A, C] {

  def apply(in: A)(implicit s: Semigroup[E]): Validated[E, C] =
    check(in).map(func)
}

final case class Pure[E, A](
  pred: Predicate[E, A]) extends Check[E, A, A] {

  def apply(in: A)(implicit s: Semigroup[E]): Validated[E, A] =
    pred(in)
}
```

What about `flatMap`? The semantics are a bit unclear here. The method is simple enough to declare but it’s not so obvious what it means or how we should implement `apply`. The general shape of `flatMap` is shown in Figure 22.

![Figure 22: Type chart for flatMap](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9Im5vIj8+Cjxzdmcgd2lkdGg9IjE5MjFweCIgaGVpZ2h0PSIzNjBweCIgdmlld0JveD0iMCAwIDE5MjEgMzYwIiB2ZXJzaW9uPSIxLjEiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgeG1sbnM6eGxpbms9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkveGxpbmsiPgogICAgPCEtLSBHZW5lcmF0b3I6IFNrZXRjaCA0MC4zICgzMzgzOSkgLSBodHRwOi8vd3d3LmJvaGVtaWFuY29kaW5nLmNvbS9za2V0Y2ggLS0+CiAgICA8dGl0bGU+Z2VuZXJpYy1mbGF0bWFwPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMSIgY3g9Ijg4NSIgY3k9IjE0MCIgcng9IjgwIiByeT0iODAiPjwvZWxsaXBzZT4KICAgICAgICA8bWFzayBpZD0ibWFzay0yIiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE2MCIgaGVpZ2h0PSIxNjAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMyIgcG9pbnRzPSIxMDEuNTk1MDg2IDE1NSA0OC42OTQ0MTM4IDE4Mi44MTE1MjkgNTguNzk3NTQzMiAxMjMuOTA1NzY1IDE2IDgyLjE4ODQ3MDUgNzUuMTQ0NzUwMSA3My41OTQyMzUzIDEwMS41OTUwODYgMjAgMTI4LjA0NTQyMyA3My41OTQyMzUzIDE4Ny4xOTAxNzMgODIuMTg4NDcwNSAxNDQuMzkyNjMgMTIzLjkwNTc2NSAxNTQuNDk1NzU5IDE4Mi44MTE1MjkiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay00IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3MS4xOTAxNzMiIGhlaWdodD0iMTYyLjgxMTUyOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cmVjdCBpZD0icGF0aC01IiB4PSIwIiB5PSIwIiB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgcng9IjgiPjwvcmVjdD4KICAgICAgICA8bWFzayBpZD0ibWFzay02IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNyIgcG9pbnRzPSIxMDEuNTk1MDg2IDE1NSA0OC42OTQ0MTM4IDE4Mi44MTE1MjkgNTguNzk3NTQzMiAxMjMuOTA1NzY1IDE2IDgyLjE4ODQ3MDUgNzUuMTQ0NzUwMSA3My41OTQyMzUzIDEwMS41OTUwODYgMjAgMTI4LjA0NTQyMyA3My41OTQyMzUzIDE4Ny4xOTAxNzMgODIuMTg4NDcwNSAxNDQuMzkyNjMgMTIzLjkwNTc2NSAxNTQuNDk1NzU5IDE4Mi44MTE1MjkiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay04IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3MS4xOTAxNzMiIGhlaWdodD0iMTYyLjgxMTUyOSIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgIDwvbWFzaz4KICAgICAgICA8cmVjdCBpZD0icGF0aC05IiB4PSIwIiB5PSIwIiB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgcng9IjgiPjwvcmVjdD4KICAgICAgICA8bWFzayBpZD0ibWFzay0xMCIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSIyMDAiIGhlaWdodD0iMjAwIiBmaWxsPSJ3aGl0ZSI+CiAgICAgICAgICAgIDx1c2UgeGxpbms6aHJlZj0iI3BhdGgtOSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgICAgIDxwb2x5Z29uIGlkPSJwYXRoLTExIiBwb2ludHM9Ijk5NCAxMjAgMTAzNCAxMjAgMTAzNCAxMDAgMTA3NCAxMzkuNDk3NzY3IDEwMzQgMTgwIDEwMzQgMTYwIDk5NCAxNjAiPjwvcG9seWdvbj4KICAgICAgICA8bWFzayBpZD0ibWFzay0xMiIgbWFza0NvbnRlbnRVbml0cz0idXNlclNwYWNlT25Vc2UiIG1hc2tVbml0cz0ib2JqZWN0Qm91bmRpbmdCb3giIHg9IjAiIHk9IjAiIHdpZHRoPSI4MCIgaGVpZ2h0PSI4MCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTExIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMTMiIGN4PSIxMDAiIGN5PSIxMDAiIHJ4PSI4MCIgcnk9IjgwIj48L2VsbGlwc2U+CiAgICAgICAgPG1hc2sgaWQ9Im1hc2stMTQiIG1hc2tDb250ZW50VW5pdHM9InVzZXJTcGFjZU9uVXNlIiBtYXNrVW5pdHM9Im9iamVjdEJvdW5kaW5nQm94IiB4PSIwIiB5PSIwIiB3aWR0aD0iMTYwIiBoZWlnaHQ9IjE2MCIgZmlsbD0id2hpdGUiPgogICAgICAgICAgICA8dXNlIHhsaW5rOmhyZWY9IiNwYXRoLTEzIj48L3VzZT4KICAgICAgICA8L21hc2s+CiAgICAgICAgPHJlY3QgaWQ9InBhdGgtMTUiIHg9IjAiIHk9IjAiIHdpZHRoPSIyMDAiIGhlaWdodD0iMjAwIiByeD0iOCI+PC9yZWN0PgogICAgICAgIDxtYXNrIGlkPSJtYXNrLTE2IiBtYXNrQ29udGVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgbWFza1VuaXRzPSJvYmplY3RCb3VuZGluZ0JveCIgeD0iMCIgeT0iMCIgd2lkdGg9IjIwMCIgaGVpZ2h0PSIyMDAiIGZpbGw9IndoaXRlIj4KICAgICAgICAgICAgPHVzZSB4bGluazpocmVmPSIjcGF0aC0xNSI+PC91c2U+CiAgICAgICAgPC9tYXNrPgogICAgPC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImdlbmVyaWMtZmxhdG1hcCI+CiAgICAgICAgICAgIDxyZWN0IGlkPSJCYWNrZ3JvdW5kIiBmaWxsPSIjRkZGRkZGIiB4PSIwIiB5PSIwIiB3aWR0aD0iMTkyMSIgaGVpZ2h0PSIzNjAiPjwvcmVjdD4KICAgICAgICAgICAgPHVzZSBpZD0iT3ZhbC0xIiBzdHJva2U9IiMwMDAwMDAiIG1hc2s9InVybCgjbWFzay0yKSIgc3Ryb2tlLXdpZHRoPSI4IiBmaWxsPSIjRkZGRkZGIiB4bGluazpocmVmPSIjcGF0aC0xIj48L3VzZT4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxNDU5LjAwMDAwMCwgMzcuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stNCkiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iUmVjdGFuZ2xlLTEiIG1hc2s9InVybCgjbWFzay02KSIgeGxpbms6aHJlZj0iI3BhdGgtNSI+PC91c2U+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPGcgaWQ9Ikdyb3VwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMDk5LjAwMDAwMCwgMzkuMDAwMDAwKSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjgiPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iU3Rhci0xIiBtYXNrPSJ1cmwoI21hc2stOCkiIGZpbGw9IiNGRkZGRkYiIHhsaW5rOmhyZWY9IiNwYXRoLTciPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iUmVjdGFuZ2xlLTEiIG1hc2s9InVybCgjbWFzay0xMCkiIHhsaW5rOmhyZWY9IiNwYXRoLTkiPjwvdXNlPgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDx1c2UgaWQ9IlBhdGgtMSIgc3Ryb2tlPSIjMDAwMDAwIiBtYXNrPSJ1cmwoI21hc2stMTIpIiBzdHJva2Utd2lkdGg9IjgiIGZpbGw9IiMwMDAwMDAiIHhsaW5rOmhyZWY9IiNwYXRoLTExIj48L3VzZT4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIxMzM5IDEyMCAxMzc5IDEyMCAxMzc5IDEwMCAxNDE5IDEzOS40OTc3NjcgMTM3OSAxODAgMTM3OSAxNjAgMTMzOSAxNjAiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9IkZbQV0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjMwMC4xIiB5PSIzMTQiPkZbQV08L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJGW0JdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxNTEyLjYiIHk9IjMxNCI+RltCXTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstRltCXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iOTQ1LjYiIHk9IjMxNCI+QSA9Jmd0OyBGW0JdPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAtMTEiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDI1NS4wMDAwMDAsIDM4LjAwMDAwMCkiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI4Ij4KICAgICAgICAgICAgICAgIDx1c2UgaWQ9Ik92YWwtMSIgbWFzaz0idXJsKCNtYXNrLTE0KSIgZmlsbD0iI0ZGRkZGRiIgeGxpbms6aHJlZj0iI3BhdGgtMTMiPjwvdXNlPgogICAgICAgICAgICAgICAgPHVzZSBpZD0iUmVjdGFuZ2xlLTEiIG1hc2s9InVybCgjbWFzay0xNikiIHhsaW5rOmhyZWY9IiNwYXRoLTE1Ij48L3VzZT4KICAgICAgICAgICAgPC9nPgogICAgICAgICAgICA8dGV4dCBpZD0iZmxhdE1hcCIgZm9udC1mYW1pbHk9IkZpcmFNb25vLUJvbGQsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI2NCIgZm9udC13ZWlnaHQ9ImJvbGQiIGZpbGw9IiNGNkE2MjMiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjQ5Ni4yIiB5PSIxNTUiPmZsYXRNYXA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 22: Type chart for flatMap

How do we relate `F` in the figure to `Check` in our code? `Check` has *three* type variables while `F` only has one.

To unify the types we need to fix two of the type parameters. The idiomatic choices are the error type `E` and the input type `A`. This gives us the relationships shown in Figure 23. In other words, the semantics of applying a `FlatMap` are:

- given an input of type `A`, convert to `F[B]`;
- use the output of type `B` to choose a `Check[E, A, C]`;
- return to the *original* input of type `A` and apply it to the chosen check to generate the final result of type `F[C]`.
![Figure 23: Type chart for flatMap applied to Check](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTYxNHB4IiBoZWlnaHQ9IjIyMXB4IiB2aWV3Qm94PSIwIDAgMTYxNCAyMjEiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5mbGF0bWFwPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMSIgcG9pbnRzPSIyNzkuMzg1NjYzIDEwMC4wMTM0NzEgMjQ1LjE1MTI1NyAxMTcuODk1OCAyNTEuNjg5NDQ3IDgwLjAyMDQxOTYgMjIzLjk5MzIzIDUzLjE5NjkyNjUgMjYyLjI2ODQ2IDQ3LjY3MDk4MzEgMjc5LjM4NTY2MyAxMy4yMTA4MjM5IDI5Ni41MDI4NjcgNDcuNjcwOTgzMSAzMzQuNzc4MDk3IDUzLjE5NjkyNjUgMzA3LjA4MTg4IDgwLjAyMDQxOTYgMzEzLjYyMDA3IDExNy44OTU4Ij48L3BvbHlnb24+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMiIgY3g9IjUzLjE2ODMyOSIgY3k9IjY2LjEwNDI4NTMiIHJ4PSI1My4xNjgzMjkiIHJ5PSI1Mi44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtMyIgcG9pbnRzPSIyNjcuMDI2ODYzIDk4LjEzNjI0OTYgMjMyLjc5MjQ1NiAxMTYuMDE4NTc4IDIzOS4zMzA2NDYgNzguMTQzMTk4MyAyMTEuNjM0NDI5IDUxLjMxOTcwNTIgMjQ5LjkwOTY1OSA0NS43OTM3NjE3IDI2Ny4wMjY4NjMgMTEuMzMzNjAyNiAyODQuMTQ0MDY2IDQ1Ljc5Mzc2MTcgMzIyLjQxOTI5NiA1MS4zMTk3MDUyIDI5NC43MjMwNzkgNzguMTQzMTk4MyAzMDEuMjYxMjY5IDExNi4wMTg1NzgiPjwvcG9seWdvbj4KICAgICAgICA8ZWxsaXBzZSBpZD0icGF0aC00IiBjeD0iNTMuMjk2OTU1NyIgY3k9IjY3LjMyODg0MTEiIHJ4PSI1My4xNjgzMjkiIHJ5PSI1Mi44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtNSIgY3g9IjUzLjQyMjY4MSIgY3k9IjY2LjMyODg0MTEiIHJ4PSI1My4xNjgzMjkiIHJ5PSI1Mi44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICA8L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0ibW9uYWRpYyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoLTE1NS4wMDAwMDAsIC0zNTguMDAwMDAwKSI+CiAgICAgICAgICAgIDxnIGlkPSJmbGF0bWFwIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxNTUuMDAwMDAwLCAzNTguMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtMTAiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDAuMDAwMDAwLCAyLjAwMDAwMCkiPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNMjQ3LjgxMDA5NSwxMTQuMjUwNTQ1IEwyNTMuNjYwMjk4LDgwLjM2MDYzNTMgTDI1My44NDAwOTUsNzkuMzE5MDc4NyBMMjUzLjA4MDg0NCw3OC41ODM3NTIxIEwyMjguMzEwODgzLDU0LjU5NDMwNjYgTDI2Mi41NTQyNDUsNDkuNjUwNDU5NSBMMjYzLjU5MjgzMyw0OS41MDA1MTQ1IEwyNjQuMDU5NjU1LDQ4LjU2MDcxMzQgTDI3OS4zODU2NjMsMTcuNzA2NTY3OSBMMjk0LjcxMTY3Miw0OC41NjA3MTM0IEwyOTUuMTc4NDk0LDQ5LjUwMDUxNDUgTDI5Ni4yMTcwODIsNDkuNjUwNDU5NSBMMzMwLjQ2MDQ0NCw1NC41OTQzMDY2IEwzMDUuNjkwNDgzLDc4LjU4Mzc1MjEgTDMwNC45MzEyMzIsNzkuMzE5MDc4NyBMMzA1LjExMTAyOSw4MC4zNjA2MzUzIEwzMTAuOTYxMjMyLDExNC4yNTA1NDUgTDI4MC4zMTE2NDYsOTguMjQwNzQ1MyBMMjc5LjM4NTY2Myw5Ny43NTcwNTg3IEwyNzguNDU5NjgxLDk4LjI0MDc0NTMgTDI0Ny44MTAwOTUsMTE0LjI1MDU0NSBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMiI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNTMuMTY4MzI5IiBjeT0iNjYuMTA0Mjg1MyIgcng9IjUxLjE2ODMyOSIgcnk9IjUwLjg5MzQ2MTQiPjwvZWxsaXBzZT4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iMjE0LjI4NjI2NyIgeT0iMi4wMjgyNzE0MSIgd2lkdGg9IjEyOC45MjA4MjMiIGhlaWdodD0iMTI4LjIzMzY1NCIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjMDAwMDAwIiBwb2ludHM9IjEzMy40NTkzODEgNTQuMzUwMTgyOCAxNjAuMDQzNTQ2IDU0LjM1MDE4MjggMTYwLjA0MzU0NiA0MS4xMjY4MTc0IDE4Ni42Mjc3MSA2Ny4yNDE0ODc3IDE2MC4wNDM1NDYgOTQuMDIwMjc4OSAxNjAuMDQzNTQ2IDgwLjc5NjkxMzUgMTMzLjQ1OTM4MSA4MC43OTY5MTM1Ij48L3BvbHlnb24+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtOCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNTg2LjAwMDAwMCwgMC4wMDAwMDApIj4KICAgICAgICAgICAgICAgICAgICA8ZyBpZD0iU3Rhci0xIj4KICAgICAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTMiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTIzNS40NTEyOTQsMTEyLjM3MzMyMyBMMjQxLjMwMTQ5Nyw3OC40ODM0MTQgTDI0MS40ODEyOTQsNzcuNDQxODU3NCBMMjQwLjcyMjA0Myw3Ni43MDY1MzA4IEwyMTUuOTUyMDgyLDUyLjcxNzA4NTIgTDI1MC4xOTU0NDQsNDcuNzczMjM4MiBMMjUxLjIzNDAzMiw0Ny42MjMyOTMyIEwyNTEuNzAwODU1LDQ2LjY4MzQ5MjEgTDI2Ny4wMjY4NjMsMTUuODI5MzQ2NiBMMjgyLjM1Mjg3MSw0Ni42ODM0OTIxIEwyODIuODE5NjkzLDQ3LjYyMzI5MzIgTDI4My44NTgyODEsNDcuNzczMjM4MiBMMzE4LjEwMTY0Myw1Mi43MTcwODUyIEwyOTMuMzMxNjgyLDc2LjcwNjUzMDggTDI5Mi41NzI0MzEsNzcuNDQxODU3NCBMMjkyLjc1MjIyOCw3OC40ODM0MTQgTDI5OC42MDI0MzEsMTEyLjM3MzMyMyBMMjY3Ljk1Mjg0NSw5Ni4zNjM1MjQgTDI2Ny4wMjY4NjMsOTUuODc5ODM3MyBMMjY2LjEwMDg4LDk2LjM2MzUyNCBMMjM1LjQ1MTI5NCwxMTIuMzczMzIzIFoiPjwvcGF0aD4KICAgICAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iIzAwMDAwMCIgcG9pbnRzPSIzNDcuNDM1MjAzIDUzLjI0ODQwNTcgMzc0LjAxOTM2OCA1My4yNDg0MDU3IDM3NC4wMTkzNjggNDAuMDI1MDQwNCA0MDAuNjAzNTMyIDY2LjEzOTcxMDcgMzc0LjAxOTM2OCA5Mi45MTg1MDE4IDM3NC4wMTkzNjggNzkuNjk1MTM2NSAzNDcuNDM1MjAzIDc5LjY5NTEzNjUiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSI0MjguODAwNjQ3IiB5PSIyLjQ3NzM4Mjg4IiB3aWR0aD0iMTI4LjkyMDgyMyIgaGVpZ2h0PSIxMjguMjMzNjU0IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtNCI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iNTMuMjk2OTU1NyIgY3k9IjY3LjMyODg0MTEiIHJ4PSI1MS4xNjgzMjkiIHJ5PSI1MC44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiMwMDAwMDAiIHBvaW50cz0iMTMzLjU4ODAwOCA1NS41NzQ3Mzg1IDE2MC4xNzIxNzIgNTUuNTc0NzM4NSAxNjAuMTcyMTcyIDQyLjM1MTM3MzIgMTg2Ljc1NjMzNyA2OC40NjYwNDM1IDE2MC4xNzIxNzIgOTUuMjQ0ODM0NiAxNjAuMTcyMTcyIDgyLjAyMTQ2OTMgMTMzLjU4ODAwOCA4Mi4wMjE0NjkzIj48L3BvbHlnb24+CiAgICAgICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBvbHlnb24iIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBmaWxsPSIjRkZGRkZGIiBwb2ludHM9IjQ5My4wODI1OTcgMjMgNTM5LjE2NTE5NCA1Ni4yNjU2MTY3IDUyMS41NjMyMDggMTEwLjA5MDUxNSA0NjQuNjAxOTg2IDExMC4wOTA1MTUgNDQ3IDU2LjI2NTYxNjciPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDx0ZXh0IGlkPSJBLT0mZ3Q7LUZbQl0iIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI1OS40NjcwMjEzIiB5PSIyMTUiPkEgPSZndDsgRltCXTwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iQi09Jmd0Oy0oQS09Jmd0Oy1GW0NdKSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjY2NC41NzA2OTYiIHk9IjIxNSI+QiA9Jmd0OyAoQSA9Jmd0OyBGW0NdKTwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0NdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTMyNy4xMTAzIiB5PSIyMTUiPkEgPSZndDsgRltDXTwvdHNwYW4+CiAgICAgICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgICAgICA8ZyBpZD0iR3JvdXAtOSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTI2OC4wMDAwMDAsIDEuMDAwMDAwKSI+CiAgICAgICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC01Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICAgICAgPGVsbGlwc2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI1My40MjI2ODEiIGN5PSI2Ni4zMjg4NDExIiByeD0iNTEuMTY4MzI5IiByeT0iNTAuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjMDAwMDAwIiBwb2ludHM9IjEzMy43MTM3MzMgNTMuMDIzODUgMTYwLjI5Nzg5OCA1My4wMjM4NSAxNjAuMjk3ODk4IDM5LjgwMDQ4NDcgMTg2Ljg4MjA2MiA2NS45MTUxNTQ5IDE2MC4yOTc4OTggOTIuNjkzOTQ2MSAxNjAuMjk3ODk4IDc5LjQ3MDU4MDcgMTMzLjcxMzczMyA3OS40NzA1ODA3Ij48L3BvbHlnb24+CiAgICAgICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iMjE1LjA3OTE3NyIgeT0iMi4yNTI4MjcxNCIgd2lkdGg9IjEyOC45MjA4MjMiIGhlaWdodD0iMTI4LjIzMzY1NCIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUG9seWdvbiIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGZpbGw9IiNGRkZGRkYiIHBvaW50cz0iMjgwLjA4MjU5NyAyMyAzMjYuMTY1MTk0IDU2LjI2NTYxNjcgMzA4LjU2MzIwOCAxMTAuMDkwNTE1IDI1MS42MDE5ODYgMTEwLjA5MDUxNSAyMzQgNTYuMjY1NjE2NyI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMSIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIxMTc4LjUwMDk3IDUzLjIwNzU5MjkgMTIwOS43MTk1NCA1My4yMDc1OTI5IDEyMDkuNzE5NTQgMzcuNjk4NzA3NiAxMjQwLjkzODEgNjguMzI3MDI0NiAxMjA5LjcxOTU0IDk5LjczNDI0ODggMTIwOS43MTk1NCA4NC4yMjUzNjM1IDExNzguNTAwOTcgODQuMjI1MzYzNSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHRleHQgaWQ9ImZsYXRNYXAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1Cb2xkLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDUiIGZvbnQtd2VpZ2h0PSJib2xkIiBmaWxsPSIjRjZBNjIzIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzc1Ljc4MTY3MyIgeT0iODIiPmZsYXRNYXA8L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8L2c+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 23: Type chart for flatMap applied to Check

This is quite an odd method. We can implement it, but it is hard to find a use for it. Go ahead and implement `flatMap` for `Check`, and then we’ll see a more generally useful method.

It’s the same implementation strategy as before with one wrinkle: `Validated` doesn’t have a `flatMap` method. To implement `flatMap` we must momentarily switch to `Either` and then switch back to `Validated`. The `withEither` method on `Validated` does exactly this. From here we can just follow the types to implement `apply`.

```scala
import cats.Semigroup
import cats.data.Validated

sealed trait Check[E, A, B] {
  def apply(in: A)(implicit s: Semigroup[E]): Validated[E, B]

  def flatMap[C](f: B => Check[E, A, C]) =
    FlatMap[E, A, B, C](this, f)

  // other methods...
}

final case class FlatMap[E, A, B, C](
  check: Check[E, A, B],
  func: B => Check[E, A, C]) extends Check[E, A, C] {

  def apply(a: A)(implicit s: Semigroup[E]): Validated[E, C] =
    check(a).withEither(_.flatMap(b => func(b)(a).toEither))
}

// other data types...
```

We can write a more useful combinator that chains together two `Checks`. The output of the first check is connected to the input of the second. This is analogous to function composition using `andThen`:

```scala
val f: A => B = ???
val g: B => C = ???
val h: A => C = f andThen g
```

A `Check` is basically a function `A => Validated[E, B]` so we can define an analagous `andThen` method:

```scala
trait Check[E, A, B] {
  def andThen[C](that: Check[E, B, C]): Check[E, A, C]
}
```

Implement `andThen` now!

Here’s a minimal definition of `andThen` and its corresponding `AndThen` class:

```scala
sealed trait Check[E, A, B] {
  import Check._

  def apply(in: A)(implicit s: Semigroup[E]): Validated[E, B]

  def andThen[C](that: Check[E, B, C]): Check[E, A, C] =
    AndThen[E, A, B, C](this, that)
}

final case class AndThen[E, A, B, C](
  check1: Check[E, A, B],
  check2: Check[E, B, C]) extends Check[E, A, C] {

  def apply(a: A)(implicit s: Semigroup[E]): Validated[E, C] =
    check1(a).withEither(_.flatMap(b => check2(b).toEither))
}
```

### 10.4.3 Recap

We now have two algebraic data types, `Predicate` and `Check`, and a host of combinators with their associated case class implementations. Look at the following solution for a complete definition of each ADT.

Here’s our final implementaton, including some tidying and repackaging of the code:

```scala
import cats.Semigroup
import cats.data.Validated
import cats.data.Validated._   // for Valid and Invalid
import cats.syntax.semigroup._ // for |+|
import cats.syntax.apply._     // for mapN
import cats.syntax.validated._ // for valid and invalid
```

Here is our complete implementation of `Predicate`, including the `and` and `or` combinators and a `Predicate.apply` method to create a `Predicate` from a function:

```scala
sealed trait Predicate[E, A] {
  import Predicate._

  def and(that: Predicate[E, A]): Predicate[E, A] =
    And(this, that)

  def or(that: Predicate[E, A]): Predicate[E, A] =
    Or(this, that)

  def apply(a: A)(implicit s: Semigroup[E]): Validated[E, A] =
    this match {
      case Pure(func) =>
        func(a)

      case And(left, right) =>
        (left(a), right(a)).mapN((_, _) => a)

      case Or(left, right) =>
        left(a) match {
          case Valid(a1)   => Valid(a)
          case Invalid(e1) =>
            right(a) match {
              case Valid(a2)   => Valid(a)
              case Invalid(e2) => Invalid(e1 |+| e2)
            }
        }
    }
}

object Predicate {
  final case class And[E, A](
    left: Predicate[E, A],
    right: Predicate[E, A]) extends Predicate[E, A]

  final case class Or[E, A](
    left: Predicate[E, A],
    right: Predicate[E, A]) extends Predicate[E, A]

  final case class Pure[E, A](
    func: A => Validated[E, A]) extends Predicate[E, A]

  def apply[E, A](f: A => Validated[E, A]): Predicate[E, A] =
    Pure(f)

  def lift[E, A](err: E, fn: A => Boolean): Predicate[E, A] =
    Pure(a => if(fn(a)) a.valid else err.invalid)
}
```

Here is a complete implementation of `Check`. Due to [a type inference bug](https://issues.scala-lang.org/browse/SI-6680) in Scala’s pattern matching, we’ve switched to implementing `apply` using inheritance:

```scala
sealed trait Check[E, A, B] {
  import Check._

  def apply(in: A)(implicit s: Semigroup[E]): Validated[E, B]

  def map[C](f: B => C): Check[E, A, C] =
    Map[E, A, B, C](this, f)

  def flatMap[C](f: B => Check[E, A, C]) =
    FlatMap[E, A, B, C](this, f)

  def andThen[C](next: Check[E, B, C]): Check[E, A, C] =
    AndThen[E, A, B, C](this, next)
}

object Check {
  final case class Map[E, A, B, C](
    check: Check[E, A, B],
    func: B => C) extends Check[E, A, C] {

    def apply(a: A)
        (implicit s: Semigroup[E]): Validated[E, C] =
      check(a) map func
  }

  final case class FlatMap[E, A, B, C](
    check: Check[E, A, B],
    func: B => Check[E, A, C]) extends Check[E, A, C] {

    def apply(a: A)
        (implicit s: Semigroup[E]): Validated[E, C] =
      check(a).withEither(_.flatMap(b => func(b)(a).toEither))
  }

  final case class AndThen[E, A, B, C](
    check: Check[E, A, B],
    next: Check[E, B, C]) extends Check[E, A, C] {

    def apply(a: A)
        (implicit s: Semigroup[E]): Validated[E, C] =
      check(a).withEither(_.flatMap(b => next(b).toEither))
  }

  final case class Pure[E, A, B](
    func: A => Validated[E, B]) extends Check[E, A, B] {

    def apply(a: A)
        (implicit s: Semigroup[E]): Validated[E, B] =
      func(a)
  }

  final case class PurePredicate[E, A](
    pred: Predicate[E, A]) extends Check[E, A, A] {

    def apply(a: A)
        (implicit s: Semigroup[E]): Validated[E, A] =
      pred(a)
  }

  def apply[E, A](pred: Predicate[E, A]): Check[E, A, A] =
    PurePredicate(pred)

  def apply[E, A, B]
      (func: A => Validated[E, B]): Check[E, A, B] =
    Pure(func)
}
```

We have a complete implementation of `Check` and `Predicate` that do most of what we originally set out to do. However, we are not finished yet. You have probably recognised structure in `Predicate` and `Check` that we can abstract over: `Predicate` has a monoid and `Check` has a monad. Furthermore, in implementing `Check` you might have felt the implementation doesn’t do much—all we do is call through to underlying methods on `Predicate` and `Validated`.

There are a lot of ways this library could be cleaned up. However, let’s implement some examples to prove to ourselves that our library really does work, and then we’ll turn to improving it.

Implement checks for some of the examples given in the introduction:

- A username must contain at least four characters and consist entirely of alphanumeric characters
- An email address must contain an `@` sign. Split the string at the `@`. The string to the left must not be empty. The string to the right must be at least three characters long and contain a dot.

You might find the following predicates useful:

```scala
import cats.data.{NonEmptyList, Validated}

type Errors = NonEmptyList[String]

def error(s: String): NonEmptyList[String] =
  NonEmptyList(s, Nil)

def longerThan(n: Int): Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must be longer than $n characters"),
    str => str.size > n)

val alphanumeric: Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must be all alphanumeric characters"),
    str => str.forall(_.isLetterOrDigit))

def contains(char: Char): Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must contain the character $char"),
    str => str.contains(char))

def containsOnce(char: Char): Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must contain the character $char only once"),
    str => str.filter(c => c == char).size == 1)
```

Here’s our reference solution. Implementing this required more thought than we expected. Switching between `Check` and `Predicate` at appropriate places felt a bit like guesswork till we got the rule into our heads that `Predicate` doesn’t transform its input. With this rule in mind things went fairly smoothly. In later sections we’ll make some changes that make the library easier to use.

```scala
import cats.data.{NonEmptyList, Validated}
import cats.syntax.apply._     // for mapN
import cats.syntax.validated._ // for valid and invalid
```

Here’s the implementation of `checkUsername`:

```scala
// A username must contain at least four characters
// and consist entirely of alphanumeric characters

val checkUsername: Check[Errors, String, String] =
  Check(longerThan(3) and alphanumeric)
```

And here’s the implementation of `checkEmail`, built up from a number of smaller components:

```scala
// An email address must contain a single \`@\` sign.
// Split the string at the \`@\`.
// The string to the left must not be empty.
// The string to the right must be
// at least three characters long and contain a dot.

val splitEmail: Check[Errors, String, (String, String)] =
  Check(_.split('@') match {
    case Array(name, domain) =>
      (name, domain).validNel[String]

    case other =>
      "Must contain a single @ character".
        invalidNel[(String, String)]
  })

val checkLeft: Check[Errors, String, String] =
  Check(longerThan(0))

val checkRight: Check[Errors, String, String] =
  Check(longerThan(3) and contains('.'))

val joinEmail: Check[Errors, (String, String), String] =
  Check { case (l, r) =>
    (checkLeft(l), checkRight(r)).mapN(_ + "@" + _)
  }

val checkEmail: Check[Errors, String, String] =
  splitEmail andThen joinEmail
```

Finally, here’s a check for a `User` that depends on `checkUsername` and `checkEmail`:

```scala
final case class User(username: String, email: String)

def createUser(
      username: String,
      email: String): Validated[Errors, User] =
  (checkUsername(username), checkEmail(email)).mapN(User)
```

We can check our work by creating a couple of example users:

```scala
createUser("Noel", "noel@underscore.io")
// res14: cats.data.Validated[wrapper.Errors,User] = Valid(User(Noel,noel@underscore.io))

createUser("", "dave@underscore@io")
// res15: cats.data.Validated[wrapper.Errors,User] = Invalid(NonEmptyList(Must be longer than 3 characters, Must contain a single @ character))
```

One distinct disadvantage of our example is that it doesn’t tell us *where* the errors came from. We can either achieve that through judicious manipulation of error messages, or we can modify our library to track error locations as well as messages. Tracking error locations is outside the scope of this case study, so we’ll leave this as an exercise to the reader.

## 10.5 Kleislis

We’ll finish off this case study by cleaning up the implementation of `Check`. A justifiable criticism of our approach is that we’ve written a lot of code to do very little. A `Predicate` is essentially a function `A => Validated[E, A]`, and a `Check` is basically a wrapper that lets us compose these functions.

We can abstract `A => Validated[E, A]` to `A => F[B]`, which you’ll recognise as the type of function you pass to the `flatMap` method on a monad. Imagine we have the following sequence of operations:

- We lift some value into a monad (by using `pure`, for example). This is a function with type `A => F[A]`.
- We then sequence some transformations on the monad using `flatMap`.

We can illustrate this as shown in Figure 24. We can also write out this example using the monad API as follows:

```scala
val aToB: A => F[B] = ???
val bToC: B => F[C] = ???

def example[A, C](a: A): F[C] =
  aToB(a).flatMap(bToC)
```

![Figure 24: Sequencing monadic transforms](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTQ3NnB4IiBoZWlnaHQ9IjIyMHB4IiB2aWV3Qm94PSIwIDAgMTQ3NiAyMjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5rbGVpc2xpPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMSIgY3g9IjUzLjE2ODMyOSIgY3k9IjY3Ljg5MzQ2MTQiIHJ4PSI1My4xNjgzMjkiIHJ5PSI1Mi44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgPGVsbGlwc2UgaWQ9InBhdGgtMiIgY3g9IjI3OS4xNjgzMjkiIGN5PSI2Ny44OTM0NjE0IiByeD0iNTMuMTY4MzI5IiByeT0iNTIuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgIDxlbGxpcHNlIGlkPSJwYXRoLTMiIGN4PSI2MjcuMTY4MzI5IiBjeT0iNjUuODkzNDYxNCIgcng9IjUzLjE2ODMyOSIgcnk9IjUyLjg5MzQ2MTQiPjwvZWxsaXBzZT4KICAgICAgICA8cG9seWdvbiBpZD0icGF0aC00IiBwb2ludHM9Ijg1My4zOTI0MzMgOTkuODAyNjQ3IDgxOS4xNTgwMjcgMTE3LjY4NDk3NiA4MjUuNjk2MjE3IDc5LjgwOTU5NTcgNzk4IDUyLjk4NjEwMjYgODM2LjI3NTIzIDQ3LjQ2MDE1OTIgODUzLjM5MjQzMyAxMyA4NzAuNTA5NjM3IDQ3LjQ2MDE1OTIgOTA4Ljc4NDg2NyA1Mi45ODYxMDI2IDg4MS4wODg2NSA3OS44MDk1OTU3IDg4Ny42MjY4NCAxMTcuNjg0OTc2Ij48L3BvbHlnb24+CiAgICAgICAgPHBvbHlnb24gaWQ9InBhdGgtNSIgcG9pbnRzPSIxMjAxLjM5MjQzIDk5LjgwMjY0NyAxMTY3LjE1ODAzIDExNy42ODQ5NzYgMTE3My42OTYyMiA3OS44MDk1OTU3IDExNDYgNTIuOTg2MTAyNiAxMTg0LjI3NTIzIDQ3LjQ2MDE1OTIgMTIwMS4zOTI0MyAxMyAxMjE4LjUwOTY0IDQ3LjQ2MDE1OTIgMTI1Ni43ODQ4NyA1Mi45ODYxMDI2IDEyMjkuMDg4NjUgNzkuODA5NTk1NyAxMjM1LjYyNjg0IDExNy42ODQ5NzYiPjwvcG9seWdvbj4KICAgIDwvZGVmcz4KICAgIDxnIGlkPSJQYWdlLTEiIHN0cm9rZT0ibm9uZSIgc3Ryb2tlLXdpZHRoPSIxIiBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPgogICAgICAgIDxnIGlkPSJrbGVpc2xpIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgtMjIzLjAwMDAwMCwgLTM4LjAwMDAwMCkiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgeD0iMCIgeT0iMCIgd2lkdGg9IjE5MjEiIGhlaWdodD0iMzAwIj48L3JlY3Q+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cC0xNSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMjIzLjAwMDAwMCwgMzguMDAwMDAwKSI+CiAgICAgICAgICAgICAgICA8ZyBpZD0iT3ZhbC0xIj4KICAgICAgICAgICAgICAgICAgICA8dXNlIGZpbGw9IiNGRkZGRkYiIGZpbGwtcnVsZT0iZXZlbm9kZCIgeGxpbms6aHJlZj0iI3BhdGgtMSI+PC91c2U+CiAgICAgICAgICAgICAgICAgICAgPGVsbGlwc2Ugc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIGN4PSI1My4xNjgzMjkiIGN5PSI2Ny44OTM0NjE0IiByeD0iNTEuMTY4MzI5IiByeT0iNTAuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPGcgaWQ9Ik92YWwtMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTIiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxlbGxpcHNlIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBjeD0iMjc5LjE2ODMyOSIgY3k9IjY3Ljg5MzQ2MTQiIHJ4PSI1MS4xNjgzMjkiIHJ5PSI1MC44OTM0NjE0Ij48L2VsbGlwc2U+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSIyMTQiIHk9IjQiIHdpZHRoPSIxMjguOTIwODIzIiBoZWlnaHQ9IjEyOC4yMzM2NTQiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xIiBmaWxsPSIjMDAwMDAwIiBwb2ludHM9IjEzMyA1Ni4yMjMzNjU0IDE1OS41ODQxNjUgNTYuMjIzMzY1NCAxNTkuNTg0MTY1IDQzIDE4Ni4xNjgzMjkgNjkuMTE0NjcwMyAxNTkuNTg0MTY1IDk1Ljg5MzQ2MTQgMTU5LjU4NDE2NSA4Mi42NzAwOTYxIDEzMyA4Mi42NzAwOTYxIj48L3BvbHlnb24+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iQS09Jmd0Oy1GW0FdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTkuNDY3MDIxMyIgeT0iMjE1Ij5BID0mZ3Q7IEZbQV08L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9ImZsYXRNYXAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1Cb2xkLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDUiIGZvbnQtd2VpZ2h0PSJib2xkIiBmaWxsPSIjRjZBNjIzIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMzY1Ljc4MTY3MyIgeT0iODIiPmZsYXRNYXA8L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9ImZsYXRNYXAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1Cb2xkLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNDUiIGZvbnQtd2VpZ2h0PSJib2xkIiBmaWxsPSIjRjZBNjIzIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iOTQwLjc4MTY3MyIgeT0iODIiPmZsYXRNYXA8L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPHRleHQgaWQ9IkEtPSZndDstRltCXSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI0MCIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYzOC4xMzc4MTQiIHk9IjIxMyI+QSA9Jmd0OyBGW0JdPC90c3Bhbj4KICAgICAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgICAgIDxnIGlkPSJPdmFsLTEiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC0zIj48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8ZWxsaXBzZSBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgY3g9IjYyNy4xNjgzMjkiIGN5PSI2NS44OTM0NjE0IiByeD0iNTEuMTY4MzI5IiByeT0iNTAuODkzNDYxNCI+PC9lbGxpcHNlPgogICAgICAgICAgICAgICAgPC9nPgogICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iNzg4IiB5PSIyIiB3aWR0aD0iMTI4LjkyMDgyMyIgaGVpZ2h0PSIxMjguMjMzNjU0IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iMTM0NSIgeT0iMiIgd2lkdGg9IjEyOC45MjA4MjMiIGhlaWdodD0iMTI4LjIzMzY1NCIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiMwMDAwMDAiIHBvaW50cz0iNzA3IDU0LjIyMzM2NTQgNzMzLjU4NDE2NSA1NC4yMjMzNjU0IDczMy41ODQxNjUgNDEgNzYwLjE2ODMyOSA2Ny4xMTQ2NzAzIDczMy41ODQxNjUgOTMuODkzNDYxNCA3MzMuNTg0MTY1IDgwLjY3MDA5NjEgNzA3IDgwLjY3MDA5NjEiPjwvcG9seWdvbj4KICAgICAgICAgICAgICAgIDxnIGlkPSJTdGFyLTEiPgogICAgICAgICAgICAgICAgICAgIDx1c2UgZmlsbD0iI0ZGRkZGRiIgZmlsbC1ydWxlPSJldmVub2RkIiB4bGluazpocmVmPSIjcGF0aC00Ij48L3VzZT4KICAgICAgICAgICAgICAgICAgICA8cGF0aCBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgZD0iTTgyMS44MTY4NjUsMTE0LjAzOTcyMSBMODI3LjY2NzA2OCw4MC4xNDk4MTE0IEw4MjcuODQ2ODY1LDc5LjEwODI1NDggTDgyNy4wODc2MTQsNzguMzcyOTI4MiBMODAyLjMxNzY1Myw1NC4zODM0ODI3IEw4MzYuNTYxMDE1LDQ5LjQzOTYzNTYgTDgzNy41OTk2MDMsNDkuMjg5NjkwNiBMODM4LjA2NjQyNSw0OC4zNDk4ODk1IEw4NTMuMzkyNDMzLDE3LjQ5NTc0NCBMODY4LjcxODQ0MSw0OC4zNDk4ODk1IEw4NjkuMTg1MjY0LDQ5LjI4OTY5MDYgTDg3MC4yMjM4NTIsNDkuNDM5NjM1NiBMOTA0LjQ2NzIxNCw1NC4zODM0ODI3IEw4NzkuNjk3MjUzLDc4LjM3MjkyODIgTDg3OC45MzgwMDIsNzkuMTA4MjU0OCBMODc5LjExNzc5OSw4MC4xNDk4MTE0IEw4ODQuOTY4MDAyLDExNC4wMzk3MjEgTDg1NC4zMTg0MTYsOTguMDI5OTIxNCBMODUzLjM5MjQzMyw5Ny41NDYyMzQ3IEw4NTIuNDY2NDUxLDk4LjAyOTkyMTQgTDgyMS44MTY4NjUsMTE0LjAzOTcyMSBaIj48L3BhdGg+CiAgICAgICAgICAgICAgICA8L2c+CiAgICAgICAgICAgICAgICA8dGV4dCBpZD0iQi09Jmd0Oy1GW0NdIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjQwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTE5My40MDA2MiIgeT0iMjEzIj5CID0mZ3Q7IEZbQ108L3RzcGFuPgogICAgICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICAgICAgPGcgaWQ9IlN0YXItMSI+CiAgICAgICAgICAgICAgICAgICAgPHVzZSBmaWxsPSIjRkZGRkZGIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiIHhsaW5rOmhyZWY9IiNwYXRoLTUiPjwvdXNlPgogICAgICAgICAgICAgICAgICAgIDxwYXRoIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBkPSJNMTE2OS44MTY4NiwxMTQuMDM5NzIxIEwxMTc1LjY2NzA3LDgwLjE0OTgxMTQgTDExNzUuODQ2ODYsNzkuMTA4MjU0OCBMMTE3NS4wODc2MSw3OC4zNzI5MjgyIEwxMTUwLjMxNzY1LDU0LjM4MzQ4MjcgTDExODQuNTYxMDEsNDkuNDM5NjM1NiBMMTE4NS41OTk2LDQ5LjI4OTY5MDYgTDExODYuMDY2NDMsNDguMzQ5ODg5NSBMMTIwMS4zOTI0MywxNy40OTU3NDQgTDEyMTYuNzE4NDQsNDguMzQ5ODg5NSBMMTIxNy4xODUyNiw0OS4yODk2OTA2IEwxMjE4LjIyMzg1LDQ5LjQzOTYzNTYgTDEyNTIuNDY3MjEsNTQuMzgzNDgyNyBMMTIyNy42OTcyNSw3OC4zNzI5MjgyIEwxMjI2LjkzOCw3OS4xMDgyNTQ4IEwxMjI3LjExNzgsODAuMTQ5ODExNCBMMTIzMi45NjgsMTE0LjAzOTcyMSBMMTIwMi4zMTg0Miw5OC4wMjk5MjE0IEwxMjAxLjM5MjQzLDk3LjU0NjIzNDcgTDEyMDAuNDY2NDUsOTguMDI5OTIxNCBMMTE2OS44MTY4NiwxMTQuMDM5NzIxIFoiPjwvcGF0aD4KICAgICAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEiIGZpbGw9IiMwMDAwMDAiIHBvaW50cz0iMTI4MyA1NC4yMjMzNjU0IDEzMDkuNTg0MTYgNTQuMjIzMzY1NCAxMzA5LjU4NDE2IDQxIDEzMzYuMTY4MzMgNjcuMTE0NjcwMyAxMzA5LjU4NDE2IDkzLjg5MzQ2MTQgMTMwOS41ODQxNiA4MC42NzAwOTYxIDEyODMgODAuNjcwMDk2MSI+PC9wb2x5Z29uPgogICAgICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBvbHlnb24iIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiBmaWxsPSIjRkZGRkZGIiBwb2ludHM9IjE0MDkuMDgyNiAyMSAxNDU1LjE2NTE5IDU0LjI2NTYxNjcgMTQzNy41NjMyMSAxMDguMDkwNTE1IDEzODAuNjAxOTkgMTA4LjA5MDUxNSAxMzYzIDU0LjI2NTYxNjciPjwvcG9seWdvbj4KICAgICAgICAgICAgPC9nPgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 24: Sequencing monadic transforms

Recall that `Check` is, in the abstract, allowing us to compose functions of type `A => F[B]`. We can write the above in terms of `andThen` as:

```scala
val aToC = aToB andThen bToC
```

The result is a (wrapped) function `aToC` of type `A => F[C]` that we can subsequently apply to a value of type `A`.

We have achieved the same thing as the `example` method without having to reference an argument of type `A`. The `andThen` method on `Check` is analogous to function composition, but is composing function `A => F[B]` instead of `A => B`.

The abstract concept of composing functions of type `A => F[B]` has a name: a *Kleisli*.

Cats contains a data type [`cats.data.Kleisli`](http://typelevel.org/cats/api/cats/data/Kleisli.html) that wraps a function just as `Check` does. `Kleisli` has all the methods of `Check` plus some additional ones. If `Kleisli` seems familiar to you, then congratulations. You’ve seen through its disguise and recognised it as another concept from earlier in the book: `Kleisli` is just another name for `ReaderT`.

Here is a simple example using `Kleisli` to transform an integer into a list of integers through three steps:

```scala
import cats.data.Kleisli
import cats.instances.list._ // for Monad
```

These steps each transform an input `Int` into an output of type `List[Int]`:

```scala
val step1: Kleisli[List, Int, Int] =
  Kleisli(x => List(x + 1, x - 1))

val step2: Kleisli[List, Int, Int] =
  Kleisli(x => List(x, -x))

val step3: Kleisli[List, Int, Int] =
  Kleisli(x => List(x * 2, x / 2))
```

We can combine the steps into a single pipeline that combines the underlying `Lists` using `flatMap`:

```scala
val pipeline = step1 andThen step2 andThen step3
```

The result is a function that consumes a single `Int` and returns eight outputs, each produced by a different combination of transformations from `step1`, `step2`, and `step3`:

```scala
pipeline.run(20)
// res2: List[Int] = List(42, 10, -42, -10, 38, 9, -38, -9)
```

The only notable difference between `Kleisli` and `Check` in terms of API is that `Kleisli` renames our `apply` method to `run`.

Let’s replace `Check` with `Kleisli` in our validation examples. To do so we need to make a few changes to `Predicate`. We must be able to convert a `Predicate` to a function, as `Kleisli` only works with functions. Somewhat more subtly, when we convert a `Predicate` to a function, it should have type `A => Either[E, A]` rather than `A => Validated[E, A]` because `Kleisli` relies on the wrapped function returning a monad.

Add a method to `Predicate` called `run` that returns a function of the correct type. Leave the rest of the code in `Predicate` the same.

Here’s an abbreviated definition of `run`. Like `apply`, the method must accept an implicit `Semigroup`:

```scala
import cats.Semigroup
import cats.data.Validated

sealed trait Predicate[E, A] {
  def run(implicit s: Semigroup[E]): A => Either[E, A] =
    (a: A) => this(a).toEither

  def apply(a: A): Validated[E, A] =
    ??? // etc...

  // other methods...
}
```

Now rewrite our username and email validation example in terms of `Kleisli` and `Predicate`. Here are few tips in case you get stuck:

First, remember that the `run` method on `Predicate` takes an implicit parameter. If you call `aPredicate.run(a)` it will try to pass the implicit parameter explicitly. If you want to create a function from a `Predicate` and immediately apply that function, use `aPredicate.run.apply(a)`

Second, type inference can be tricky in this exercise. We found that the following definitions helped us to write code with fewer type declarations.

```scala
type Result[A] = Either[Errors, A]

type Check[A, B] = Kleisli[Result, A, B]

// Create a check from a function:
def check[A, B](func: A => Result[B]): Check[A, B] =
  Kleisli(func)

// Create a check from a Predicate:
def checkPred[A](pred: Predicate[Errors, A]): Check[A, A] =
  Kleisli[Result, A, A](pred.run)
```

Working around limitations of type inference can be quite frustrating when writing this code, Working out when to convert between `Predicates`, functions, and `Validated`, and `Either` simplifies things, but the process is still complex:

```scala
import cats.data.{Kleisli, NonEmptyList, Validated}
import cats.instances.either._   // for Semigroupal
import cats.instances.list._     // for Monad
```

Here is the preamble we suggested in the main text of the case study:

```scala
type Errors = NonEmptyList[String]

def error(s: String): NonEmptyList[String] =
  NonEmptyList(s, Nil)

type Result[A] = Either[Errors, A]

type Check[A, B] = Kleisli[Result, A, B]

def check[A, B](func: A => Result[B]): Check[A, B] =
  Kleisli(func)

def checkPred[A](pred: Predicate[Errors, A]): Check[A, A] =
  Kleisli[Result, A, A](pred.run)
```

Our base predicate definitions are essenitally unchanged:

```scala
def longerThan(n: Int): Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must be longer than $n characters"),
    str => str.size > n)

val alphanumeric: Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must be all alphanumeric characters"),
    str => str.forall(_.isLetterOrDigit))

def contains(char: Char): Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must contain the character $char"),
    str => str.contains(char))

def containsOnce(char: Char): Predicate[Errors, String] =
  Predicate.lift(
    error(s"Must contain the character $char only once"),
    str => str.filter(c => c == char).size == 1)
```

Our username and email examples are slightly different in that we make use of `check()` and `checkPred()` in different situations:

```scala
val checkUsername: Check[String, String] =
  checkPred(longerThan(3) and alphanumeric)

val splitEmail: Check[String, (String, String)] =
  check(_.split('@') match {
    case Array(name, domain) =>
      Right((name, domain))

    case other =>
      Left(error("Must contain a single @ character"))
  })

val checkLeft: Check[String, String] =
  checkPred(longerThan(0))

val checkRight: Check[String, String] =
  checkPred(longerThan(3) and contains('.'))

val joinEmail: Check[(String, String), String] =
  check {
    case (l, r) =>
      (checkLeft(l), checkRight(r)).mapN(_ + "@" + _)
  }

val checkEmail: Check[String, String] =
  splitEmail andThen joinEmail
```

Finally, we can see that our `createUser` example works as expected using `Kleisli`:

```scala
final case class User(username: String, email: String)

def createUser(
      username: String,
      email: String): Either[Errors, User] = (
  checkUsername.run(username),
  checkEmail.run(email)
).mapN(User)

createUser("Noel", "noel@underscore.io")
// res16: Either[Errors,User] = Right(User(Noel,noel@underscore.io))

createUser("", "dave@underscore@io")
// res17: Either[Errors,User] = Left(NonEmptyList(Must be longer than 3 characters))
```

We have now written our code entirely in terms of `Kleisli` and `Predicate`, completely removing `Check`. This is a good first step to simplifying our library. There’s still plenty more to do, but we have a sophisticated building block from Cats to work with. We’ll leave further improvements up to the reader.

## 10.6 Summary

This case study has been an exercise in removing rather than building abstractions. We started with a fairly complex `Check` type. Once we realised we were conflating two concepts, we separated out `Predicate` leaving us with something that could be implemented with `Kleisli`.

We made several design choices above that reasonable developers may disagree with. Should the method that converts a `Predicate` to a function really be called `run` instead of, say, `toFunction`? Should `Predicate` be a subtype of `Function` to begin with? Many functional programmers prefer to avoid subtyping because it plays poorly with implicit resolution and type inference, but there could be an argument to use it here. As always the best decisions depend on the context in which the library will be used.

## 11 Case Study: CRDTs

In this case study we will explore *Commutative Replicated Data Types (CRDTs)*, a family of data structures that can be used to reconcile eventually consistent data.

We’ll start by describing the utility and difficulty of eventually consistent systems, then show how we can use monoids and their extensions to solve the issues that arise. Finally, we will model the solutions in Scala.

Our goal here is to focus on the implementation in Scala of a particular type of CRDT. We’re not aiming at a comprehensive survey of all CRDTs. CRDTs are a fast-moving field and we advise you to read the literature to learn about more.

## 11.1 Eventual Consistency

As soon as a system scales beyond a single machine we have to make a fundamental choice about how we manage data.

One approach is to build a system that is *consistent*, meaning that all machines have the same view of data. For example, if a user changes their password then all machines that store a copy of that password must accept the change before we consider the operation to have completed successfully.

Consistent systems are easy to work with but they have their disadvantages. They tend to have high latency because a single change can result in many messages being sent between machines. They also tend to have relatively low uptime because outages can cut communications between machines creating a *network partition*. When there is a network partition, a consistent system may refuse further updates to prevent inconsistencies across machines.

An alternative approach is an *eventually consistent* system. This means that at any particular point in time machines are allowed to have differing views of data. However, if all machines can communicate and there are no further updates they will eventually all have the same view of data.

Eventually consistent systems require less communication between machines so latency can be lower. A partitioned machine can still accept updates and reconcile its changes when the network is fixed, so systems can also have better uptime.

The big question is: how do we do this reconciliation between machines? CRDTs provide one approach to the problem.

## 11.2 The GCounter

Let’s look at one particular CRDT implementation. Then we’ll attempt to generalise properties to see if we can find a general pattern.

The data structure we will look at is called a *GCounter*. It is a distributed *increment-only* counter that can be used, for example, to count the number of visitors to a web site where requests are served by many web servers.

### 11.2.1 Simple Counters

To see why a straightforward counter won’t work, imagine we have two servers storing a simple count of visitors. Let’s call the machines `A` and `B`. Each machine is storing an integer counter and the counters all start at zero as shown in Figure 25.

![Figure 25: Simple counters: initial state](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjM2MHB4IiB2aWV3Qm94PSIwIDAgMTc2MSAzNjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5zaW1wbGUtY291bnRlcjE8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz48L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0ic2ltcGxlLWNvdW50ZXIxIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzYxIiBoZWlnaHQ9IjM2MCI+PC9yZWN0PgogICAgICAgICAgICA8dGV4dCBpZD0iTWFjaGluZS1CIiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjQyIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI5ODEuMjgzMjAzIiB5PSI2NCI+TWFjaGluZSBCPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSI5ODEiIHk9IjEyMSIgd2lkdGg9IjE5NiIgaGVpZ2h0PSIxOTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJNYWNoaW5lLUEiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjU4My40MzE2NDEiIHk9IjY0Ij5NYWNoaW5lIEE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSIwIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjgwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI2NTYiIHk9IjI0NiI+MDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iODAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEwNTUiIHk9IjI0NiI+MDwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iNTgyIiB5PSIxMjEiIHdpZHRoPSIxOTYiIGhlaWdodD0iMTk2IiByeD0iOCI+PC9yZWN0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 25: Simple counters: initial state

Now imagine we receive some web traffic. Our load balancer distributes five incoming requests to `A` and `B`, `A` serving three visitors and `B` two. The machines have inconsistent views of the system state that they need to *reconcile* to achieve consistency. One reconciliation strategy with simple counters is to exchange counts and add them as shown in Figure 26.

![Figure 26: Simple counters: first round of requests and reconciliation](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjY2MHB4IiB2aWV3Qm94PSIwIDAgMTc2MSA2NjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5zaW1wbGUtY291bnRlcjM8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz48L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0ic2ltcGxlLWNvdW50ZXIzIj4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzYxIiBoZWlnaHQ9IjY2MCI+PC9yZWN0PgogICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSI5ODEiIHk9IjQyMiIgd2lkdGg9IjE5NiIgaGVpZ2h0PSIxOTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgIDx0ZXh0IGlkPSI1IiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjgwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSI2NTYiIHk9IjU0OCI+NTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IjUiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iODAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEwNTUiIHk9IjU0NyI+NTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iNTgyIiB5PSI0MjIiIHdpZHRoPSIxOTYiIGhlaWdodD0iMTk2IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoODg1LjQwMTA4NSwgMzc0LjQwMTA4NSkgcm90YXRlKC0zMTUuMDAwMDAwKSB0cmFuc2xhdGUoLTg4NS40MDEwODUsIC0zNzQuNDAxMDg1KSAiIHBvaW50cz0iNzc3Ljc1NTY1NSAzNTQuNjkxOTQ2IDk1My4wNDY1MTUgMzU0LjQwMTA4NSA5NTMuMDQ2NTE1IDMzNC40MDEwODUgOTkzLjA0NjUxNSAzNzMuODk4ODUyIDk1My4wNDY1MTUgNDE0LjQwMTA4NSA5NTMuMDQ2NTE1IDM5NC40MDEwODUgNzc3Ljc1NTY1NSAzOTQuNjkxOTQ2Ij48L3BvbHlnb24+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSg4NzguNDAxMDg1LCAzNzQuNDAxMDg1KSByb3RhdGUoLTIyNS4wMDAwMDApIHRyYW5zbGF0ZSgtODc4LjQwMTA4NSwgLTM3NC40MDEwODUpICIgcG9pbnRzPSI3NzAuNzU1NjU1IDM1NC42OTE5NDYgOTQ2LjA0NjUxNSAzNTQuNDAxMDg1IDk0Ni4wNDY1MTUgMzM0LjQwMTA4NSA5ODYuMDQ2NTE1IDM3My44OTg4NTIgOTQ2LjA0NjUxNSA0MTQuNDAxMDg1IDk0Ni4wNDY1MTUgMzk0LjQwMTA4NSA3NzAuNzU1NjU1IDM5NC42OTE5NDYiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZS0xIiBzdHJva2U9IiMwMDAwMDAiIHN0cm9rZS13aWR0aD0iNCIgeD0iOTgxIiB5PSIxMjIiIHdpZHRoPSIxOTYiIGhlaWdodD0iMTk2IiByeD0iOCI+PC9yZWN0PgogICAgICAgICAgICA8dGV4dCBpZD0iMyIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI4MCIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNjU2IiB5PSIyNDciPjM8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSIyIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjgwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMDU1IiB5PSIyNDciPjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MiIgeT0iMTIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQiIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iOTgxLjI4MzIwMyIgeT0iNzAiPk1hY2hpbmUgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQSIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTgzLjQzMTY0MSIgeT0iNzAiPk1hY2hpbmUgQTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkFkZC1jb3VudGVycyIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNzc1LjQzMzU5NCIgeT0iMzg0Ij5BZGQgY291bnRlcnM8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMzI3LjY0NTQzMCwgMjIwLjAwMDAwMCkgc2NhbGUoLTEsIDEpIHRyYW5zbGF0ZSgtMTMyNy42NDU0MzAsIC0yMjAuMDAwMDAwKSAiIHBvaW50cz0iMTIyMCAyMDAuMjkwODYxIDEzOTUuMjkwODYgMjAwIDEzOTUuMjkwODYgMTgwIDE0MzUuMjkwODYgMjE5LjQ5Nzc2NyAxMzk1LjI5MDg2IDI2MCAxMzk1LjI5MDg2IDI0MCAxMjIwIDI0MC4yOTA4NjEiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9IkluY29taW5nLXJlcXVlc3RzIiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjM2IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMjc0LjQyMzgzIiB5PSIxODEiPkluY29taW5nIHJlcXVlc3RzPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIzMjYgMjAwLjI5MDg2MSA1MDEuMjkwODYxIDIwMCA1MDEuMjkwODYxIDE4MCA1NDEuMjkwODYxIDIxOS40OTc3NjcgNTAxLjI5MDg2MSAyNjAgNTAxLjI5MDg2MSAyNDAgMzI2IDI0MC4yOTA4NjEiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9IkluY29taW5nLXJlcXVlc3RzIiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjM2IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxOTAuNDIzODI4IiB5PSIxODEiPkluY29taW5nIHJlcXVlc3RzPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 26: Simple counters: first round of requests and reconciliation

So far so good, but things will start to fall apart shortly. Suppose `A` serves a single visitor, which means we’ve seen six visitors in total. The machines attempt to reconcile state again using addition leading to the answer shown in Figure 27.

![Figure 27: Simple counters: second round of requests and (incorrect) reconciliation](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjY2MHB4IiB2aWV3Qm94PSIwIDAgMTc2MSA2NjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5zaW1wbGUtY291bnRlcjU8L3RpdGxlPgogICAgPGRlc2M+Q3JlYXRlZCB3aXRoIFNrZXRjaC48L2Rlc2M+CiAgICA8ZGVmcz48L2RlZnM+CiAgICA8ZyBpZD0iUGFnZS0xIiBzdHJva2U9Im5vbmUiIHN0cm9rZS13aWR0aD0iMSIgZmlsbD0ibm9uZSIgZmlsbC1ydWxlPSJldmVub2RkIj4KICAgICAgICA8ZyBpZD0ic2ltcGxlLWNvdW50ZXI1Ij4KICAgICAgICAgICAgPHJlY3QgaWQ9IkJhY2tncm91bmQiIGZpbGw9IiNGRkZGRkYiIHg9IjAiIHk9IjAiIHdpZHRoPSIxNzYxIiBoZWlnaHQ9IjY2MCI+PC9yZWN0PgogICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSI5ODEiIHk9IjQyMiIgd2lkdGg9IjE5NiIgaGVpZ2h0PSIxOTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgIDx0ZXh0IGlkPSIxMSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI4MCIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNjMyIiB5PSI1NDgiPjExPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iMTEiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iODAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEwMzEiIHk9IjU0NyI+MTE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MiIgeT0iNDIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDg4NS40MDEwODUsIDM3NC40MDEwODUpIHJvdGF0ZSgtMzE1LjAwMDAwMCkgdHJhbnNsYXRlKC04ODUuNDAxMDg1LCAtMzc0LjQwMTA4NSkgIiBwb2ludHM9Ijc3Ny43NTU2NTUgMzU0LjY5MTk0NiA5NTMuMDQ2NTE1IDM1NC40MDEwODUgOTUzLjA0NjUxNSAzMzQuNDAxMDg1IDk5My4wNDY1MTUgMzczLjg5ODg1MiA5NTMuMDQ2NTE1IDQxNC40MDEwODUgOTUzLjA0NjUxNSAzOTQuNDAxMDg1IDc3Ny43NTU2NTUgMzk0LjY5MTk0NiI+PC9wb2x5Z29uPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoODc4LjQwMTA4NSwgMzc0LjQwMTA4NSkgcm90YXRlKC0yMjUuMDAwMDAwKSB0cmFuc2xhdGUoLTg3OC40MDEwODUsIC0zNzQuNDAxMDg1KSAiIHBvaW50cz0iNzcwLjc1NTY1NSAzNTQuNjkxOTQ2IDk0Ni4wNDY1MTUgMzU0LjQwMTA4NSA5NDYuMDQ2NTE1IDMzNC40MDEwODUgOTg2LjA0NjUxNSAzNzMuODk4ODUyIDk0Ni4wNDY1MTUgNDE0LjQwMTA4NSA5NDYuMDQ2NTE1IDM5NC40MDEwODUgNzcwLjc1NTY1NSAzOTQuNjkxOTQ2Ij48L3BvbHlnb24+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9Ijk4MSIgeT0iMTIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9IjYiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iODAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjY1NiIgeT0iMjQ3Ij42PC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iNSIgZm9udC1mYW1pbHk9IkZpcmFNb25vLVJlZ3VsYXIsIEZpcmEgTW9ubyIgZm9udC1zaXplPSI4MCIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTA1NSIgeT0iMjQ3Ij41PC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8cmVjdCBpZD0iUmVjdGFuZ2xlLTEiIHN0cm9rZT0iIzAwMDAwMCIgc3Ryb2tlLXdpZHRoPSI0IiB4PSI1ODIiIHk9IjEyMiIgd2lkdGg9IjE5NiIgaGVpZ2h0PSIxOTYiIHJ4PSI4Ij48L3JlY3Q+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJNYWNoaW5lLUIiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijk4MS4yODMyMDMiIHk9IjcwIj5NYWNoaW5lIEI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJNYWNoaW5lLUEiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjU4My40MzE2NDEiIHk9IjcwIj5NYWNoaW5lIEE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBZGQtY291bnRlcnMiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iMzYiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijc3NS40MzM1OTQiIHk9IjM4MiI+QWRkIGNvdW50ZXJzPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8dGV4dCBpZD0iSW5jb3JyZWN0LXJlc3VsdCEiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iMzYiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEzMTguOTU5OTYiIHk9IjUyOSI+SW5jb3JyZWN0IHJlc3VsdCE8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxnIGlkPSJHcm91cCIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTI3Mi42Nzk0NTUsIDUxOS42Nzk0NTUpIHJvdGF0ZSgtMzE1LjAwMDAwMCkgdHJhbnNsYXRlKC0xMjcyLjY3OTQ1NSwgLTUxOS42Nzk0NTUpIHRyYW5zbGF0ZSgxMjM1LjY3OTQ1NSwgNDgyLjE3OTQ1NSkiIGZpbGw9IiNGRjAwMDAiPgogICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZSIgeD0iMCIgeT0iMjYuNTQ3NzI3MiIgd2lkdGg9IjczLjc0MzY4NjciIGhlaWdodD0iMjAuNjQ4MjMyMyI+PC9yZWN0PgogICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMzYuODcxODQzLCAzNy4yNDA1NjIpIHJvdGF0ZSgtOTAuMDAwMDAwKSB0cmFuc2xhdGUoLTM2Ljg3MTg0MywgLTM3LjI0MDU2MikgIiB4PSIwIiB5PSIyOC4wMjI2MDA5IiB3aWR0aD0iNzMuNzQzNjg2NyIgaGVpZ2h0PSIxOC40MzU5MjE3Ij48L3JlY3Q+CiAgICAgICAgICAgIDwvZz4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHBvaW50cz0iMzI2IDIwMS4yOTA4NjEgNTAxLjI5MDg2MSAyMDEgNTAxLjI5MDg2MSAxODEgNTQxLjI5MDg2MSAyMjAuNDk3NzY3IDUwMS4yOTA4NjEgMjYxIDUwMS4yOTA4NjEgMjQxIDMyNiAyNDEuMjkwODYxIj48L3BvbHlnb24+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJJbmNvbWluZy1yZXF1ZXN0IiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjM2IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIyMTEuNDIzODI4IiB5PSIxODIiPkluY29taW5nIHJlcXVlc3Q8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 27: Simple counters: second round of requests and (incorrect) reconciliation

This is clearly wrong! The problem is that simple counters don’t give us enough information about the history of interactions between the machines. Fortunately we don’t need to store the *complete* history to get the correct answer—just a summary of it. Let’s look at how the GCounter solves this problem.

### 11.2.2 GCounters

The first clever idea in the GCounter is to have each machine storing a *separate* counter for every machine it knows about (including itself). In the previous example we had two machines, `A` and `B`. In this situation both machines would store a counter for `A` and a counter for `B` as shown in Figure 28.

![Figure 28: GCounter: initial state](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjM2MHB4IiB2aWV3Qm94PSIwIDAgMTc2MSAzNjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5nLWNvdW50ZXIxPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+PC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImctY291bnRlcjEiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3NjEiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJNYWNoaW5lLUIiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iNDIiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9Ijk4MS4yODMyMDMiIHk9IjY0Ij5NYWNoaW5lIEI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9Ijk4MSIgeT0iMTIxIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQSIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTgzLjQzMTY0MSIgeT0iNjQiPk1hY2hpbmUgQTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9IkE6MC1COjAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iMjA1Ij5BOjA8L3RzcGFuPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iMjc3Ij5COjA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBOjAtQjowIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjYwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMDI1IiB5PSIyMDYiPkE6MDwvdHNwYW4+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTAyNSIgeT0iMjc4Ij5COjA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MiIgeT0iMTIxIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICA8L2c+CiAgICA8L2c+Cjwvc3ZnPg==)

Figure 28: GCounter: initial state

The rule with GCounters is that a given machine is only allowed to increment its own counter. If `A` serves three visitors and `B` serves two visitors the counters look as shown in Figure 29.

![Figure 29: GCounter: first round of web requests](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjM2MHB4IiB2aWV3Qm94PSIwIDAgMTc2MSAzNjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5nLWNvdW50ZXIyPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+PC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImctY291bnRlcjIiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3NjEiIGhlaWdodD0iMzYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9Ijk4MCIgeT0iMTIzIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9IkE6My1COjAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNSIgeT0iMjA1Ij5BOjM8L3RzcGFuPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNSIgeT0iMjc3Ij5COjA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBOjAtQjoyIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjYwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMDI0IiB5PSIyMDUiPkE6MDwvdHNwYW4+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTAyNCIgeT0iMjc3Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MSIgeT0iMTIzIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQiIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iOTgwLjI4MzIwMyIgeT0iNzEiPk1hY2hpbmUgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQSIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTgyLjQzMTY0MSIgeT0iNzEiPk1hY2hpbmUgQTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEzMjcuNjQ1NDMwLCAyMjEuMDAwMDAwKSBzY2FsZSgtMSwgMSkgdHJhbnNsYXRlKC0xMzI3LjY0NTQzMCwgLTIyMS4wMDAwMDApICIgcG9pbnRzPSIxMjIwIDIwMS4yOTA4NjEgMTM5NS4yOTA4NiAyMDEgMTM5NS4yOTA4NiAxODEgMTQzNS4yOTA4NiAyMjAuNDk3NzY3IDEzOTUuMjkwODYgMjYxIDEzOTUuMjkwODYgMjQxIDEyMjAgMjQxLjI5MDg2MSI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iSW5jb21pbmctcmVxdWVzdHMiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iMzYiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEyNzQuNDIzODMiIHk9IjE4MiI+SW5jb21pbmcgcmVxdWVzdHM8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjMyNiAyMDEuMjkwODYxIDUwMS4yOTA4NjEgMjAxIDUwMS4yOTA4NjEgMTgxIDU0MS4yOTA4NjEgMjIwLjQ5Nzc2NyA1MDEuMjkwODYxIDI2MSA1MDEuMjkwODYxIDI0MSAzMjYgMjQxLjI5MDg2MSI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iSW5jb21pbmctcmVxdWVzdHMiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iMzYiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjE5MC40MjM4MjgiIHk9IjE4MiI+SW5jb21pbmcgcmVxdWVzdHM8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgPC9nPgogICAgPC9nPgo8L3N2Zz4=)

Figure 29: GCounter: first round of web requests

When two machines reconcile their counters the rule is to take the largest value stored for each machine. In our example, the result of the first merge will be as shown in Figure 30.

![Figure 30: GCounter: first reconciliation](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjY2MHB4IiB2aWV3Qm94PSIwIDAgMTc2MSA2NjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5nLWNvdW50ZXIzPC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+PC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImctY291bnRlcjMiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3NjEiIGhlaWdodD0iNjYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9Ijk4MSIgeT0iNDIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9IkE6My1COjIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iNTA0Ij5BOjM8L3RzcGFuPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iNTc2Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBOjMtQjoyIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjYwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMDI1IiB5PSI1MDMiPkE6MzwvdHNwYW4+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTAyNSIgeT0iNTc1Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MiIgeT0iNDIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDg4NS40MDEwODUsIDM3NC40MDEwODUpIHJvdGF0ZSgtMzE1LjAwMDAwMCkgdHJhbnNsYXRlKC04ODUuNDAxMDg1LCAtMzc0LjQwMTA4NSkgIiBwb2ludHM9Ijc3Ny43NTU2NTUgMzU0LjY5MTk0NiA5NTMuMDQ2NTE1IDM1NC40MDEwODUgOTUzLjA0NjUxNSAzMzQuNDAxMDg1IDk5My4wNDY1MTUgMzczLjg5ODg1MiA5NTMuMDQ2NTE1IDQxNC40MDEwODUgOTUzLjA0NjUxNSAzOTQuNDAxMDg1IDc3Ny43NTU2NTUgMzk0LjY5MTk0NiI+PC9wb2x5Z29uPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoODc4LjQwMTA4NSwgMzc0LjQwMTA4NSkgcm90YXRlKC0yMjUuMDAwMDAwKSB0cmFuc2xhdGUoLTg3OC40MDEwODUsIC0zNzQuNDAxMDg1KSAiIHBvaW50cz0iNzcwLjc1NTY1NSAzNTQuNjkxOTQ2IDk0Ni4wNDY1MTUgMzU0LjQwMTA4NSA5NDYuMDQ2NTE1IDMzNC40MDEwODUgOTg2LjA0NjUxNSAzNzMuODk4ODUyIDk0Ni4wNDY1MTUgNDE0LjQwMTA4NSA5NDYuMDQ2NTE1IDM5NC40MDEwODUgNzcwLjc1NTY1NSAzOTQuNjkxOTQ2Ij48L3BvbHlnb24+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9Ijk4MSIgeT0iMTIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9IkE6My1COjAiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iMjAzIj5BOjM8L3RzcGFuPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iMjc1Ij5COjA8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBOjAtQjoyIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjYwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMDI1IiB5PSIyMDMiPkE6MDwvdHNwYW4+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTAyNSIgeT0iMjc1Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MiIgeT0iMTIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQiIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iOTgxLjI4MzIwMyIgeT0iNzAiPk1hY2hpbmUgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQSIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTgzLjQzMTY0MSIgeT0iNzAiPk1hY2hpbmUgQTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1lcmdlLC10YWtlLW1heCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNzQ3LjQ0OTIxOSIgeT0iMzg0Ij5NZXJnZSwgdGFrZSBtYXg8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMzI4LjY0NTQzMCwgMjIwLjAwMDAwMCkgc2NhbGUoLTEsIDEpIHRyYW5zbGF0ZSgtMTMyOC42NDU0MzAsIC0yMjAuMDAwMDAwKSAiIHBvaW50cz0iMTIyMSAyMDAuMjkwODYxIDEzOTYuMjkwODYgMjAwIDEzOTYuMjkwODYgMTgwIDE0MzYuMjkwODYgMjE5LjQ5Nzc2NyAxMzk2LjI5MDg2IDI2MCAxMzk2LjI5MDg2IDI0MCAxMjIxIDI0MC4yOTA4NjEiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9IkluY29taW5nLXJlcXVlc3RzIiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjM2IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMjc1LjQyMzgzIiB5PSIxODEiPkluY29taW5nIHJlcXVlc3RzPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgcG9pbnRzPSIzMjcgMjAwLjI5MDg2MSA1MDIuMjkwODYxIDIwMCA1MDIuMjkwODYxIDE4MCA1NDIuMjkwODYxIDIxOS40OTc3NjcgNTAyLjI5MDg2MSAyNjAgNTAyLjI5MDg2MSAyNDAgMzI3IDI0MC4yOTA4NjEiPjwvcG9seWdvbj4KICAgICAgICAgICAgPHRleHQgaWQ9IkluY29taW5nLXJlcXVlc3RzIiBmb250LWZhbWlseT0iSGVsdmV0aWNhIiBmb250LXNpemU9IjM2IiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxOTEuNDIzODI4IiB5PSIxODEiPkluY29taW5nIHJlcXVlc3RzPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 30: GCounter: first reconciliation

Subsequent incoming web requests are handled using the increment-own-counter rule and subsequent merges are handled using the take-maximum-value rule, producing the same correct values for each machine as shown in Figure 31.

![Figure 31: GCounter: second reconciliation](data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz4KPHN2ZyB3aWR0aD0iMTc2MXB4IiBoZWlnaHQ9IjY2MHB4IiB2aWV3Qm94PSIwIDAgMTc2MSA2NjAiIHZlcnNpb249IjEuMSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIiB4bWxuczp4bGluaz0iaHR0cDovL3d3dy53My5vcmcvMTk5OS94bGluayI+CiAgICA8IS0tIEdlbmVyYXRvcjogU2tldGNoIDQzLjIgKDM5MDY5KSAtIGh0dHA6Ly93d3cuYm9oZW1pYW5jb2RpbmcuY29tL3NrZXRjaCAtLT4KICAgIDx0aXRsZT5nLWNvdW50ZXI1PC90aXRsZT4KICAgIDxkZXNjPkNyZWF0ZWQgd2l0aCBTa2V0Y2guPC9kZXNjPgogICAgPGRlZnM+PC9kZWZzPgogICAgPGcgaWQ9IlBhZ2UtMSIgc3Ryb2tlPSJub25lIiBzdHJva2Utd2lkdGg9IjEiIGZpbGw9Im5vbmUiIGZpbGwtcnVsZT0iZXZlbm9kZCI+CiAgICAgICAgPGcgaWQ9ImctY291bnRlcjUiPgogICAgICAgICAgICA8cmVjdCBpZD0iQmFja2dyb3VuZCIgZmlsbD0iI0ZGRkZGRiIgeD0iMCIgeT0iMCIgd2lkdGg9IjE3NjEiIGhlaWdodD0iNjYwIj48L3JlY3Q+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9Ijk4MSIgeT0iNDIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9IkE6NC1COjIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iNTA3Ij5BOjQ8L3RzcGFuPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iNTc5Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBOjQtQjoyIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjYwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMDI1IiB5PSI1MDYiPkE6NDwvdHNwYW4+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTAyNSIgeT0iNTc4Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MiIgeT0iNDIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHBvbHlnb24gaWQ9IlBhdGgtMS1Db3B5LTIiIGZpbGw9IiNGNkE2MjMiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDg4NS40MDEwODUsIDM3NC40MDEwODUpIHJvdGF0ZSgtMzE1LjAwMDAwMCkgdHJhbnNsYXRlKC04ODUuNDAxMDg1LCAtMzc0LjQwMTA4NSkgIiBwb2ludHM9Ijc3Ny43NTU2NTUgMzU0LjY5MTk0NiA5NTMuMDQ2NTE1IDM1NC40MDEwODUgOTUzLjA0NjUxNSAzMzQuNDAxMDg1IDk5My4wNDY1MTUgMzczLjg5ODg1MiA5NTMuMDQ2NTE1IDQxNC40MDEwODUgOTUzLjA0NjUxNSAzOTQuNDAxMDg1IDc3Ny43NTU2NTUgMzk0LjY5MTk0NiI+PC9wb2x5Z29uPgogICAgICAgICAgICA8cG9seWdvbiBpZD0iUGF0aC0xLUNvcHktMiIgZmlsbD0iI0Y2QTYyMyIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoODc4LjQwMTA4NSwgMzc0LjQwMTA4NSkgcm90YXRlKC0yMjUuMDAwMDAwKSB0cmFuc2xhdGUoLTg3OC40MDEwODUsIC0zNzQuNDAxMDg1KSAiIHBvaW50cz0iNzcwLjc1NTY1NSAzNTQuNjkxOTQ2IDk0Ni4wNDY1MTUgMzU0LjQwMTA4NSA5NDYuMDQ2NTE1IDMzNC40MDEwODUgOTg2LjA0NjUxNSAzNzMuODk4ODUyIDk0Ni4wNDY1MTUgNDE0LjQwMTA4NSA5NDYuMDQ2NTE1IDM5NC40MDEwODUgNzcwLjc1NTY1NSAzOTQuNjkxOTQ2Ij48L3BvbHlnb24+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9Ijk4MSIgeT0iMTIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9IkE6NC1COjIiIGZvbnQtZmFtaWx5PSJGaXJhTW9uby1SZWd1bGFyLCBGaXJhIE1vbm8iIGZvbnQtc2l6ZT0iNjAiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iMjA2Ij5BOjQ8L3RzcGFuPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjYyNiIgeT0iMjc4Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJBOjMtQjoyIiBmb250LWZhbWlseT0iRmlyYU1vbm8tUmVndWxhciwgRmlyYSBNb25vIiBmb250LXNpemU9IjYwIiBmb250LXdlaWdodD0ibm9ybWFsIiBmaWxsPSIjMDAwMDAwIj4KICAgICAgICAgICAgICAgIDx0c3BhbiB4PSIxMDI1IiB5PSIyMDYiPkE6MzwvdHNwYW4+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMTAyNSIgeT0iMjc4Ij5COjI8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUtMSIgc3Ryb2tlPSIjMDAwMDAwIiBzdHJva2Utd2lkdGg9IjQiIHg9IjU4MiIgeT0iMTIyIiB3aWR0aD0iMTk2IiBoZWlnaHQ9IjE5NiIgcng9IjgiPjwvcmVjdD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQiIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iOTgxLjI4MzIwMyIgeT0iNzAiPk1hY2hpbmUgQjwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1hY2hpbmUtQSIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSI0MiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNTgzLjQzMTY0MSIgeT0iNzAiPk1hY2hpbmUgQTwvdHNwYW4+CiAgICAgICAgICAgIDwvdGV4dD4KICAgICAgICAgICAgPHRleHQgaWQ9Ik1lcmdlLC10YWtlLW1heCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iNzQ3LjQ0OTIxOSIgeT0iMzgyIj5NZXJnZSwgdGFrZSBtYXg8L3RzcGFuPgogICAgICAgICAgICA8L3RleHQ+CiAgICAgICAgICAgIDx0ZXh0IGlkPSJDb3JyZWN0LXJlc3VsdCEiIGZvbnQtZmFtaWx5PSJIZWx2ZXRpY2EiIGZvbnQtc2l6ZT0iMzYiIGZvbnQtd2VpZ2h0PSJub3JtYWwiIGZpbGw9IiMwMDAwMDAiPgogICAgICAgICAgICAgICAgPHRzcGFuIHg9IjEzMjkuOTcyNjYiIHk9IjUyOSI+Q29ycmVjdCByZXN1bHQhPC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgICAgICA8ZyBpZD0iR3JvdXAiIHRyYW5zZm9ybT0idHJhbnNsYXRlKDEyNzQuNDQ3MjIyLCA1MTIuOTYxOTQxKSByb3RhdGUoLTMxNS4wMDAwMDApIHRyYW5zbGF0ZSgtMTI3NC40NDcyMjIsIC01MTIuOTYxOTQxKSB0cmFuc2xhdGUoMTI1NS45NDcyMjIsIDQ3NS40NjE5NDEpIiBmaWxsPSIjNDE3NTA1Ij4KICAgICAgICAgICAgICAgIDxyZWN0IGlkPSJSZWN0YW5nbGUiIHg9Ii0yLjI3MzczNjc1ZS0xMyIgeT0iNTMuNzYwOTMwNyIgd2lkdGg9IjM2LjExNjI2OTciIGhlaWdodD0iMjAuNjQ4MjMyMyI+PC9yZWN0PgogICAgICAgICAgICAgICAgPHJlY3QgaWQ9IlJlY3RhbmdsZSIgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMjcuNTI4Njk4LCAzNy41ODM3MDgpIHJvdGF0ZSgtOTAuMDAwMDAwKSB0cmFuc2xhdGUoLTI3LjUyODY5OCwgLTM3LjU4MzcwOCkgIiB4PSItOS4zNDMxNDU3NSIgeT0iMjguMzY1NzQ2NyIgd2lkdGg9IjczLjc0MzY4NjciIGhlaWdodD0iMTguNDM1OTIxNyI+PC9yZWN0PgogICAgICAgICAgICA8L2c+CiAgICAgICAgICAgIDxwb2x5Z29uIGlkPSJQYXRoLTEtQ29weS0yIiBmaWxsPSIjRjZBNjIzIiBwb2ludHM9IjMyNiAyMDAuMjkwODYxIDUwMS4yOTA4NjEgMjAwIDUwMS4yOTA4NjEgMTgwIDU0MS4yOTA4NjEgMjE5LjQ5Nzc2NyA1MDEuMjkwODYxIDI2MCA1MDEuMjkwODYxIDI0MCAzMjYgMjQwLjI5MDg2MSI+PC9wb2x5Z29uPgogICAgICAgICAgICA8dGV4dCBpZD0iSW5jb21pbmctcmVxdWVzdCIgZm9udC1mYW1pbHk9IkhlbHZldGljYSIgZm9udC1zaXplPSIzNiIgZm9udC13ZWlnaHQ9Im5vcm1hbCIgZmlsbD0iIzAwMDAwMCI+CiAgICAgICAgICAgICAgICA8dHNwYW4geD0iMjExLjQyMzgyOCIgeT0iMTgxIj5JbmNvbWluZyByZXF1ZXN0PC90c3Bhbj4KICAgICAgICAgICAgPC90ZXh0PgogICAgICAgIDwvZz4KICAgIDwvZz4KPC9zdmc+)

Figure 31: GCounter: second reconciliation

GCounters allow each machine to keep an accurate account of the state of the whole system without storing the complete history of interactions. If a machine wants to calculate the total traffic for the whole web site, it sums up all the per-machine counters. The result is accurate or near-accurate depending on how recently we performed a reconciliation. Eventually, regardless of network outages, the system will always converge on a consistent state.

### 11.2.3 Exercise: GCounter Implementation

We can implement a GCounter with the following interface, where we represent machine IDs as `Strings`.

```scala
final case class GCounter(counters: Map[String, Int]) {
  def increment(machine: String, amount: Int) =
    ???

  def merge(that: GCounter): GCounter =
    ???

  def total: Int =
    ???
}
```

Finish the implementation!

Hopefully the description above was clear enough that you can get to an implementation like the one below.

```scala
final case class GCounter(counters: Map[String, Int]) {
  def increment(machine: String, amount: Int) = {
    val value = amount + counters.getOrElse(machine, 0)
    GCounter(counters + (machine -> value))
  }

  def merge(that: GCounter): GCounter =
    GCounter(that.counters ++ this.counters.map {
      case (k, v) =>
        k -> (v max that.counters.getOrElse(k, 0))
    })

  def total: Int =
    counters.values.sum
}
```

## 11.3 Generalisation

We’ve now created a distributed, eventually consistent, increment-only counter. This is a useful achievement but we don’t want to stop here. In this section we will attempt to abstract the operations in the GCounter so it will work with more data types than just natural numbers.

The GCounter uses the following operations on natural numbers:

- addition (in `increment` and `total`);
- maximum (in `merge`);
- and the identity element 0 (in `increment` and `merge`).

You can probably guess that there’s a monoid in here somewhere, but let’s look in more detail at the properties we’re relying on.

As a refresher, in Chapter 2 we saw that monoids must satisfy two laws. The binary operation `+` must be associative:

`(a + b) + c == a + (b + c)`

and the empty element must be an identity:

`0 + a == a + 0 == a`

We need an identity in `increment` to initialise the counter. We also rely on associativity to ensure the specific sequence of `merges` gives the correct value.

In `total` we implicitly rely on associativity and commutativity to ensure we get the correct value no matter what arbitrary order we choose to sum the per-machine counters. We also implicitly assume an identity, which allows us to skip machines for which we do not store a counter.

The properties of `merge` are a bit more interesting. We rely on commutativity to ensure that machine `A` merging with machine `B` yields the same result as machine `B` merging with machine `A`. We need associativity to ensure we obtain the correct result when three or more machines are merging data. We need an identity element to initialise empty counters. Finally, we need an additional property, called *idempotency*, to ensure that if two machines hold the same data in a per-machine counter, merging data will not lead to an incorrect result. Idempotent operations are ones that return the same result again and again if they are executed multiple times. Formally, a binary operation `max` is idempotent if the following relationship holds:

```
a max a = a
```

Written more compactly, we have:

| `increment` | Y | N | Y | N |
| --- | --- | --- | --- | --- |
| `merge` | Y | Y | Y | Y |
| `total` | Y | Y | Y | N |

From this we can see that

- `increment` requires a monoid;
- `total` requires a commutative monoid; and
- `merge` required an idempotent commutative monoid, also called a *bounded semilattice*.

Since `increment` and `get` both use the same binary operation (addition) it’s usual to require the same commutative monoid for both.

This investigation demonstrates the powers of thinking about properties or laws of abstractions. Now we have identified these properties we can substitute the natural numbers used in our GCounter with any data type with operations satisfying these properties. A simple example is a set, with the binary operation being union and the identity element the empty set. With this simple substitution of `Int` for `Set[A]` we can create a GSet type.

### 11.3.1 Implementation

Let’s implement this generalisation in code. Remember `increment` and `total` require a commutative monoid and `merge` requires a bounded semilattice (or idempotent commutative monoid).

Cats provides a type class for both `Monoid` and `CommutativeMonoid`, but doesn’t provide one for bounded semilattice [^14]. That’s why we’re going to implement our own `BoundedSemiLattice` type class.

```scala
import cats.kernel.CommutativeMonoid

trait BoundedSemiLattice[A] extends CommutativeMonoid[A] {
  def combine(a1: A, a2: A): A
  def empty: A
}
```

In the implementation above, `BoundedSemiLattice[A]` extends `CommutativeMonoid[A]` because a bounded semilattice is a commutative monoid (a commutative idempotent one, to be exact).

### 11.3.2 Exercise: BoundedSemiLattice Instances

Implement `BoundedSemiLattice` type class instances for `Ints` and for `Sets`. The instance for `Int` will technically only hold for non-negative numbers, but you don’t need to model non-negativity explicitly in the types.

It’s common to place the instances in the companion object of `BoundedSemiLattice` so they are in the implicit scope without importing them.

Implementing the instance for `Set` provides good practice with implicit methods.

```scala
trait BoundedSemiLattice[A] extends CommutativeMonoid[A] {
  def combine(a1: A, a2: A): A
  def empty: A
}

object BoundedSemiLattice {
  implicit val intInstance: BoundedSemiLattice[Int] =
    new BoundedSemiLattice[Int] {
      def combine(a1: Int, a2: Int): Int =
        a1 max a2

      val empty: Int =
        0
    }

  implicit def setInstance[A]: BoundedSemiLattice[Set[A]] =
    new BoundedSemiLattice[Set[A]]{
      def combine(a1: Set[A], a2: Set[A]): Set[A] =
        a1 union a2

      val empty: Set[A] =
        Set.empty[A]
    }
}
```

### 11.3.3 Exercise: Generic GCounter

Using `CommutativeMonoid` and `BoundedSemiLattice`, generalise `GCounter`.

When you implement this, look for opportunities to use methods and syntax on `Monoid` to simplify your implementation. This is a good example of how type class abstractions work at multiple levels in our code. We’re using monoids to design a large component—our CRDTs—but they are also useful in the small, simplifying our code and making it shorter and clearer.

Here’s a working implementation. Note the use of `|+|` in the definition of `merge`, which significantly simplifies the process of merging and maximising counters:

```scala
import cats.instances.list._   // for Monoid
import cats.instances.map._    // for Monoid
import cats.syntax.semigroup._ // for |+|
import cats.syntax.foldable._  // for combineAll

final case class GCounter[A](counters: Map[String,A]) {
  def increment(machine: String, amount: A)
        (implicit m: CommutativeMonoid[A]): GCounter[A] = {
    val value = amount |+| counters.getOrElse(machine, m.empty)
    GCounter(counters + (machine -> value))
  }

  def merge(that: GCounter[A])
        (implicit b: BoundedSemiLattice[A]): GCounter[A] =
    GCounter(this.counters |+| that.counters)

  def total(implicit m: CommutativeMonoid[A]): A =
    this.counters.values.toList.combineAll
}
```

## 11.4 Abstracting GCounter to a Type Class

We’ve created a generic GCounter that works with any value that has instances of `BoundedSemiLattice` and `CommutativeMonoid`. However we’re still tied to a particular representation of the map from machine IDs to values. There is no need to have this restriction, and indeed it can be useful to abstract away from it. There are many key-value stores that we want to work with, from a simple `Map` to a relational database.

If we define a `GCounter` type class we can abstract over different concrete implementations. This allows us to, for example, seamlessly substitute an in-memory store for a persistent store when we want to change performance and durability tradeoffs.

There are a number of ways we can implement this. One approach is to define a `GCounter` type class with dependencies on `CommutativeMonoid` and `BoundedSemiLattice`. We define this as a type class that takes a type constructor with *two* type parameters represent the key and value types of the map abstraction.

```scala
trait GCounter[F[_,_],K, V] {
  def increment(f: F[K, V])(k: K, v: V)
        (implicit m: CommutativeMonoid[V]): F[K, V]

  def merge(f1: F[K, V], f2: F[K, V])
        (implicit b: BoundedSemiLattice[V]): F[K, V]

  def total(f: F[K, V])
        (implicit m: CommutativeMonoid[V]): V
}

object GCounter {
  def apply[F[_,_], K, V]
        (implicit counter: GCounter[F, K, V]) =
    counter
}
```

Try defining an instance of this type class for `Map`. You should be able to reuse your code from the case class version of `GCounter` with some minor modifications.

Here’s the complete code for the instance. Write this definition in the companion object for `GCounter` to place it in global implicit scope:

```scala
import cats.instances.list._   // for Monoid
import cats.instances.map._    // for Monoid
import cats.syntax.semigroup._ // for |+|
import cats.syntax.foldable._  // for combineAll

implicit def mapInstance[K, V]: GCounter[Map, K, V] =
  new GCounter[Map, K, V] {
    def increment(map: Map[K, V])(key: K, value: V)
          (implicit m: CommutativeMonoid[V]): Map[K, V] = {
      val total = map.getOrElse(key, m.empty) |+| value
      map + (key -> total)
    }

    def merge(map1: Map[K, V], map2: Map[K, V])
          (implicit b: BoundedSemiLattice[V]): Map[K, V] =
      map1 |+| map2

    def total(map: Map[K, V])
        (implicit m: CommutativeMonoid[V]): V =
      map.values.toList.combineAll
  }
```

You should be able to use your instance as follows:

```scala
import cats.instances.int._ // for Monoid

val g1 = Map("a" -> 7, "b" -> 3)
val g2 = Map("a" -> 2, "b" -> 5)

val counter = GCounter[Map, String, Int]

val merged = counter.merge(g1, g2)
// merged: Map[String,Int] = Map(a -> 7, b -> 5)

val total  = counter.total(merged)
// total: Int = 12
```

The implementation strategy for the type class instance is a bit unsatisfying. Although the structure of the implementation will be the same for most instances we define, we won’t get any code reuse.

## 11.5 Abstracting a Key Value Store

One solution is to capture the idea of a key-value store within a type class, and then generate `GCounter` instances for any type that has a `KeyValueStore` instance. Here’s the code for such a type class:

```scala
trait KeyValueStore[F[_,_]] {
  def put[K, V](f: F[K, V])(k: K, v: V): F[K, V]

  def get[K, V](f: F[K, V])(k: K): Option[V]

  def getOrElse[K, V](f: F[K, V])(k: K, default: V): V =
    get(f)(k).getOrElse(default)

  def values[K, V](f: F[K, V]): List[V]
}
```

Implement your own instance for `Map`.

Here’s the code for the instance. Write the definition in the companion object for `KeyValueStore` to place it in global implicit scope:

```scala
implicit val mapInstance: KeyValueStore[Map] =
  new KeyValueStore[Map] {
    def put[K, V](f: Map[K, V])(k: K, v: V): Map[K, V] =
      f + (k -> v)

    def get[K, V](f: Map[K, V])(k: K): Option[V] =
      f.get(k)

    override def getOrElse[K, V](f: Map[K, V])
        (k: K, default: V): V =
      f.getOrElse(k, default)

    def values[K, V](f: Map[K, V]): List[V] =
      f.values.toList
  }
```

With our type class in place we can implement syntax to enhance data types for which we have instances:

```scala
implicit class KvsOps[F[_,_], K, V](f: F[K, V]) {
  def put(key: K, value: V)
        (implicit kvs: KeyValueStore[F]): F[K, V] =
    kvs.put(f)(key, value)

  def get(key: K)(implicit kvs: KeyValueStore[F]): Option[V] =
    kvs.get(f)(key)

  def getOrElse(key: K, default: V)
        (implicit kvs: KeyValueStore[F]): V =
    kvs.getOrElse(f)(key, default)

  def values(implicit kvs: KeyValueStore[F]): List[V] =
    kvs.values(f)
}
```

Now we can generate `GCounter` instances for any data type that has instances of `KeyValueStore` and `CommutativeMonoid` using an `implicit def`:

```scala
implicit def gcounterInstance[F[_,_], K, V]
    (implicit kvs: KeyValueStore[F], km: CommutativeMonoid[F[K, V]]) =
  new GCounter[F, K, V] {
    def increment(f: F[K, V])(key: K, value: V)
          (implicit m: CommutativeMonoid[V]): F[K, V] = {
      val total = f.getOrElse(key, m.empty) |+| value
      f.put(key, total)
    }

    def merge(f1: F[K, V], f2: F[K, V])
          (implicit b: BoundedSemiLattice[V]): F[K, V] =
      f1 |+| f2

    def total(f: F[K, V])(implicit m: CommutativeMonoid[V]): V =
      f.values.combineAll
  }
```

The complete code for this case study is quite long, but most of it is boilerplate setting up syntax for operations on the type class. We can cut down on this using compiler plugins such as [Simulacrum](https://github.com/mpilquist/simulacrum) and [Kind Projector](https://github.com/non/kind-projector).

## 11.6 Summary

In this case study we’ve seen how we can use type classes to model a simple CRDT, the GCounter, in Scala. Our implementation gives us a lot of flexibility and code reuse: we aren’t tied to the data type we “count”, nor to the data type that maps machine IDs to counters.

The focus in this case study has been on using the tools that Scala provides, not on exploring CRDTs. There are many other CRDTs, some of which operate in a similar manner to the GCounter, and some of which have very different implementations. A [fairly recent survey](https://hal.inria.fr/inria-00609399v2/document) gives a good overview of many of the basic CRDTs. However this is an active area of research and we encourage you to read the recent publications in the field if CRDTs and eventually consistency interest you.

[^1]: We assume you are using SBT 0.13.13 or newer.

[^2]: The word “class” doesn’t strictly mean `class` in the Scala or Java sense.

[^3]: You may occasionally see extension methods referred to as “type enrichment” or “pimping”. These are older terms that we don’t use anymore.

[^4]: If you’re interested in the finer rules of implicit resolution in Scala, start by taking a look at [this Stack Overflow post on implicit scope](https://stackoverflow.com/questions/5598085/where-does-scala-look-for-implicits) and [this blog post on implicit priority](http://eed3si9n.com/revisiting-implicits-without-import-tax)

[^5]: `implicit objects` are treated the same way.

[^6]: In some libraries and languages, notably Scalaz and Haskell, `pure` is referred to as `point` or `return` and `flatMap` is referred to as `bind` or `>>=`. This is purely a difference in terminology. We’ll use the term `flatMap` for compatibility with Cats and the Scala standard library.

[^7]: Cats provides an instance of `MonadError` for `EitherT`, allowing us to create instances using `raiseError` as well as `pure`

[^8]: It is a well known fact that Autobot neural nets are implemented in Scala. Decepticon brains are, of course, dynamically typed.

[^9]: It is also the winner of Underscore’s 2017 award for the most difficult functional programming term to work into a coherent English sentence.

[^10]: Semigroupal is referred to as “monoidal” in the paper.

[^11]: See [Rob Norris’ infographic](https://github.com/tpolecat/cats-infographic) for a the complete picture.

[^12]: Technically this is a *warning* not an error. It has been promoted to an error in our case because we’re using the `-Xfatal-warnings` flag on `scalac`

[^13]: In Hadoop there is also a shuffle phase that we will ignore here.

[^14]: A closely related library called [Spire](https://github.com/non/spire) already provides that abstractions.