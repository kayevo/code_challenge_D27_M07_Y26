Problem: ID 04, Implement parallel payment data fetching

Area: payment terminal data consumption.

Description:
You are updating a payment terminal to load its payment screen. 
Instead of fetching
just one piece of data, it now needs to fetch two independent resources:
the payment details and the list of supported card networks (Visa, MasterCard).
Since they don't depend on each other, they should be fetched in parallel to
reduce the loading time.

Make getPayment() and getCardNetworks() run
at the same time. The total virtual execution time of fetchPaymentData()
must be exactly 150 ms (not 250 ms).

```
class PTPaymentScreen(private val dispatcher: CoroutineDispatcher) {
...
// TODO: Implement this function to run concurrently
    suspend fun fetchPaymentData(): PaymentData {

        // Hint: You will need 'async' and 'await()' here!
        val payment = getPayment(100.milliseconds)
        val cardNetworks = getCardNetworks(150.milliseconds)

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