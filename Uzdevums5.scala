

def describeSign(n: Int): String =
    n match {
        case 0 => "zero"
        case x if x > 0 => "positive"
        case _ => "negative"
    }

@main def Uzdevums5(): Unit = {
        println(describeSign(10))
        println(describeSign(-5))
        println(describeSign(0))

}