package ru.netology

/**
 * Комиссия:
 * * за переводы с карт Mastercard и Maestro - не взимается при сумме перевода от 300 рублей  и ло 75_000 в календарный месяц в рамках акции(*), в  иных случаях  - 0,6%  + 20 рублей
 * * за переводы с карт Visa и Мир - 0,75% минимум 35 рублей
 * * за переводы на счет VK Pay - не взимается
 *
 * Лимиты:
 * * максимальная сумма переводов по одной карте - 15_000 рублей в сутки и 60_000 рублей в месяц раздельно на отправку и получение. Комиссия в лимитах не учитывается
 * * максимальная сумма переводов со счёта VK Pay - 15_000 рублей за один раз и 40_000 рублей в месяц
 */

val monthlyTransferLimit = 600_000
val dailyTransferLimit = 150_000
val masterCardMonthlyLimit = 75_000
val masterCardLowerLimit = 300
val vkPaymentMonthlyLimit = 40_000
val vkSinglePaymentLimit = 15_000

fun main() {
//    var prevTransactionAmount = 0
//
//    val payment1 = makePayment(300, "Mastercard", prevTransactionAmount)
//    if (payment1 != -1) {
//        prevTransactionAmount = payment1
//    }
//    val payment2 = makePayment(15_000, "Mastercard", prevTransactionAmount)
//    if (payment2 != -1) {
//        prevTransactionAmount = payment2
//    }
//    val payment3 = makePayment(15_000, "Mastercard", prevTransactionAmount)
//    if (payment3 != -1) {
//        prevTransactionAmount = payment3
//    }
//    val payment4 = makePayment(15_001, "Mastercard", prevTransactionAmount)
//    if (payment4 != -1) {
//        prevTransactionAmount = payment4
//    }
//    val payment5 = makePayment(15_000, "Mastercard", prevTransactionAmount)
//    if (payment5 != -1) {
//        prevTransactionAmount = payment5
//    }
//    val payment6 = makePayment(15_000, "Mastercard", prevTransactionAmount)
//    if (payment6 != -1) {
//        prevTransactionAmount = payment6
//    }
//    val payment7 = makePayment(15_000, "Mastercard", prevTransactionAmount)
//    if (payment7 != -1) {
//        prevTransactionAmount = payment7
//    }
}

fun makePayment(transactionAmount: Int, cardType: String, previousTransactionAmount: Int = 0): Int {

    if (transactionAmount > dailyTransferLimit) {
        println("Превышен суточный лимит - $dailyTransferLimit")
        return -1
    }
    if (cardType == "VK Pay" && transactionAmount > vkSinglePaymentLimit) {
        println("Превышен максимальный перевод для VK Pay - $vkSinglePaymentLimit")
        return -1
    }

    val monthlyLimit = when (cardType) {
        "VK Pay" -> vkPaymentMonthlyLimit
        else -> monthlyTransferLimit
    }
    if (previousTransactionAmount + transactionAmount > monthlyLimit) {
        println("Превышен месячный лимит - $monthlyLimit")
        return -1
    }

    val commission = calculateCommission(transactionAmount, cardType, previousTransactionAmount)
    println("Перевод $transactionAmount одобрен. Комиссия для данного платежа - $commission")
    return previousTransactionAmount + transactionAmount
}

fun calculateCommission(transactionAmount: Int, cardType: String, previousTransactionAmount: Int): Int {
    return when (cardType) {
        "Mastercard", "Maestro" -> {
            val totalAfter = previousTransactionAmount + transactionAmount

            if (totalAfter <= masterCardMonthlyLimit && transactionAmount >= masterCardLowerLimit) {
                0
            } else {
                (transactionAmount * 0.006 + 20).toInt()
            }
        }

        "Visa", "Мир" -> maxOf(transactionAmount * 0.0075, 35.0).toInt()
        "VK Pay" -> 0
        else -> -1
    }
}