object MethodOverloading {
  def greet(name: String): Unit = {
    println(s"Hello, $name!")
  }

  def greet(name: String, age: Int): Unit = {
    println(s"Hello, $name! You are $age years old.")
  }

  def main(args: Array[String]): Unit = {
    greet("Bob")
    greet("Alice", 30)
  }
}
