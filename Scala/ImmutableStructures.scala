object ImmutableStructures {
  def main(args: Array[String]): Unit = {
    val numbers = List(1, 2, 3)
    val newNumbers = numbers :+ 4
    
    val set1 = Set(1, 2, 3)
    val newSet = set1 + 4

    val map1 = Map("a" -> 1, "b" -> 2)
    val newMap = map1 + ("c" -> 3)

    println(s"Immutable List: $newNumbers")
    println(s"Immutable Set: $newSet")
    println(s"Immutable Map: $newMap")
  }
}
