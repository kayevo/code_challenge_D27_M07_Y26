package org.example

import kotlinx.coroutines.delay
import kotlin.time.Duration

/**
Don't modify this class.
 */
open class PTPaymentScreenExercise {

    protected suspend fun getPayment(duration: Duration): Payment {
        delay(duration)
        return Payment(id = "01", amount = 499.99)
    }

    protected suspend fun getCardNetworks(duration: Duration): List<String> {
        delay(duration)
        return listOf("Visa", "MasterCard")
    }

    protected suspend fun fraudAnalysis(duration: Duration) {
        delay(duration)
    }
}

data class PaymentData(
    val payment: Payment,
    val cardNetworks: List<String>
)

data class Payment(
    val id: String,
    val amount: Double
)