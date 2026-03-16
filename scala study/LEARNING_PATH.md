# Scala Learning Path

## 1단계: 기초 문법과 감 잡기

- `sources/official/scala-tour-ko/`
- `sources/official/reference/getting-started.md`
- `sources/official/reference/scala-for-java-programmers.md`

목표:
- 기본 문법, 함수, 클래스, 트레이트, 패턴 매칭에 익숙해지기
- REPL/CLI로 작은 예제를 직접 실행해 보기

## 2단계: Scala 3 기본기 체계화

- `sources/official/scala3-book/`
- `sources/official/reference/cheatsheets.md`
- `sources/books/essential-scala.pdf`

목표:
- Scala 3 문법과 타입 시스템 기초 정리
- 컬렉션, 함수형 사고, 에러 처리, 도메인 모델링까지 연결

## 3단계: 실전 코드 스타일과 도구

- `sources/official/reference/style-guide.md`
- `sources/official/reference/scala-toolkit-introduction.md`
- `sources/official/reference/scala3-migration-tutorial.md`

목표:
- 읽기 쉬운 Scala 코드 스타일 익히기
- HTTP/JSON/파일/테스트 같은 실용 작업 흐름 익히기
- Scala 2 자료를 볼 때 Scala 3 관점으로 해석할 수 있게 만들기

## 4단계: 함수형 심화

- `sources/books/scala-with-cats.pdf`
- `sources/ecosystem/typelevel-cats.md`
- `sources/ecosystem/cats-effect.md`
- `sources/ecosystem/cats-effect-tutorial.md`

목표:
- type class, functor, monad, effect 개념 익히기
- 순수 함수, 리소스 안전성, 동시성 모델 이해하기

## 5단계: 대안 런타임과 분산 모델

- `sources/ecosystem/zio-getting-started.md`
- `sources/ecosystem/zio-guides.md`
- `sources/ecosystem/pekko-typed-guide.md`
- `sources/ecosystem/pekko-http-introduction.md`

목표:
- ZIO와 Cats Effect의 관점 차이 이해하기
- Actor Model, 서비스 구조, HTTP 서버 흐름 익히기

## 6단계: 심화 레퍼런스

- `sources/official/reference/scala3-reference-index.md`
- `sources/books/creative-scala.pdf`
- `sources/books/ScalaTour.pdf`

목표:
- given/using, opaque types, union/intersection types 같은 Scala 3 심화 주제 정복
- 추가 예제로 감각 넓히기

## 추천 학습 방식

1. 먼저 Tour와 Scala 3 Book을 빠르게 1회독합니다.
2. `Essential Scala`로 빈 부분을 메웁니다.
3. 그 뒤 `Scala with Cats`와 Cats Effect/ZIO/Pekko로 심화합니다.
4. 막히는 문법은 항상 치트시트와 Scala 3 Reference에서 역참조합니다.
