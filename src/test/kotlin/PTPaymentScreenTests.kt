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
    fun `test GIVEN successful fetch dashboard, WHEN fetching dashboard, THEN returns correct data`() = runTest {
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
}