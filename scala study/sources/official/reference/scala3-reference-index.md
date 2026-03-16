Scala 3 implements many language changes and improvements over Scala 2. In this reference, we discuss design decisions and present important differences compared to Scala 2.

## Goals

The language redesign was guided by three main goals:

- Strengthen Scala's foundations. Make the full programming language compatible with the foundational work on the [DOT calculus](https://infoscience.epfl.ch/record/227176/files/soundness_oopsla16.pdf) and apply the lessons learned from that work.
- Make Scala easier and safer to use. Tame powerful constructs such as implicits to provide a gentler learning curve. Remove warts and puzzlers.
- Further improve the consistency and expressiveness of Scala's language constructs.

Corresponding to these goals, the language changes fall into seven categories: (1) Core constructs to strengthen foundations, (2) simplifications and (3) [restrictions](https://docs.scala-lang.org/scala3/reference/#restrictions), to make the language easier and safer to use, (4) [dropped constructs](https://docs.scala-lang.org/scala3/reference/#dropped-constructs) to make the language smaller and more regular, (5) [changed constructs](https://docs.scala-lang.org/scala3/reference/#changes) to remove warts, and increase consistency and usability, (6) [new constructs](https://docs.scala-lang.org/scala3/reference/#new-constructs) to fill gaps and increase expressiveness, (7) a new, principled approach to metaprogramming that replaces [Scala 2 experimental macros](https://docs.scala-lang.org/overviews/macros/overview.html).

## Essential Foundations

These new constructs directly model core features of DOT, higher-kinded types, and the [SI calculus for implicit resolution](https://infoscience.epfl.ch/record/229878/files/simplicitly_1.pdf).

- [Intersection types](https://docs.scala-lang.org/scala3/reference/new-types/intersection-types.html), replacing compound types,
- [Union types](https://docs.scala-lang.org/scala3/reference/new-types/union-types.html),
- [Type lambdas](https://docs.scala-lang.org/scala3/reference/new-types/type-lambdas.html), replacing encodings using structural types and type projection.
- [Context functions](https://docs.scala-lang.org/scala3/reference/contextual/context-functions.html), offering abstraction over given parameters.

## Simplifications

These constructs replace existing constructs with the aim of making the language safer and simpler to use, and to promote uniformity in code style.

- [Trait parameters](https://docs.scala-lang.org/scala3/reference/other-new-features/trait-parameters.html) replace [early initializers](https://docs.scala-lang.org/scala3/reference/dropped-features/early-initializers.html) with a more generally useful construct.
- [Given instances](https://docs.scala-lang.org/scala3/reference/contextual/givens.html) replace implicit objects and defs, focussing on intent over mechanism.
- [Using clauses](https://docs.scala-lang.org/scala3/reference/contextual/using-clauses.html) replace implicit parameters, avoiding their ambiguities.
- [Extension methods](https://docs.scala-lang.org/scala3/reference/contextual/extension-methods.html) replace implicit classes with a clearer and simpler mechanism.
- [Opaque type aliases](https://docs.scala-lang.org/scala3/reference/other-new-features/opaques.html) replace most uses of value classes while guaranteeing the absence of boxing.
- [Top-level definitions](https://docs.scala-lang.org/scala3/reference/other-new-features/toplevel-definitions.html) replace package objects, dropping syntactic boilerplate.
- [Export clauses](https://docs.scala-lang.org/scala3/reference/other-new-features/export.html) provide a simple and general way to express aggregation, which can replace the previous facade pattern of package objects inheriting from classes.
- [Vararg splices](https://docs.scala-lang.org/scala3/reference/changed-features/vararg-splices.html) now use the form `xs*` in function arguments and patterns instead of `xs: _*` and `xs @ _*`,
- [Universal apply methods](https://docs.scala-lang.org/scala3/reference/other-new-features/creator-applications.html) allow using simple function call syntax instead of `new` expressions. `new` expressions stay around as a fallback for the cases where creator applications cannot be used.

With the exception of [early initializers](https://docs.scala-lang.org/scala3/reference/dropped-features/early-initializers.html) and old-style vararg patterns, all superseded constructs continue to be available in Scala 3.0. The plan is to deprecate and phase them out later.

Value classes (superseded by opaque type aliases) are a special case. There are currently no deprecation plans for value classes, since we might bring them back in a more general form if they are supported natively by the JVM as is planned by [project Valhalla](https://openjdk.java.net/projects/valhalla/).

## Restrictions

These constructs are restricted to make the language safer.

- [Implicit Conversions](https://docs.scala-lang.org/scala3/reference/contextual/conversions.html): there is only one way to define implicit conversions instead of many, and potentially surprising implicit conversions require a language import.
- [Given Imports](https://docs.scala-lang.org/scala3/reference/contextual/given-imports.html): implicits now require a special form of import, to make the import clearly visible.
- [Type Projection](https://docs.scala-lang.org/scala3/reference/dropped-features/type-projection.html): only classes can be used as prefix `C` of a type projection `C#A`. Type projection on abstract types is no longer supported since it is unsound.
- [Multiversal Equality](https://docs.scala-lang.org/scala3/reference/contextual/multiversal-equality.html): implement an "opt-in" scheme to rule out nonsensical comparisons with `==` and `!=`.
- [infix](https://docs.scala-lang.org/scala3/reference/changed-features/operators.html): make method application syntax uniform across code bases.

Unrestricted implicit conversions continue to be available in Scala 3.0, but will be deprecated and removed later. Unrestricted versions of the other constructs in the list above are available only under `-source 3.0-migration`.

## Dropped Constructs

These constructs are proposed to be dropped without a new construct replacing them. The motivation for dropping these constructs is to simplify the language and its implementation.

- [DelayedInit](https://docs.scala-lang.org/scala3/reference/dropped-features/delayed-init.html),
- [Existential types](https://docs.scala-lang.org/scala3/reference/dropped-features/existential-types.html),
- [Procedure syntax](https://docs.scala-lang.org/scala3/reference/dropped-features/procedure-syntax.html),
- [Class shadowing](https://docs.scala-lang.org/scala3/reference/dropped-features/class-shadowing.html),
- [XML literals](https://docs.scala-lang.org/scala3/reference/dropped-features/xml.html),
- [Symbol literals](https://docs.scala-lang.org/scala3/reference/dropped-features/symlits.html),
- [Auto application](https://docs.scala-lang.org/scala3/reference/dropped-features/auto-apply.html),
- [Weak conformance](https://docs.scala-lang.org/scala3/reference/dropped-features/weak-conformance.html),
- Compound types (replaced by [Intersection types](https://docs.scala-lang.org/scala3/reference/new-types/intersection-types.html)),
- [Auto tupling](https://github.com/scala/scala3/pull/4311) (implemented, but not merged).

The date when these constructs are dropped varies. The current status is:

- Not implemented at all:
	- DelayedInit, existential types, weak conformance.
- Supported under `-source 3.0-migration`:
	- procedure syntax, class shadowing, symbol literals, auto application, auto tupling in a restricted form.
- Supported in 3.0, to be deprecated and phased out later:
	- [XML literals](https://docs.scala-lang.org/scala3/reference/dropped-features/xml.html), compound types.

## Changes

These constructs have undergone changes to make them more regular and useful.

- [Structural Types](https://docs.scala-lang.org/scala3/reference/changed-features/structural-types.html): They now allow pluggable implementations, which greatly increases their usefulness. Some usage patterns are restricted compared to the status quo.
- [Name-based pattern matching](https://docs.scala-lang.org/scala3/reference/changed-features/pattern-matching.html): The existing undocumented Scala 2 implementation has been codified in a slightly simplified form.
- [Automatic Eta expansion](https://docs.scala-lang.org/scala3/reference/changed-features/eta-expansion.html): Eta expansion is now performed universally also in the absence of an expected type. The postfix `_` operator is thus made redundant. It will be deprecated and dropped after Scala 3.0.
- [Implicit Resolution](https://docs.scala-lang.org/scala3/reference/changed-features/implicit-resolution.html): The implicit resolution rules have been cleaned up to make them more useful and less surprising. Implicit scope is restricted to no longer include package prefixes.

Most aspects of old-style implicit resolution are still available under `-source 3.0-migration`. The other changes in this list are applied unconditionally.

## New Constructs

These are additions to the language that make it more powerful or pleasant to use.

- [Enums](https://docs.scala-lang.org/scala3/reference/enums/enums.html) provide concise syntax for enumerations and [algebraic data types](https://docs.scala-lang.org/scala3/reference/enums/adts.html).
- [Parameter untupling](https://docs.scala-lang.org/scala3/reference/other-new-features/parameter-untupling.html) avoids having to use `case` for tupled parameter destructuring.
- [Dependent function types](https://docs.scala-lang.org/scala3/reference/new-types/dependent-function-types.html) generalize dependent methods to dependent function values and types.
- [Polymorphic function types](https://docs.scala-lang.org/scala3/reference/new-types/polymorphic-function-types.html) generalize polymorphic methods to polymorphic function values and types. *Current status*: There is a proposal and a merged prototype implementation, but the implementation has not been finalized (it is notably missing type inference support).
- [Kind polymorphism](https://docs.scala-lang.org/scala3/reference/other-new-features/kind-polymorphism.html) allows the definition of operators working equally on types and type constructors.
- [`@targetName` annotations](https://docs.scala-lang.org/scala3/reference/other-new-features/targetName.html) make it easier to interoperate with code written in other languages and give more flexibility for avoiding name clashes.

## Metaprogramming

The following constructs together aim to put metaprogramming in Scala on a new basis. So far, metaprogramming was achieved by a combination of macros and libraries such as [Shapeless](https://github.com/milessabin/shapeless) that were in turn based on some key macros. Current Scala 2 macro mechanisms are a thin veneer on top of the current Scala 2 compiler, which makes them fragile and in many cases impossible to port to Scala 3.

It's worth noting that macros were never included in the [Scala 2 language specification](https://scala-lang.org/files/archive/spec/2.13/) and were so far made available only under an `-experimental` flag. This has not prevented their widespread usage.

To enable porting most uses of macros, we are experimenting with the advanced language constructs listed below. These designs are more provisional than the rest of the proposed language constructs for Scala 3.0. There might still be some changes until the final release. Stabilizing the feature set needed for metaprogramming is our first priority.

- [Match Types](https://docs.scala-lang.org/scala3/reference/new-types/match-types.html) allow computation on types.
- [Inline](https://docs.scala-lang.org/scala3/reference/metaprogramming/inline.html) provides by itself a straightforward implementation of some simple macros and is at the same time an essential building block for the implementation of complex macros.
- [Quotes and Splices](https://docs.scala-lang.org/scala3/reference/metaprogramming/macros.html) provide a principled way to express macros and staging with a unified set of abstractions.
- [Type class derivation](https://docs.scala-lang.org/scala3/reference/contextual/derivation.html) provides an in-language implementation of the `Gen` macro in Shapeless and other foundational libraries. The new implementation is more robust, efficient and easier to use than the macro.
- [By-name context parameters](https://docs.scala-lang.org/scala3/reference/contextual/by-name-context-parameters.html) provide a more robust in-language implementation of the `Lazy` macro in [Shapeless](https://github.com/milessabin/shapeless).

## See Also

[A classification of proposed language features](https://docs.scala-lang.org/scala3/reference/features-classification.html) is an expanded version of this page that adds the status (i.e. relative importance to be a part of Scala 3, and relative urgency when to decide this) and expected migration cost of each language construct.