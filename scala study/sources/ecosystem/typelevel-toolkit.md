A toolkit of **great libraries** to start building **Typelevel** apps on JVM, Node.js, and Native!

Our very own flavour of the [Scala Toolkit](https://docs.scala-lang.org/toolkit/introduction.html).

**

The toolkit does not yet support Scala Native 0.5.x series.

## Overview

Typelevel toolkit is a meta library that currently includes these libraries:

- [Cats](https://typelevel.org/cats) and [Cats Effect](https://typelevel.org/cats-effect)
- [fs2](https://fs2.io/#/) and [fs2 I/O](https://fs2.io/#/io)
- [fs2 data csv](https://fs2-data.gnieh.org/documentation/csv/) and its generic module
- [Http4s Ember client](https://http4s.org/v0.23/docs/client.html)
- [Circe](https://circe.github.io/circe/) and http4s integration
- [Decline Effect](https://ben.kirw.in/decline/effect.html)
- [Munit Cats Effect](https://github.com/typelevel/munit-cats-effect)

and it's published for Scala 2.13 and 3.3+.

To use it with [Scala CLI](https://scala-cli.virtuslab.org/) use this directive:

```
//> using toolkit typelevel:default
```

Albeit being created to be used with [Scala CLI](https://scala-cli.virtuslab.org/), typelevel-toolkit can be imported into your `build.sbt` using:

```
libraryDependencies ++= Seq(
  "org.typelevel" %% "toolkit" % "0.1.29",
  "org.typelevel" %% "toolkit-test" % "0.1.29" % Test
)

// use %%% for Scala.js and Scala Native
libraryDependencies ++= Seq(
  "org.typelevel" %%% "toolkit" % "0.1.29",
  "org.typelevel" %%% "toolkit-test" % "0.1.29" % Test
)
```

## Quick Start

Getting started with the toolkit is as simple as running a single command:

```
scala-cli --power new typelevel/toolkit.g8
```

## Example

- [Scala 3](https://typelevel.org/toolkit/#)
- [Scala 2](https://typelevel.org/toolkit/#)

```
//> using toolkit typelevel:default

import cats.effect.*

object Hello extends IOApp.Simple:
  def run = IO.println("Hello toolkit!")
```

```
//> using toolkit typelevel:default

import cats.effect._

object Hello extends IOApp.Simple {
  def run = IO.println("Hello toolkit!")
}
```

### Scala Native usage

Since the native flavour of most of the **Typelevel libraries** is, at the moment, built against Scala Native 0.4.15, when using [Scala CLI](https://scala-cli.virtuslab.org/) you have to declare the Scala native's version, i.e.

- [Scala 3](https://typelevel.org/toolkit/#)
- [Scala 2](https://typelevel.org/toolkit/#)

```
//> using toolkit typelevel:default
//> using platform native
//> using nativeVersion 0.4.15

import cats.effect.*

object Hello extends IOApp.Simple:
  def run = IO.println("Hello toolkit!")
```

```
//> using toolkit typelevel:default
//> using platform native
//> using nativeVersion 0.4.17

import cats.effect._

object Hello extends IOApp.Simple {
  def run = IO.println("Hello toolkit!")
}
```

## Native Image

When building GraalVM Native Image the `--no-fallback` option is required, otherwise native-image will try searching a static reflection configuration for [this Enumeration method](https://github.com/scala/scala/blob/v2.13.8/src/library/scala/Enumeration.scala#L190-L215=). Thus using this flag is safe only if you're not using Enumerations in your codebase, see [this comment](https://github.com/typelevel/cats-effect/issues/3051#issuecomment-1167026949) for more info.