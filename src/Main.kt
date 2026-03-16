package payments
fun main() {
    println("введи имя клиента")
    val name = readLine()!!

    println("введите номер счета")
    val accnumber = readLine()!!
    println("введите баланс счета")
    val balance = readLine()!!.toDouble()

    println("введите номер карты")
    val cardnumber = readLine()!!


    println("введите лимит карты")
    val limit = readLine()!!.toDouble()
    val account = Account(accnumber, balance)
    val card = Bankcard(cardnumber, limit)
    val client = Client(name, account, card)
val admin=admin("admin")
    while (true) {
        println("\nМеню:")
        println("1. оплатить заказ")
        println("2. перевод на другой счет")
        println("3. заблокировать карту")
        println("4. анулировать счет")
        println("5. проверка лимита")
        println("6. показать баланс")


        when (readLine()!!.toInt()) {
            1 -> {
                println("введите сумму")
                val amount = readLine()!!.toDouble()
                client.payorder(amount)

            }

            2 -> {
                println("введите сумму перевода")
                val amount = readLine()!!.toDouble()
                client.formoney(amount, account)

            }

            3 -> {
                client.blockcard()
                break

            }

            4 -> {
                client.closeaccount()

            }

            5 -> {
                 println("введите сумму платежа")
                val amount= readLine()!!.toDouble()
                admin.adminblock(card, amount)
                if (true)
                {
                    break
                }
            }

            6 -> {
                println("баланс счета  " + account.balance)

            }

            else -> {
                println("неверный пункт")
            }
        }
    }
}


