import scala.concurrent.{Future, Await}
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.*

@main def Uzdevums6(): Unit = {

    val a = Future { 1 }
    val b = Future { 2 }
    val c = Future { 3 }

    val s = Future {"answer is : "}

    val result = for {
        x <- a
        y <- b
        z <- c
        text <-s

    } yield s"$text ${x + y + z}"

    val output = result.map { value =>
      println(value)
    }.recover {
      case error =>
        println("Kluda: " + error.getMessage)
   }

    Await.result(output, 5.seconds)
}