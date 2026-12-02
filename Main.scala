// tiek importeta scala anaotaciju @tailrec
import scala.annotation.tailrec

// object main- tiek izveidots objekts 
object main{

@tailrec
def fibs(
    ct: Int, // cik skaitlu jaaprekina
    n1: Int = 0, //ieprieksejais skaitlis
    n2: Int = 1, // pasreizejais skaitlis
    acc: Vector[Int] = Vector.empty // vektors,  kur uzkraj rezultatus
    
): Seq[Int] = {
    // aizstaj for ciklu
    if (ct <= 0) acc//rekursijas apstasanas nosacijums
    else fibs(ct -1, n2, n1 + n2, acc:+ (n1 + n2))
}

def main (args: Array[String]): Unit = {
    println("1. uzdevums: ")
    println(fibs(10))
}

}