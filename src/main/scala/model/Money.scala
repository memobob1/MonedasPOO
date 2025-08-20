package model

class Money(val amount : Int, val currency : String) {
  def this() = {
    this(0,"")
  }
  
  def add(other: Money) : Money = {
    if (other.currency == this.currency) {
      new Money(amount + other.amount, currency)
    } else {
      new MoneyBag(this, other)
    }
  }
  
  def printAll() : Unit = {
    println("Money("+this.amount+","+this.currency+")")
  }

  override def equals(obj: Any): Boolean =
    obj match {
      case other: Money =>
        amount == other.amount && currency == other.currency
      case _ => false
    }
}
