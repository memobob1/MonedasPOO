package model
import scala.collection.mutable


object Main {
  def main(args: Array[String]): Unit = {
    val Moneda1 : Money = Money(5, "Pesos")
    val Moneda2 : Money = Money(15, "Dolar")
    val Moneda3 : Money = Money(3, "Dolar")
    Moneda1.printAll()
    Moneda1 add Moneda1
    Moneda1.printAll()


    val Bag1: MoneyBag = MoneyBag(Moneda3, Moneda2)
    Bag1.printAll()

    val NuevaMoneda = Moneda1.add(Moneda2)
    NuevaMoneda.printAll()
  }
}
