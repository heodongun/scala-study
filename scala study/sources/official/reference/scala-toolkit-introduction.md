The Scala Toolkit

## What is the Scala Toolkit?

The Scala Toolkit is a set of libraries designed to effectively perform common programming tasks. It includes tools for working with files and processes, parsing JSON, sending HTTP requests, and unit testing.

The Toolkit supports:

- Scala 3 and Scala 2
- JVM, Scala.js, and Scala Native

Use cases for the Toolkit include:

- short-lived programs running on the JVM, to scrape a website, to collect and transform data, or to fetch and process some files,
- frontend scripts that run on the browser and power your websites,
- command-line tools packaged as native binaries for instant startup[Testing code with MUnit.](https://docs.scala-lang.org/toolkit/testing-intro.html)

[

Writing files and running processes with OS-Lib.

](https://docs.scala-lang.org/toolkit/os-intro.html)[

Parsing JSON and serializing objects to JSON with uPickle.

](https://docs.scala-lang.org/toolkit/json-intro.html)[

Sending HTTP requests and uploading files with sttp.

](https://docs.scala-lang.org/toolkit/http-client-intro.html)[

Building web servers with Cask.

](https://docs.scala-lang.org/toolkit/web-server-intro.html)

## What are these tutorials?

This series of tutorials focuses on short code examples, to help you get started quickly.

If you need more in-depth information, the tutorials include links to further documentation for all of the libraries in the toolkit.

## How to run the code?

You can follow the tutorials regardless of how you choose to run your Scala code. The tutorials focus on the code itself, not on the process of running it.

Ways to run Scala code include:

- in your **browser** with [Scastie](https://scastie.scala-lang.org/)
	- pros: zero installation, online sharing
		- cons: single-file only, online-only
- interactively in the Scala **REPL** (Read/Eval/Print Loop)
	- pros: interactive exploration in the terminal
		- cons: doesn’t save your code anywhere
- interactively in a **worksheet** in your IDE such as [IntelliJ](https://www.jetbrains.com/help/idea/discover-intellij-idea-for-scala.html) or [Metals](http://scalameta.org/metals/)
	- pros: interactive exploration in a GUI
		- cons: requires worksheet environment to run
- in **scripts**, using [Scala CLI](https://scala-cli.virtuslab.com/)
	- pros: terminal-based workflow with little setup
		- cons: may not be suitable for large projects
- using a **build tool** (such as [sbt](https://www.scala-sbt.org/) or [mill](https://com-lihaoyi.github.io/mill/))
	- pros: terminal-based workflow for projects of any size
		- cons: requires some additional setup and learning
- using an **IDE** such as [IntelliJ](https://www.jetbrains.com/help/idea/discover-intellij-idea-for-scala.html) or [Metals](http://scalameta.org/metals/)
	- pros: GUI based workflow for projects of any size
		- cons: requires some additional setup and learning

These choices, with their pros and cons, are common to most programing languages. Feel free to use whichever option you’re most comfortable with.

[**next** →](https://docs.scala-lang.org/toolkit/testing-intro.html)

### Contributors to this page:

##### Contents

- [Introduction](https://docs.scala-lang.org/toolkit/introduction.html)
- [Testing with MUnit](https://docs.scala-lang.org/toolkit/testing-intro.html)
- [How to write tests?](https://docs.scala-lang.org/toolkit/testing-suite.html)
- [How to run tests?](https://docs.scala-lang.org/toolkit/testing-run.html)
- [How to run a single test?](https://docs.scala-lang.org/toolkit/testing-run-only.html)
- [How to test exceptions?](https://docs.scala-lang.org/toolkit/testing-exceptions.html)
- [How to write asynchronous tests?](https://docs.scala-lang.org/toolkit/testing-asynchronous.html)
- [How to manage the resources of a test?](https://docs.scala-lang.org/toolkit/testing-resources.html)
- [What else can MUnit do?](https://docs.scala-lang.org/toolkit/testing-what-else.html)
- [Working with files and processes with OS-Lib](https://docs.scala-lang.org/toolkit/os-intro.html)
- [How to read a directory?](https://docs.scala-lang.org/toolkit/os-read-directory.html)
- [How to read a file?](https://docs.scala-lang.org/toolkit/os-read-file.html)
- [How to write a file?](https://docs.scala-lang.org/toolkit/os-write-file.html)
- [How to run a process?](https://docs.scala-lang.org/toolkit/os-run-process.html)
- [What else can OS-Lib do?](https://docs.scala-lang.org/toolkit/os-what-else.html)
- [Handling JSON with uPickle](https://docs.scala-lang.org/toolkit/json-intro.html)
- [How to access values inside JSON?](https://docs.scala-lang.org/toolkit/json-parse.html)
- [How to modify JSON?](https://docs.scala-lang.org/toolkit/json-modify.html)
- [How to deserialize JSON to an object?](https://docs.scala-lang.org/toolkit/json-deserialize.html)
- [How to serialize an object to JSON?](https://docs.scala-lang.org/toolkit/json-serialize.html)
- [How to read and write JSON files?](https://docs.scala-lang.org/toolkit/json-files.html)
- [What else can uPickle do?](https://docs.scala-lang.org/toolkit/json-what-else.html)
- [Sending HTTP requests with sttp](https://docs.scala-lang.org/toolkit/http-client-intro.html)
- [How to send a request?](https://docs.scala-lang.org/toolkit/http-client-request.html)
- [How to construct URIs and query parameters?](https://docs.scala-lang.org/toolkit/http-client-uris.html)
- [How to send a request with a body?](https://docs.scala-lang.org/toolkit/http-client-request-body.html)
- [How to send and receive JSON?](https://docs.scala-lang.org/toolkit/http-client-json.html)
- [How to upload a file over HTTP?](https://docs.scala-lang.org/toolkit/http-client-upload-file.html)
- [What else can sttp do?](https://docs.scala-lang.org/toolkit/http-client-what-else.html)
- [Building web servers with Cask](https://docs.scala-lang.org/toolkit/web-server-intro.html)
- [How to serve a static file?](https://docs.scala-lang.org/toolkit/web-server-static.html)
- [How to serve a dynamic page?](https://docs.scala-lang.org/toolkit/web-server-dynamic.html)
- [How to handle query parameters?](https://docs.scala-lang.org/toolkit/web-server-query-parameters.html)
- [How to handle user input?](https://docs.scala-lang.org/toolkit/web-server-input.html)
- [How to use websockets?](https://docs.scala-lang.org/toolkit/web-server-websockets.html)
- [How to use cookies and decorators?](https://docs.scala-lang.org/toolkit/web-server-cookies-and-decorators.html)

---

[Problem with this page?  
Please help us fix it!](https://github.com/scala/docs.scala-lang/blob/main/_overviews/toolkit/introduction.md)