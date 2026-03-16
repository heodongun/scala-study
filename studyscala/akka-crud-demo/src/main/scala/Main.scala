package com.example

import akka.actor.typed.ActorSystem
import akka.actor.typed.scaladsl.Behaviors
import akka.http.scaladsl.Http
import akka.util.Timeout
import sttp.tapir._
import sttp.tapir.json.spray._
import sttp.tapir.server.akkahttp.AkkaHttpServerInterpreter
import sttp.tapir.swagger.bundle.SwaggerInterpreter
import sttp.tapir.generic.auto._ 
import akka.actor.typed.scaladsl.AskPattern._

import scala.concurrent.Future
import scala.concurrent.duration._
import scala.io.StdIn

// Import our JSON formats
import Todo._

object Main {
  def main(args: Array[String]): Unit = {
    implicit val system = ActorSystem(Behaviors.empty, "todo-system")
    implicit val executionContext = system.executionContext
    implicit val timeout: Timeout = 3.seconds

    // Spawn the Repository Actor
    val todoActor = system.systemActorOf(TodoRepository(), "todoRepository")

    // --- Define Endpoints (Tapir) ---

    // GET /todos
    val getTodosEndpoint = endpoint
      .get
      .in("todos")
      .out(jsonBody[Seq[Todo]])
      .description("Get all todos")

    // POST /todos
    // Input: CreateTodo (JSON), Output: Todo (JSON)
    // We need a format for CreateTodo
    implicit val createTodoFormat = jsonFormat1(CreateTodo.apply)

    val createTodoEndpoint = endpoint
      .post
      .in("todos")
      .in(jsonBody[CreateTodo])
      .out(jsonBody[Todo])
      .description("Create a new todo")

    // DELETE /todos/{id}
    val deleteTodoEndpoint = endpoint
      .delete
      .in("todos" / path[String]("id"))
      .out(stringBody)
      .description("Delete a todo")

    // --- Business Logic ---

    def getTodosLogic(unit: Unit): Future[Either[Unit, Seq[Todo]]] =
      todoActor.ask(ref => TodoRepository.GetTodos(ref)).map(Right(_))

    def createTodoLogic(input: CreateTodo): Future[Either[Unit, Todo]] =
      todoActor.ask(ref => TodoRepository.Create(input, ref)).map(Right(_))

    def deleteTodoLogic(id: String): Future[Either[Unit, String]] =
      todoActor.ask(ref => TodoRepository.Delete(id, ref)).map(Right(_))

    // --- Wire Endpoints to Logic ---

    val routes = AkkaHttpServerInterpreter().toRoute(List(
      getTodosEndpoint.serverLogic(getTodosLogic),
      createTodoEndpoint.serverLogic(createTodoLogic),
      deleteTodoEndpoint.serverLogic(deleteTodoLogic)
    ))

    // --- Swagger ---
    val swaggerEndpoints = SwaggerInterpreter().fromEndpoints[Future](
      List(getTodosEndpoint, createTodoEndpoint, deleteTodoEndpoint),
      "Todo API",
      "1.0"
    )

    val swaggerRoutes = AkkaHttpServerInterpreter().toRoute(swaggerEndpoints)

    // --- Start Server ---
    val finalRoutes = akka.http.scaladsl.server.Directives.concat(routes, swaggerRoutes)

    val bindingFuture = Http().newServerAt("0.0.0.0", 8080).bind(finalRoutes)

    println(s"Server online at http://localhost:8080/")
    println(s"Swagger UI: http://localhost:8080/docs")
    
    // Keep alive (for Docker, we don't want StdIn.readLine)
    // For local dev, normally we wait for input. For Docker, we just let it run.
  }
}
