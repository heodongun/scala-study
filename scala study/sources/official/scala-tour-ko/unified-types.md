Tour of Scala

스칼라에서는 숫자 값과 함수를 포함한 모든 값이 타입을 가지고 있습니다. 다음의 도표는 타입 계층구조를 보여줍니다.

[![스칼라 타입 계층구조](https://docs.scala-lang.org/resources/images/tour/unified-types-diagram.svg)](https://docs.scala-lang.org/resources/images/tour/unified-types-diagram.svg)

## 스칼라 타입 계층구조

[`Any`](https://www.scala-lang.org/api/2.12.1/scala/Any.html) 는 모든 타입들의 슈퍼타입이며 톱타입이라고도 합니다. `Any` 에는 `equals`, `hashCode`, `toString` 같은 특정 범용 메서드가 정의되어 있으며 직접적으로 두 개의 서브클래스: `AnyVal` 과 `AnyRef` 를 가지고 있습니다.

`AnyVal` 은 값 타입을 대표합니다. `Double`, `Float`, `Long`, `Int`, `Short`, `Byte`, `Char`, `Unit`, `Boolean` 의 미리 정의된 아홉 개의 값 타입이 있으며 이 타입들은 널 값을 가질 수 없습니다. `Unit` 은 의미 없는 정보를 갖는 값 타입입니다. `()` 와 같이 문자 그대로 선언 할 수있는 `Unit` 의 인스턴스는 오직 하나만 있습니다. 모든 함수는 무언가를 반환해야하기 때문에 때때로 `Unit` 은 유용한 반환 타입입니다.

`AnyRef` 는 참조 타입을 대표합니다. 값 타입이 아닌 모든 타입은 참조 타입으로 정의됩니다. 스칼라에서 모든 사용자정의 타입은 `AnyRef` 의 서브타입입니다. 스칼라가 자바 실행 환경에서 사용된다면 `AnyRef` 는 `java.lang.Object` 에 해당합니다.

다음 소스는 문자열 값, 정수 값, 문자 값, boolean 값과 함수 역시 모두 객체로 취급됨을 보여주는 샘플입니다:

```scala
val list: List[Any] = List(
  "a string",
  732,  // 정수 값
  'c',  // 문자 값
  true, // boolean 값
  () => "an anonymous function returning a string"
)

list.foreach(element => println(element))
```

`List[Any]` 타입의 `list` 값을 정의합니다. 이 리스트는 다양한 타입의 원소들로 초기화 되었지만 각각은 `scala.Any` 의 인스턴스이므로 리스트에 추가할 수가 있습니다.

다음은 이 프로그램의 출력 결과입니다.

```
a string
732
c
true
<function>
```

## 타입 캐스팅

값 타입은 다음과 같이 캐스팅할 수 있습니다: [![Scala Type Hierarchy](https://docs.scala-lang.org/resources/images/tour/type-casting-diagram.svg)](https://docs.scala-lang.org/resources/images/tour/type-casting-diagram.svg)

예제:

```scala
val x: Long = 987654321
val y: Float = x.toFloat  // 9.8765434E8 (이 경우 일부 자리수가 소실되었음을 주의)

val face: Char = '☺'
val number: Int = face  // 9786
```

캐스팅은 단방향이며 컴파일되지 않습니다:

```
val x: Long = 987654321
val y: Float = x.toFloat  // 9.8765434E8
val z: Long = y  // 적합하지 않음(캐스팅 불가)
```

참조 타입 또한 서브타입에 대하여 캐스트할 수 있습니다. 이것은 투어에서 나중에 다루겠습니다.

## Nothing과 Null

`Nothing` 은 모든 타입의 서브타입이며, 바텀타입이라고도 합니다. `Nothing` 은 값이 없음을 의미하는 타입니다. 일반적으로 예외 발생, 프로그램 종료 또는 무한 루프와 같은 비 종료 신호를 보내는 용도로 사용합니다 (즉, 값으로 평가되지 않는 표현식의 타입 또는 정상적으로 반환되지 않는 메소드).

`Null` 은 모든 참조 타입의 서브타입입니다(즉, AnyRef의 모든 서브타입). 예약어 `null` 로 식별되는 단일 값을 갖습니다. `Null` 은 주로 다른 JVM 언어와의 상호 운용성을 위해 제공되며 스칼라 코드에서는 거의 사용되지 않아야합니다. 우리는 투어에서 나중에 `null` 에 대한 대안을 다룰 것입니다.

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
Please help us fix it!](https://github.com/scala/docs.scala-lang/blob/main/_ko/tour/unified-types.md)