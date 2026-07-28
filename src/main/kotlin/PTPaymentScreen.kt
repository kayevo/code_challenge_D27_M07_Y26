package org.example

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

/**
Exercise description at: pt_payment_screen_exercise_04.md
Exercise description at: pt_payment_screen_exercise_05.md
 */
class PTPaymentScreen(
    private val dispatcher: CoroutineDispatcher
) : PTPaymentScreenExercise() {

    suspend fun getPaymentWithFraudAnalysis(): Payment = withContext(dispatcher) {
        val fraudAnalysisJob = launch {
            fraudAnalysis(300.milliseconds)
        }

        val payment = getPayment(duration = 100.milliseconds)

        fraudAnalysisJob.join()

        return@withContext payment
    }

    suspend fun fetchPaymentData(): PaymentData = withContext(dispatcher) {
        val payment = async { getPayment(100.milliseconds) }
        val cardNetworks = async { getCardNetworks(150.milliseconds) }

        return@withContext PaymentData(payment.await(), cardNetworks.await())
    }
}