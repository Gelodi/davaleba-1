package com.example.davaleba_1

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("[$accountNumber] Warmatebit chairicxa $amount lari. Mimdinare balansi: $balance lari")
        } else {
            println("[$accountNumber] Ver chairicxa — tanxa unda iyos > 0.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("[$accountNumber] Warmatebit gamoitanet $amount lari. Darchenili balansi: $balance lari")
        } else {
            println("[$accountNumber] Operacia ver shesrulda — arasakmarisi balansi an araswori tanxa.")
        }
    }

    fun printInfo() {
        println("Angarishis nomeri: $accountNumber")
        println("Mflobeli: $ownerName")
        println("Balansi: $${String.format("%.2f", balance)}")
        println("-----------------------------")
    }

    protected fun decreaseBalance(amount: Double) {
        balance -= amount
    }

    protected fun getInternalBalance(): Double {
        return balance
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("[$accountNumber] Tranzaqcia uaryofilia. gamotanis limitia 500 lari ert operaciaze.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (amount > 0 && getInternalBalance() >= totalAmount) {
            decreaseBalance(totalAmount)
            println("[$accountNumber] Warmatebit gamoitanet $amount lari (+$transactionFee lari sakomisio).")
        } else {
            println("[$accountNumber] Operacia ver shesrulda — arasakmarisi balansi an araswori tanxa.")
        }
    }
}

fun main() {
    val acc1 = SavingsAccount("1234", "Giorgi G.")
    val acc2 = VIPAccount("5678", "Mariam M.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)

    println("\nBolo mdgomareoba:")
    acc1.printInfo()
    acc2.printInfo()

    val accounts: List<Account> = listOf(acc1, acc2)
    println("Polimorfizmis testi — yvela angarishze 50 lari charicxva:")
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}