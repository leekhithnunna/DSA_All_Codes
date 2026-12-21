object FindElement {
  def main(args: Array[String]): Unit = {
    val list = List(1, 2, 3, 4, 5)
    val found = list.find(_ == 3).getOrElse("Not Found")
    println(s"Found element: $found")
  }
}
