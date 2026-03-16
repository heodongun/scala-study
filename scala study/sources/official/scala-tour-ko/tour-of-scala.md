Tour of Scala

## 투어를 환영합니다

이 투어에서는 스칼라에서 가장 자주 사용되는 기능을 요약하여 소개하며, 스칼라 초보자를 대상으로 합니다.

언어 전체를 다루는 튜토리얼이 아닌 간단히 둘러보기입니다. 자세히 다루고 싶다면, [책](https://docs.scala-lang.org/books.html) 을 구하거나 [다른 자료](https://docs.scala-lang.org/online-courses.html) 를 찾아보세요.

## 스칼라란?

스칼라는 일반적인 프로그래밍 패턴을 간결하고 우아하며 타입-세이프한 방식으로 표현할 수 있게 설계된 최신 멀티-패러다임 프로그래밍 언어입니다. 객체지향과 함수형 언어의 특징을 자연스럽게 통합합니다.

## 스칼라는 객체지향이다

[모든 값이 객체](https://docs.scala-lang.org/ko/tour/unified-types.html) 라는 의미에서 스칼라는 순수 객체지향 언어입니다. 객체의 타입과 행위는 [클래스](https://docs.scala-lang.org/ko/tour/classes.html) 와 [트레잇](https://docs.scala-lang.org/ko/tour/traits.html) 으로 설명됩니다. 클래스는 서브클래스를 만들거나, 다중 상속을 깔끔하게 대체하는 유연한 [믹스인 기반 컴포지션](https://docs.scala-lang.org/ko/tour/mixin-class-composition.html) 을 통해 확장 가능합니다.

## 스칼라는 함수형이다

또한, 스칼라는 [모든 함수가 값](https://docs.scala-lang.org/ko/tour/unified-types.html) 이라는 의미에서 함수형 언어입니다. 스칼라는 익명 함수를 위한 경량화된 구문을 제공하고, [고차 함수](https://docs.scala-lang.org/ko/tour/higher-order-functions.html) 를 지원하며, 함수의 [중첩](https://docs.scala-lang.org/ko/tour/nested-functions.html) 을 허용하고, [커링](https://docs.scala-lang.org/ko/tour/multiple-parameter-lists.html) 을 지원합니다. 스칼라의 [케이스 클래스](https://docs.scala-lang.org/ko/tour/case-classes.html) 와 케이스 클래스의 [패턴 매칭](https://docs.scala-lang.org/ko/tour/pattern-matching.html) 빌트인 지원을 통해 여러 함수형 프로그래밍 언어에서 사용되는 대수 타입을 만들 수 있습니다.

또한, 스칼라의 패턴 매칭 개념은 [추출자 오브젝트](https://docs.scala-lang.org/ko/tour/extractor-objects.html) 를 이용한 일반적인 확장으로 [우측 무시 시퀀스 패턴](https://docs.scala-lang.org/ko/tour/regular-expression-patterns.html) 의 도움을 받아 XML 데이터의 처리까지 자연스럽게 확장됩니다. 이런 맥락에서 [for 컴프리헨션](https://docs.scala-lang.org/ko/tour/for-comprehensions.html) 은 쿼리를 만들어 내는데 유용합니다. 이런 기능 덕분에 스칼라는 웹 서비스와 같은 애플리케이션 개발에 있어서 이상적인 선택이 될 수 있습니다.

## 스칼라는 정적 타입이다

스칼라의 표현형(expressive) 타입 시스템은 컴파일 시간에 안전하고 일관된 방식의 추상화를 사용하도록 강제합니다. 타입 시스템은 다음을 지원합니다:

- [제네릭 클래스](https://docs.scala-lang.org/ko/tour/generic-classes.html)
- [가변성 어노테이션](https://docs.scala-lang.org/ko/tour/variances.html)
- [상위 타입 경계](https://docs.scala-lang.org/ko/tour/upper-type-bounds.html) 와 [하위 타입 경계](https://docs.scala-lang.org/ko/tour/lower-type-bounds.html)
- 객체 멤버로써의 [내부 클래스](https://docs.scala-lang.org/ko/tour/inner-classes.html) 와 [추상 타입 멤버](https://docs.scala-lang.org/ko/tour/abstract-type-members.html)
- [합성 타입](https://docs.scala-lang.org/ko/tour/compound-types.html)
- [명시적으로 타입이 지정된 자기 참조](https://docs.scala-lang.org/ko/tour/self-types.html)
- [암시적 파라미터](https://docs.scala-lang.org/ko/tour/implicit-parameters.html) 와 [변환](https://docs.scala-lang.org/ko/tour/implicit-conversions.html)
- [다형 메소드](https://docs.scala-lang.org/ko/tour/polymorphic-methods.html)

[타입 추론](https://docs.scala-lang.org/ko/tour/type-inference.html) 은 사용자가 매번 불필요한 타입 정보를 코드에 언급 해야 하는 불편함을 줄여줍니다. 이러한 기능을 조합하여 사용하면, 프로그래밍 추상화를 안전하게 재사용할 수 있고, 소프트웨어를 타입-세이프하게 확장할 수 있습니다.

## 스칼라는 확장성이 높다

실제 개발 상황에선, 도메인 기반 애플리케이션의 개발에 종종 도메인별 언어 확장이 필요할 때가 있습니다. 스칼라는 라이브러리의 형태로 새로운 언어 구성을 쉽고 자연스럽게 추가할 수 있도록 고유한 언어 기능 조합을 제공합니다.

대부분의 경우 매크로와 같은 메타 프로그래밍 기능을 사용하지 않고도 이 작업을 수행 할 수 있습니다. 예를 들어,

- [Implicit classes](https://docs.scala-lang.org/overviews/core/implicit-classes.html) 에서는 기존 타입에 확장 메서드를 추가할 수 있습니다.
- [문자열 보간](https://docs.scala-lang.org/overviews/core/string-interpolation.html) 은 사용자정의 보간기를 사용하여 사용자가 직접 확장할 수 있습니다.

## 스칼라 상호운용성

스칼라는 많은 사람들이 사용하는 자바 실행 환경(JRE)과 서로 잘 호환되도록 설계되었습니다. 특히, 주류 객체지향 자바 프로그래밍 언어와의 상호작용은 가능한한 매끄럽게 작동합니다. 자바 언어의 SAMs, [람다](https://docs.scala-lang.org/ko/tour/higher-order-functions.html), [어노테이션](https://docs.scala-lang.org/ko/tour/annotations.html), [제네릭](https://docs.scala-lang.org/ko/tour/generic-classes.html) 같은 최신 특성은 스칼라에서도 동일하게 발견됩니다.

[기본 파라미터](https://docs.scala-lang.org/ko/tour/default-parameter-values.html) 와 [이름 지정 파라미터](https://docs.scala-lang.org/ko/tour/named-arguments.html) 같은 자바에 없는 기능은 적절한 자바 코드로 컴파일이 됩니다. 스칼라는 자바와 같은 컴파일 모델(분리 컴파일, 동적 클래스 로딩)을 가지고 있으며 현존하는 수 많은 높은 품질의 라이브러리들을 활용할 수 있습니다.

## 투어를 즐기세요!

자세한 내용을 보려면 Contents 메뉴의 [다음 페이지](https://docs.scala-lang.org/ko/tour/basics.html) 로 이동 하십시오.

[**next** →](https://docs.scala-lang.org/ko/tour/basics.html)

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
Please help us fix it!](https://github.com/scala/docs.scala-lang/blob/main/_ko/tour/tour-of-scala.md)