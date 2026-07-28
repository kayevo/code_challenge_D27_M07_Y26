Problem: ID 04, Implement parallel payment data fetching

Area: payment terminal data consumption.

Description:
Fetch the payment details and the supported card networks in parallel.

Modify fetchPaymentData() so that getPayment() and 
getCardNetworks() run concurrently using async and await().
The total virtual execution time must be exactly 150 ms (not 250 ms).

```
class PTPaymentScreen(private val dispatcher: CoroutineDispatcher) {
...
    suspend fun fetchPaymentData(): PaymentData {

        // Hint: You will need 'async' and 'await()' here!
        val payment = getPayment(100.milliseconds)
        val cardNetworks = getCardNetworks(150.milliseconds)

        return PaymentData(payment, cardNetworks)
    }
...   
}
```