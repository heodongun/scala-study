Tour of Scala

스칼라에서 튜플은 정해진 요소(element)를 가지는 값으로 각 요소는 고유한 타입을 가진다. 튜플은 불변적이다.

튜플은 특히 메소드로부터 여러개의 값을 리턴하는데 편리하게 사용할 수 있다.

두개의 엘리먼트를 갖는 튜플은 다음과 같이 생성할 수 있다:

```scala
val ingredient = ("Sugar" , 25)
```

위 코드는 `String` 과 `Int` 엘리먼트를 포함하는 튜플을 생성한다.

`ingredient` 의 추론된 타입은 `Tuple2[String, Int]` 의 약칭인 `(String, Int)` 이다.

튜플들을 나타내기 위해서 Scala에서는 다음과 같은 형태의 클래스들을 사용한다: `Tuple2`, `Tuple3`, …,`Tuple22`. 각 클래스는 파라미터 타입의 갯수 만큼 엘리먼트들을 가지고 있다.

## 엘리먼트 접근하기

튜플의 엘리먼트에 접근하기 위한 한가지 방법은 위치로 접근하는 것이다. 각 요소들은 `_1`, `_2`, … 와 같은 이름을 갖는다.

```scala
println(ingredient._1) // Sugar
println(ingredient._2) // 25
```

## 튜플에서의 패턴 매칭

하나의 튜플은 패턴 매칭을 사용하여 분리할 수 있다:

```scala
val (name, quantity) = ingredient
println(name) // Sugar
println(quantity) // 25
```

여기에서 `name` 의 추론된 타입은 `String` 이고 `quantity` 의 추론된 타입은 `Int` 이다.

여기 튜플을 패턴 매칭한 또 다른 예제가 있다:

```scala
val planets =
  List(("Mercury", 57.9), ("Venus", 108.2), ("Earth", 149.6),
       ("Mars", 227.9), ("Jupiter", 778.3))
planets.foreach{
  case ("Earth", distance) =>
    println(s"Our planet is $distance million kilometers from the sun")
  case _ =>
}
```

또는 `for` comprehension에서:

```scala
val numPairs = List((2, 5), (3, -7), (20, 56))
for ((a, b) <- numPairs) {
  println(a * b)
}
```

## 튜플과 케이스 클래스

때로는 튜플과 케이스 클래스 중 무엇을 사용할지 힘들 수 있다. 케이스 클래스는 이름이 있는 엘리먼트들을 갖는다. 그 엘리먼트의 이름들은 어떤 종류의 코드에서 가독성을 높일 수 있다. 위의 planet 예제에서 우리는 튜플을 사용하는 것보다 `case class Planet(name: String, distance: Double)` 로 정의 하는 것이 더 나을 수도 있다.

이한샘 옮김

### Contributors to this page:

##### Contents

- [들어가며](https://docs.scala-lang.org/ko/tour/tour-of-scala.html)
- [기초](https://docs.scala-lang.org/ko/tour/basics.html)
- [통합된 타입](https://docs.scala-lang.org/ko/tour/unified-types.html)
- [클래스](https://docs.scala-lang.org/ko/tour/classes.html)
- [기본 파라미터 값](https://docs.scala-lang.org/ko/tour/default-parameter-values.html)
- [이름을 지정한 파라미터](https://docs.scala-lang.org/ko/tour/named-arguments.html)
- [트레잇](https://docs.scala-lang.org/ko/tour/traits.html)
- [튜플](https://docs.scala-lang.org/ko/tour/tuples.html)
- [믹스인 클래스 컴포지션](https://docs.scala-lang.org/ko/tour/mixin-class-composition.html)
- [고차 함수](https://docs.scala-lang.org/ko/tour/higher-order-functions.html)
- [중첩 함수](https://docs.scala-lang.org/ko/tour/nested-functions.html)
- [커링](https://docs.scala-lang.org/ko/tour/multiple-parameter-lists.html)
- [케이스 클래스](https://docs.scala-lang.org/ko/tour/case-classes.html)
- [패턴 매칭](https://docs.scala-lang.org/ko/tour/pattern-matching.html)
- [싱글톤 객체](https://docs.scala-lang.org/ko/tour/singleton-objects.html)
- [정규 표현식 패턴](https://docs.scala-lang.org/ko/tour/regular-expression-patterns.html)
- [추출자 오브젝트](https://docs.scala-lang.org/ko/tour/extractor-objects.html)
- [For Comprehensions](https://docs.scala-lang.org/ko/tour/for-comprehensions.html)
- [제네릭 클래스](https://docs.scala-lang.org/ko/tour/generic-classes.html)
- [가변성](https://docs.scala-lang.org/ko/tour/variances.html)
- [상위 타입 경계](https://docs.scala-lang.org/ko/tour/upper-type-bounds.html)
- [하위 타입 경계](https://docs.scala-lang.org/ko/tour/lower-type-bounds.html)
- [내부 클래스](https://docs.scala-lang.org/ko/tour/inner-classes.html)
- [추상 타입](https://docs.scala-lang.org/ko/tour/abstract-type-members.html)
- [합성 타입](https://docs.scala-lang.org/ko/tour/compound-types.html)
- [명시적으로 타입이 지정된 자기 참조](https://docs.scala-lang.org/ko/tour/self-types.html)
- [암시적 파라미터](https://docs.scala-lang.org/ko/tour/implicit-parameters.html)
- [암시적 변환](https://docs.scala-lang.org/ko/tour/implicit-conversions.html)
- [다형성 메소드](https://docs.scala-lang.org/ko/tour/polymorphic-methods.html)
- [로컬 타입 추론](https://docs.scala-lang.org/ko/tour/type-inference.html)
- [연산자](https://docs.scala-lang.org/ko/tour/operators.html)
- [By-name Parameters](https://docs.scala-lang.org/ko/tour/by-name-parameters.html)
- [어노테이션](https://docs.scala-lang.org/ko/tour/annotations.html)
- [패키지와 임포트](https://docs.scala-lang.org/ko/tour/packages-and-imports.html)
- [패키지 객체](https://docs.scala-lang.org/ko/tour/package-objects.html)

---

[Problem with this page?  
Please help us fix it!](https://github.com/scala/docs.scala-lang/blob/main/_ko/tour/tuples.md)