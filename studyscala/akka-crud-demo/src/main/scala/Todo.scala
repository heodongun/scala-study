package com.example

import spray.json.DefaultJsonProtocol

case class Todo(id: String, title: String, completed: Boolean)

// Json serialization support
object Todo extends DefaultJsonProtocol {
  implicit val todoFormat = jsonFormat3(Todo.apply)
}

case class CreateTodo(title: String)
