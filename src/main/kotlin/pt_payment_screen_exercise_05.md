Problem: ID 05, Implement parallel and sequential payment data fetching.

Area: payment terminal data consumption.

Description:
You are loading a payment screen.
The payment data and the list of supported card networks must be fetched
sequentially.
At the same time, a slow fraud analysis should start running in the
background.
The user should not wait for the fraud analysis to finish before the
payment data is fetched.
However, before the entire fetchPaymentDataWithFraudAnalysis() function
returns, you must guarantee that the fraud analysis has completed by
using .join().

Fix the fetchPaymentDataWithFraudAnalysis() function by launching the
fraud analysis in the background with launch(), fetching the payment data
sequentially, and waiting for the fraud analysis to finish with .join()
before returning the result.

The total virtual execution time must be exactly 300 ms (not 500 ms).

```
class PTPaymentScreen(private val dispatcher: CoroutineDispatcher) {
...
suspend fun fetchPaymentDataWithFraudAnalysis(): PaymentData {
        val fraudAnalysisJob = fraudAnalysis(300.milliseconds)

        val payment = getPayment(duration = 100.milliseconds)
        val cardNetworks = getCardNetworks(duration = 100.milliseconds)

        return PaymentData(payment, cardNetworks)
    }
...
}
```

Class:
```
class PTPaymentScreen(private val dispatcher: CoroutineDispatcher) {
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
```