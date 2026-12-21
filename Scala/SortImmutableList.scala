object SortImmutableList {
  def main(args: Array[String]): Unit = {
    val numbers = List(5, 1, 3, 2, 4)
    val sortedNumbers = numbers.sorted
    println(s"Sorted List: $sortedNumbers")
  }
}
