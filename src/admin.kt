package payments
class admin(name: String): User(name){
   fun adminblock(card: Bankcard, amount: Double)
    {
        if (amount > card.limit)
        {
            card.blocked=true;
            println("карта заблокирована администратором")
        }
        else{
            println("лимит не превышен")
        }
    }
}
