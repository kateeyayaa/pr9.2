package payments
class Client(name: String,  val account: Account, val card: Bankcard): User(name) {
    fun payorder(amount: Double) {
        if (account.balance >= amount && !card.blocked) {
            account.balance -= amount
            println("заказ опалачен на сумму $amount")
        } else {
            println("оплатить невозможно")
        }
    }

    fun formoney(amount: Double, target: Account) {
        if (account.balance >= amount) {
            account.balance -= amount
            target.balance += amount
            println("перевод $amount выполнен")
        } else {
            println("недостаточно средств")
        }
    }

    fun blockcard() {
        card.blocked = true
        println("карта заблокирована")
    }

    fun closeaccount() {
        account.active = false
        println("счет анулирован")
    }
}
