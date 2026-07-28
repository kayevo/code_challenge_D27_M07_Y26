package org.example

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

/**
Exercise description at: pt_payment_screen_exercise_04.md
 */
class PTPaymentScreen(private val dispatcher: CoroutineDispatcher) {

    suspend fun fetchPaymentData(): PaymentData = withContext(dispatcher) {
        val payment = async { getPayment(100.milliseconds) }
        val cardNetworks = async { getCardNetworks(150.milliseconds) }

        return@withContext PaymentData(payment.await(), cardNetworks.await())
    }

    private suspend fun getPayment(duration: Duration): Payment {
        delay(duration)
        return Payment(id = "01", amount = 499.99)
    }

    private suspend fun getCardNetworks(duration: Duration): List<String> {
        delay(duration)
        return listOf("Visa", "MasterCard")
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