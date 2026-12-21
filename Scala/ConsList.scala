sealed trait ConsList[+A]
case class Cons[+A](head: A, tail: ConsList[A]) extends ConsList[A]
case object Nil extends ConsList[Nothing]

object ConsList {
  def main(args: Array[String]): Unit = {
    val list: ConsList[Int] = Cons(1, Cons(2, Cons(3, Nil)))
    println(s"Custom Linked List: $list")
  }
}
