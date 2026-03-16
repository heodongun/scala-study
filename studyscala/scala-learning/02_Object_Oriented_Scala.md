# 2. 객체지향 Scala (Object Oriented Scala)

## 1. 클래스와 객체 (Classes & Objects)

### 주 생성자 (Primary Constructor)
Scala는 클래스 정의와 생성자를 합쳐서 씁니다 (Kotlin과 유사).

```scala
// Scala
class Person(val name: String, var age: Int) {
  def greet(): Unit = println(s"안녕, 나는 $name")
}

val p = new Person("Alice", 25) // Scala 3에서는 'new' 키워드 생략 가능
```

### Case Classes (데이터 클래스)
Kotlin의 `data class`나 Java의 `Record`와 동일합니다.
- 기본적으로 불변(Immutable)입니다.
- `equals`, `hashCode`, `toString`이 자동 생성됩니다.
- 패턴 매칭을 지원합니다.

```scala
case class User(id: Long, name: String)

val u1 = User(1, "Neo")
val u2 = u1.copy(name = "Trinity")
```

## 2. 싱글톤 객체 (`object`)
Scala에는 `static` 키워드가 없습니다. 대신 `object`를 사용하여 정적 멤버를 정의합니다.

```scala
object MathUtils {
  def pi = 3.14159
}

println(MathUtils.pi)
```

**동반 객체 (Companion Object)**: 같은 파일 내에 `class`와 동일한 이름을 가진 `object`입니다. 서로의 private 멤버에 접근할 수 있습니다.

## 3. Traits (강력해진 인터페이스)
Java의 `default` 메서드가 있는 인터페이스나 Kotlin의 인터페이스와 비슷합니다.
하지만 Trait은 상태(state)를 가질 수 있고, 여러 개를 쌓을 수 있습니다(Mixins).

```scala
trait Greeter {
  def greet(name: String): Unit = println(s"Hello $name")
}

trait Logger {
  def log(msg: String): Unit = println(s"[LOG] $msg")
}

class Service extends Greeter with Logger {
  def doWork(): Unit = {
    log("작업 시작...")
    greet("User")
  }
}
```