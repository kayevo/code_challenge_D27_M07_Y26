Problem: ID 05, Implement parallel and sequential payment data fetching.

Area: payment terminal data consumption.

Description:
Run the fraud analysis in parallel while the 
payment is fetched sequentially.
Modify getPaymentWithFraudAnalysis() so that 
the fraud analysis runs in the background using 
launch, and wait for it to complete with join() 
before returning the payment.

The total virtual execution time must be 
exactly 300 ms (not 400 ms).

```
class PTPaymentScreen(private val dispatcher: CoroutineDispatcher) {
...
    suspend fun getPaymentWithFraudAnalysis(): Payment {
        fraudAnalysis(300.milliseconds)

        val payment = getPayment(duration = 100.milliseconds)
        return payment
    }
...
}
```