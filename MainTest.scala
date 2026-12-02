//> using dep org.scalameta::munit:1.0.4

class MainTest extends munit.FunSuite {

  test("Vienkarsa testa parbaude") {
    assertEquals(2 + 3, 5)
  }

//1.uzdevuma testi

  test("Fibonacci virknes pirmie 5 skaitli") {
    assertEquals(main.fibs(5), Seq(1, 2, 3, 5, 8))
  }

  test("Fibonacci virknes pirmais skaitlis") {
    assertEquals(main.fibs(1), Seq(1))
  }

  test("Fibonacci virkne ar 0 elementiem") {
    assertEquals(main.fibs(0), Seq.empty[Int])
  }
//2.uzdevuma tests

  test("Pasta indeksa iegusana ar flatMap un map") {

    val output = new java.io.ByteArrayOutputStream()

    Console.withOut(output) {
        Uzdevums2.main(Array.empty[String])
    }

    val result = output.toString

    assert(result.contains("12345"))
    assert(result.contains("true"))
}
//3.uzdevuma tests
  test("dalisana ar pozitivu skaitli") {
    assertEquals(Uzdevums3.safeDiv(10, 2): Any, 5: Any)
  }
  test("dalisana ar 0") {
    assertEquals(Uzdevums3.safeDiv(10, 0): Any, None: Any)

  }
  
  test("dalisana ar negativu skaitli") {
    assertEquals(Uzdevums3.safeDiv(10, -2): Any, -5: Any)

  }

//4.uzdevuma testi

  test("safeDiv atgriez Some") {
    assertEquals(Uzdevums4.safeDiv(10, 2), Some(5))
}

  test("safeDiv atgriez None") {
    assertEquals(Uzdevums4.safeDiv(10, 0), None)
}

  test("safeDiv ar map") {
    val numbers = List(0, 1, 2)
    val result = numbers.map(Uzdevums4.safeDiv(5, _))

    assertEquals(result, List(None, Some(5), Some(2)))
}

  test("safeDiv ar flatten") {
    val numbers = List(0, 1, 2)
    val result = numbers.map(Uzdevums4.safeDiv(5, _)).flatten

    assertEquals(result, List(5, 2))
}

//5.uzd. testi.


  test("Pozitiva skaitla parbaude") {
    assertEquals(describeSign(10), "positive")
}

  test("Negativa skaitla parbaude") {
    assertEquals(describeSign(-5), "negative")
}

  test("Nulles parbaude") {
    assertEquals(describeSign(0), "zero")
}

  //6. uzd. tests

  test("Asinhrona aprekina parbaude") {

    val output = new java.io.ByteArrayOutputStream()

    Console.withOut(output) {
        Uzdevums6()
    }

    val result = output.toString.trim

    assertEquals(result, "answer is :  6")
}

}