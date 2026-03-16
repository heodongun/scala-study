Tour of Scala

스칼라는 프로그래머가 특정한 타입 어노테이션을 생략할 수 있도록 해주는 빌트인 타입 추론 기능을 갖추고 있다. 예를 들어, 스칼라에선 컴파일러가 변수의 초기화 표현식으로부터 타입을 추론할 수 있기 때문에 변수의 타입을 지정할 필요가 없을 때가 많다. 또한 메소드의 반환 타입은 본문의 타입과 일치하기 때문에 이 반환 타입 역시 컴파일러가 추론할 수 있고, 주로 생략된다.

다음 예제를 살펴보자.

```
object InferenceTest1 extends App {
  val x = 1 + 2 * 3         // x의 타입은 Int다.
  val y = x.toString()      // y의 타입은 String이다.
  def succ(x: Int) = x + 1  // 메소드 succ는 Int 값을 반환한다.
}
```

재귀 메소드의 경우는 컴파일러가 결과 타입을 추론할 수 없다. 다음 프로그램에선 이와 같은 이유로 컴파일러가 추론할 수 없다.

```
object InferenceTest2 {
  def fac(n: Int) = if (n == 0) 1 else n * fac(n - 1)
}
```

[다형성 메소드](https://docs.scala-lang.org/ko/tour/polymorphic-methods.html) 를 호출하거나 [제네릭 클래스](https://docs.scala-lang.org/ko/tour/generic-classes.html) 를 인스턴스화 할 때 반드시 타입을 지정할 의무는 없다. 스칼라 컴파일러는 컨텍스트와 실제 메소드/생성자 파라미터로부터 생략된 타입 파라미터를 추론한다.

다음 예제는 이를 나타낸 예제다.

```
case class MyPair[A, B](x: A, y: B)
object InferenceTest3 extends App {
  def id[T](x: T) = x
  val p = MyPair(1, "scala") // 타입: MyPair[Int, String]
  val q = id(1)              // 타입: Int
}
```

이 프로그램의 마지막 두 줄은 추론된 타입을 명시적으로 나타낸 다음 코드와 동일하다.

```
val x: MyPair[Int, String] = MyPair[Int, String](1, "scala")
val y: Int = id[Int](1)
```

다음 프로그램에서 나타나는 문제와 같이, 일부 상황에선 스칼라의 타입 추론 기능에 의존하는 것은 상당히 위험할 수 있다.

```
object InferenceTest4 {
  var obj = null
  obj = new Object()
}
```

이 프로그램은 변수 `obj` 의 타입 추론이 `Null` 이기 때문에 컴파일되지 않는다. 해당 타입의 유일한 값이 `null` 이기 때문에 이 변수는 다른 값을 나타낼 수 없다.

윤창석, 이한욱 옮김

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
Please help us fix it!](https://github.com/scala/docs.scala-lang/blob/main/_ko/tour/type-inference.md)