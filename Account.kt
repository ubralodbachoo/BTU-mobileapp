// ნაწილი I: საბაზისო კლასი Account
open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("დეპოზიტი: $amount. ახალი ბალანსი: $balance")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("გამოტანა: $amount. ახალი ბალანსი: $balance")
        } else {
            println("ოპერაცია ვერ შესრულდა. არასაკმარისი ბალანსი ან არასწორი თანხა.")
        }
    }

    fun printInfo() {
        println("ანგარიშის ნომერი: $accountNumber, მფლობელი: $ownerName, ბალანსი: $balance")
    }
}

// ნაწილი II: სპეციალიზებული კლასები

// SavingsAccount - შემნახველი ანგარიში
class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("შემნახველი ანგარიშიდან გამოტანა შეზღუდულია: მაქსიმუმ 500 ერთ ტრანზაქციაში.")
        } else {
            super.withdraw(amount)
        }
    }
}

// VIPAccount - VIP ანგარიში
class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
        } else {
            println("ოპერაცია ვერ შესრულდა. არასაკმარისი ბალანსი საკომისიოს ჩათვლით.")
        }
    }
}

// ნაწილი III: ტესტირება და პოლიმორფიზმის დემონსტრირება
fun main() {
    // ობიექტების შექმნა
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    // ტესტირება
    println("=== SavingsAccount ტესტირება ===")
    acc1.deposit(1000.0)
    acc1.withdraw(300.0)  // უნდა იმუშაოს
    acc1.withdraw(600.0)  // არ უნდა იმუშაოს ლიმიტის გამო

    println("\n=== VIPAccount ტესტირება ===")
    acc2.deposit(1000.0)
    acc2.withdraw(50.0)  // უნდა გამოაკლოს 50 + 2 = 52
    acc2.printInfo()

    // პოლიმორფიზმი
    println("\n=== პოლიმორფიზმის დემონსტრირება ===")
    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}

