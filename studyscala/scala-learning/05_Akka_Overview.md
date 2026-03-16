# 5. Akka 개요 (Akka Overview)

Akka는 고도로 동시적이고 분산된 메시지 구동 애플리케이션을 구축하기 위한 툴킷입니다.

## 1. 액터 모델 (The Actor Model)
스레드(Thread)와 락(Lock) 대신 **액터(Actor)**를 사용합니다.
- **상태 (State)**: 액터 내부에 숨겨져 있으며, 액터 자신만 수정할 수 있습니다.
- **행동 (Behavior)**: 메시지를 받았을 때 어떻게 반응할지 정의합니다.
- **메일박스 (Mailbox)**: 들어오는 메시지 큐입니다.

액터들은 불변 메시지를 주고받으며 **비동기적**으로 통신합니다.

## 2. Akka Actors Typed
최신 표준입니다. 메시지에 타입이 지정되어 있어, 액터에게 잘못된 메시지를 보낼 수 없습니다 (컴파일 에러 발생).

```scala
object Greeter {
  final case class Greet(whom: String, replyTo: ActorRef[Greeted])
  final case class Greeted(whom: String, from: ActorRef[Greet])

  def apply(): Behavior[Greet] = Behaviors.receive { (context, message) =>
    context.log.info("안녕 {}!", message.whom)
    message.replyTo ! Greeted(message.whom, context.self)
    Behaviors.same
  }
}
```

## 3. Akka Streams
데이터 스트림을 비동기적이고 Non-blocking하게 처리합니다. **백프레셔(Backpressure)** 기능을 제공하여, 빠른 생산자가 느린 소비자를 압도하지 않도록 조절합니다.

## 4. Akka HTTP
Akka Streams를 기반으로 구축된 HTTP 서버/클라이언트 라이브러리입니다.
우리가 만드는 REST API 프로젝트에서 이것을 사용합니다.