package com.example

import akka.actor.typed.{ActorRef, Behavior}
import akka.actor.typed.scaladsl.Behaviors

object TodoRepository {
  // Actor Commands
  sealed trait Command
  final case class GetTodos(replyTo: ActorRef[Seq[Todo]]) extends Command
  final case class Create(todo: CreateTodo, replyTo: ActorRef[Todo]) extends Command
  final case class Delete(id: String, replyTo: ActorRef[String]) extends Command

  // Initial State
  def apply(todos: Seq[Todo] = Seq.empty): Behavior[Command] = Behaviors.receiveMessage {
    case GetTodos(replyTo) =>
      replyTo ! todos
      Behaviors.same

    case Create(createTodo, replyTo) =>
      val newTodo = Todo(
        id = java.util.UUID.randomUUID().toString,
        title = createTodo.title,
        completed = false
      )
      replyTo ! newTodo
      apply(todos :+ newTodo)

    case Delete(id, replyTo) =>
      replyTo ! "Deleted" // Simplified response
      apply(todos.filterNot(_.id == id))
  }
}
