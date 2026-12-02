object Uzdevums3 {

def safeDiv (n: Int, d: Int)=
     if (d == 0) None else n / d

def main(args: Array[String]): Unit = {

    val result1 = safeDiv(10, 2)
    val result2 = safeDiv(10, 0)
    // atgriesanas tipa parbaude
    val result3: Any = safeDiv(10, 2)
    // result4 atgriez kludu
    //val result4: Int = safeDiv(10, 2)

    println("10 / 2 = " + result1)
    println("10 / 0 = " + result2)
    println("Any: " + result3)
   // println("Int: ? " + result4)



    }

}