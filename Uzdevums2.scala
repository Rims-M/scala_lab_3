object Uzdevums2 {
    case class Address(
        street: String,
        city: String,
        state: String, 
        zipCode: String
    )
    case class Person(
        first: String,
        last: String,
        address: Option[Address]
    )


    def main(args: Array[String]): Unit = {
    val p1 = Some(Person("Fred", "Bloggs", None))

    val p2 = Some(Person(
        "Simon",
        "Jones",
        Some(Address("123 Main", "Fakesville", "AZ", "12345"))
    ))

    val p3: Option[Person] = None

   // visas personas ievieto viena seciba
    val optPeople = Some(Seq(p1, p2, p3))

   // Pasniedzeja sakotnejais variants
    val resultFor = for {
      people <- optPeople.toSeq
      personOpt <- people
      person <- personOpt.toSeq
      address <- person.address.toSeq
    } yield address.zipCode

    // 2.uzdevums parrakstits  ar flatMap un map
    val resultMap = optPeople.toSeq.flatMap { people =>
      people.flatMap { personOpt =>
        personOpt.toSeq.flatMap { person =>
          person.address.toSeq.map { address =>
            address.zipCode
          }
        }
      }
    }


    println("2.uzdevums")
    println("rezultats ar for:" + resultFor) 
    println("rezultats ar flatMap un map: " + resultMap)

    println("vai rezultati sakrit?" + (resultFor == resultMap))
    

  }
}