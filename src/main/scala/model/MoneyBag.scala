package model
import scala.collection.mutable

class MoneyBag extends Money {
  // Hay tres tipos de constrictores

  // Defecto, crea un objeto Moneybag con un Map vacío si no se pone nada como parámetro
  val monies : mutable.Map[String, Money] = mutable.Map.empty
  
  // Se puede poner un set de más de 2 monedas como parámetro y esta se almacena en monies
  def this(bag: mutable.Set[Money]) = {
    this() // Este constructor tambien puede usarse para el tercero
    for m <- bag do AppendMoney(m)
  }

  // Se pueden poner 2 monedas directamente
  def this(m1: Money, m2: Money) = {
    this(mutable.Set(m1, m2)) // Se toman las dos monedas, se guardan en un set y se le aplica el segundo contructor
  }
  
  def AppendMoney(money: Money): Unit = {
    /* Metodo Profe buuuuuuuuuuu (tengo que primero entender el Option xd)
    val oMoney: Option[Money] = monies.get(money.currency)
    val newMoney: Money =
      if oMoney.isEmpty then money
      else oMoney.get.add(money)
    monies.update(money.currency, newMoney)*/

    // Mi metodo
    if (monies.get(money.currency).isEmpty) {
      monies(money.currency) = money
    } else {
      val OldMoney : Money = monies(money.currency)
      monies(money.currency) = OldMoney.add(money)
    }
  }

  override def printAll(): Unit = {
    var PrintFinal: String = "("
    if (this.monies == mutable.Map.empty)  {
      PrintFinal = "(No hay nada"
    } else {
      for ((key, value) <- this.monies)
        PrintFinal = PrintFinal.concat("("+value.amount+", "+key+")")
    }
    println(PrintFinal+")")
  }

}


