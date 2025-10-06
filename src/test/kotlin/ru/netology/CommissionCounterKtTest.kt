package ru.netology

import org.junit.Test

import org.junit.Assert.*

class CommissionCounterKtTest {

    @Test
    fun shouldProcessPaymentForMastercard() {
        var currentTransactionsAmount = 0
        val cardType = "Mastercard"
        val transactionAmount = 300

        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(300, result)

    }

    @Test
    fun shouldProcessPaymentForMaestro() {

        var currentTransactionsAmount = 0
        val cardType = "Maestro"
        val transactionAmount = 300

        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(300, result)

    }

    @Test
    fun shouldNotProcessPaymentsOverDailyLimit() {
        var currentTransactionsAmount = 0
        val cardType = "Mastercard"
        val transactionAmount = 150001

        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(-1, result)
    }

    @Test
    fun shouldNotProcessPaymentsOverMonthlyLimit() {
        var currentTransactionsAmount = 599_500
        val cardType = "Mastercard"
        val transactionAmount = 5_001

        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(-1, result)
    }

    @Test
    fun shouldCountCommissionForMastercardPaymentLowerLimit() {
        var currentTransactionsAmount = 0
        val cardType = "Maestro"
        val transactionAmount = 200

        val result = calculateCommission(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(21, result)
    }

    @Test
    fun shouldNotProcessPaymentsOverLimitForVKPay() {
        var currentTransactionsAmount = 0
        val cardType = "VK Pay"
        val transactionAmount = 15001

        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(-1, result)
    }

    @Test
    fun shouldProcessPaymentForVKPay() {
        var currentTransactionsAmount = 0
        val cardType = "VK Pay"
        val transactionAmount = 10_000

        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(10_000, result)
    }

    @Test
    fun shouldCountCommissionForMastercard() {
        var currentTransactionsAmount = 75_000
        val cardType = "Mastercard"
        val transactionAmount = 1_000

        val result = calculateCommission(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(26, result)
    }

    @Test
    fun shouldCountCommissionForMaestro() {
        var currentTransactionsAmount = 75_000
        val cardType = "Maestro"
        val transactionAmount = 200
        val result = calculateCommission(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(21, result)
    }

    @Test
    fun shouldCountCommissionForVisa() {
        var currentTransactionsAmount = 0
        val cardType = "Visa"
        val transactionAmount = 10_000

        val result = calculateCommission(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(75, result)
    }

    @Test
    fun shouldProcessPaymentForVisa() {
        var currentTransactionsAmount = 0
        val cardType = "Visa"
        val transactionAmount = 10_000
        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(10_000, result)
    }

    @Test
    fun shouldCountCommissionForMir() {
        var currentTransactionsAmount = 0
        val cardType = "Мир"
        val transactionAmount = 10_000

        val result = calculateCommission(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(75, result)
    }

    @Test
    fun shouldProcessPaymentForMir() {
        var currentTransactionsAmount = 0
        val cardType = "Мир"
        val transactionAmount = 10_000

        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(10_000, result)
    }


    @Test
    fun shouldNotProcessUnknownCardType() {
        var currentTransactionsAmount = 0
        val cardType = "T-Bank"
        val transactionAmount = 10_000

        val result = calculateCommission(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(-1, result)
    }

    @Test
    fun countCommissionForVKPay() {
        var currentTransactionsAmount = 0
        val cardType = "VK Pay"
        val transactionAmount = 10_000

        val result = calculateCommission(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(0, result)
    }

    @Test
    fun shouldNotProcessVKPayOverDailyLimit() {
        var currentTransactionsAmount = 0
        val cardType = "VK Pay"
        val transactionAmount = 15001
        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(-1, result)
    }

    @Test
    fun shouldNotProcessVKPayOverMonthlyLimit() {
        var currentTransactionsAmount = 35_000
        val cardType = "VK Pay"
        val transactionAmount = 5_001
        val result = makePayment(transactionAmount, cardType, currentTransactionsAmount)
        assertEquals(-1, result)
    }
}