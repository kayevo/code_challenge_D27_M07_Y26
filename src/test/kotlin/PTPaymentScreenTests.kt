import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.example.PTPaymentScreen
import org.example.Payment
import org.example.PaymentData
import kotlin.test.Test
import kotlin.test.assertEquals

class PTPaymentScreenTests {

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `test GIVEN successful fetch payment, WHEN fetching payment, THEN returns correct data in correct time`() = runTest {
        // Given
        val expectedDuration: Long = 150
        val expectedPaymentData = PaymentData(
            Payment("01", 499.99),
            listOf("Visa", "MasterCard")
        )
        val testDispatcher = StandardTestDispatcher(testScheduler)
        val paymentScreen = PTPaymentScreen(dispatcher = testDispatcher)

        // When
        val paymentData = paymentScreen.fetchPaymentData()

        // Then
        assertEquals(expectedPaymentData, paymentData)
        assertEquals(expectedDuration, currentTime)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `test GIVEN successful fetch payment and fraud analysis, WHEN fetching payment, THEN returns correct data in correct time`() = runTest {
        // Given
        val expectedDuration: Long = 300
        val expectedPaymentData = PaymentData(
            Payment("01", 499.99),
            listOf("Visa", "MasterCard")
        )
        val testDispatcher = StandardTestDispatcher(testScheduler)
        val paymentScreen = PTPaymentScreen(dispatcher = testDispatcher)

        // When
        val paymentData = paymentScreen.fetchPaymentDataWithFraudAnalysis()

        // Then
        assertEquals(expectedPaymentData, paymentData)
        assertEquals(expectedDuration, currentTime)
    }
}