# 1. Java & Kotlin 개발자를 위한 Scala 기초

## 소개
Scala는 객체지향 프로그래밍(OOP)과 함수형 프로그래밍(FP)을 결합한 언어입니다.
- **Java와 비슷함**: 정적 타이핑, JVM 위에서 동작.
- **Kotlin과 비슷함**: 간결한 문법, 타입 추론, 불변성(Immutability) 중시.

## 1. 변수와 타입 (Variables & Types)

| 개념 | Java | Kotlin | Scala | 비고 |
| :--- | :--- | :--- | :--- | :--- |
| **가변 (Mutable)** | `int x = 10;` | `var x = 10` | `var x = 10` | Scala에서는 가급적 `var` 사용을 피하세요. |
| **불변 (Immutable)** | `final int y = 10;` | `val y = 10` | `val y = 10` | Scala에서 **권장되는** 방식입니다. |
| **타입 추론**| `var z = "Hi";` (Java 10+) | `val z = "Hi"` | `val z = "Hi"` | 강력한 타입 추론을 지원합니다. |
| **문자열 보간** | `String.format("%s", name)` | `"$name"` | `s"$name"` | `s"..."` 보간법(interpolator)을 사용합니다. |

## 2. 제어 구조 (Control Structures)

### If-Else (표현식)
Scala에서 `if`는 **표현식(Expression)**입니다. 즉, Kotlin처럼 값을 반환합니다.

```scala
// Scala
val result = if (x > 0) "Positive" else "Negative"
```

### 반복문 (Loops)
Scala는 고전적인 `for (int i=0; i<10; i++)` 스타일을 지양합니다.

```scala
// Scala - Range 사용
for (i <- 1 to 5) println(i) // 1, 2, 3, 4, 5

// 함수형 방식 (권장)
(1 to 5).foreach(println)
```

## 3. 함수 (Functions)

메서드 정의는 Kotlin과 비슷합니다 (`fun` -> `def`).

```scala
// Scala
def add(a: Int, b: Int): Int = {
  a + b
}

// 단일 표현식 (Kotlin의 `=`과 유사)
def multiply(a: Int, b: Int) = a * b
```

## 4. Kotlin과의 주요 차이점
- **타입**: Scala 코드에는 원시 타입(primitive types)이 없습니다. (컴파일 시 최적화됨). `Int`, `Double`, `Boolean` 모두 객체입니다.
- **Null 안전성**: Kotlin은 `String?` vs `String`으로 구분하지만, Scala는 철저하게 `Option[String]` (Some/None)을 사용합니다. Java 상호운용성을 위해 `null`이 존재하지만 사용을 매우 권장하지 않습니다.