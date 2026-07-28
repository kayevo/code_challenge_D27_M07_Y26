package org.example

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

/**
Exercise description at: pt_payment_screen_exercise_04.md
Exercise description at: pt_payment_screen_exercise_05.md
 */
class PTPaymentScreen(private val dispatcher: CoroutineDispatcher) {

    suspend fun fetchPaymentDataWithFraudAnalysis(): PaymentData = withContext(dispatcher) {
        val fraudAnalysisJob = launch {
            fraudAnalysis(300.milliseconds)
        }

        val payment = getPayment(duration = 100.milliseconds)
        val cardNetworks = getCardNetworks(duration = 100.milliseconds)

        fraudAnalysisJob.join()

        return@withContext PaymentData(payment, cardNetworks)
    }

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

    private suspend fun fraudAnalysis(duration: Duration) {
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