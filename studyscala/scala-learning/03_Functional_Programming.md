# 3. Scala의 함수형 프로그래밍 (Functional Programming)

Scala는 순수 함수형 언어입니다. 함수는 일급 시민(First-class Citizen)으로 취급됩니다.

## 1. 고차 함수 (Higher Order Functions)
함수를 파라미터로 받거나 함수를 반환하는 함수입니다.

```scala
val numbers = List(1, 2, 3, 4, 5)

// map: 변환
val doubled = numbers.map(n => n * 2)

// filter: 선택
val evens = numbers.filter(_ % 2 == 0) // _ 는 파라미터를 축약한 것
```

## 2. 패턴 매칭 (Pattern Matching)
Java의 `switch`나 Kotlin의 `when`과 비슷하지만 훨씬 강력합니다.

```scala
val x: Any = 10

x match {
  case 1 => println("일")
  case "Hello" => println("문자열")
  case i: Int if i > 5 => println(s"큰 숫자: $i") // 가드(Guard) 조건
  case _ => println("모름")
}
```

**Case Class 매칭:**
```scala
case class Dog(name: String)
case class Cat(name: String)

def speak(animal: Any): String = animal match {
  case Dog(n) => s"멍멍, $n"
  case Cat(n) => s"야옹, $n"
  case _ => "..."
}
```

## 3. "없는" 값 처리하기 (Option)
`null`을 사용하지 마세요. `Option`을 사용하세요.
- `Some(value)`: 값이 있음
- `None`: 값이 없음

```scala
def findUser(id: Int): Option[String] = {
  if (id == 1) Some("Admin") else None
}

// 처리 방법
val user = findUser(1)

// 1. map/flatMap 사용
val upperName = user.map(_.toUpperCase) // Some("ADMIN") 또는 None

// 2. 패턴 매칭 사용
user match {
  case Some(n) => println(s"찾음: $n")
  case None => println("없음")
}
```

## 4. 컬렉션 (Collections)
Scala 컬렉션은 기본적으로 불변(`scala.collection.immutable`)입니다.
- `List`: 링크드 리스트 (앞에 추가는 O(1), 뒤에 추가는 O(n)).
- `Vector`: 배열과 유사, 랜덤 액세스에 좋음.
- `Map`: 키-값 쌍.
- `Set`: 중복 없는 요소 집합.

```scala
val list = List(1, 2, 3)
val newList = 0 :: list // 앞에 추가(Prepend) -> List(0, 1, 2, 3)
// 원래의 'list'는 변경되지 않음.
```