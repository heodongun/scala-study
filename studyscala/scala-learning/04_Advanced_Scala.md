# 4. 고급 Scala 개념 (Advanced Scala)

## 1. Implicits (Contextual Abstractions)
*Scala 3에서 `given`/`using` 키워드로 크게 변경되었습니다.*

파라미터를 명시적으로 넘기지 않고 암묵적으로 전달할 수 있게 해줍니다.

```scala
// Scala 3 문법
def greet(name: String)(using greeting: String): Unit = {
  println(s"$greeting, $name")
}

given defaultGreeting: String = "Hello"

greet("World") // "Hello, World" 출력
```

## 2. Futures (비동기 프로그래밍)
Non-blocking 비동기 코드를 위해 사용합니다.

```scala
import scala.concurrent.Future
import scala.concurrent.ExecutionContext.Implicits.global
import scala.util.{Success, Failure}

val f = Future {
  Thread.sleep(1000)
  42
}

f.onComplete {
  case Success(value) => println(s"성공: $value")
  case Failure(e) => println(s"에러: $e")
}
```

## 3. For-Comprehensions
`flatMap`, `map`, `filter`를 위한 문법적 설탕(Syntactic Sugar)입니다.
Future, Option, List 등을 연결(Chaining)할 때 매우 유용합니다.

```scala
val userOpt = Option("Alice")
val ageOpt = Option(25)

val result = for {
  u <- userOpt
  a <- ageOpt
} yield s"$u 님은 $a 살입니다"

// result: Some("Alice 님은 25 살입니다")
```