object Uzdevums4 {

    def safeDiv(n: Int, d: Int): Option[Int] = 
        if (d == 0) None else Some(n / d)
    
    def main (args: Array[String]): Unit = {
        
        val numbers = List(0, 1, 2)

        val resultMap = numbers.map(safeDiv(5, _))

        val resultFlatten = resultMap.flatten
        
        println("rezultats ar map: " + resultMap)
        println("rezultats ar flatten: " + resultFlatten)





    }

}