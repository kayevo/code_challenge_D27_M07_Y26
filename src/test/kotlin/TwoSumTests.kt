import org.example.TwoSum
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TwoSumTests {

    @Test
    fun `test GIVEN transactions WHEN searching by total amount THEN returns the correct pair of indices`() {
        // Given
        val transactions = intArrayOf(2, 7, 11, 15)
        val totalAmount = 9

        // When
        val resultTransactionIndices = TwoSum().getTransactionsIndicesByAmountOn2(
            transactions,
            totalAmount
        )

        // Then
        assertEquals(2, resultTransactionIndices.size)
        assertTrue(resultTransactionIndices.contains(0))
        assertTrue(resultTransactionIndices.contains(1))
    }

    @Test
    fun `test GIVEN target transaction in the last index WHEN searching by total amount THEN returns the correct pair of indices`() {
        // Given
        val transactions = intArrayOf(2, 11, 15, 7)
        val totalAmount = 9

        // When
        val resultTransactionIndices = TwoSum().getTransactionsIndicesByAmountOn2(
            transactions,
            totalAmount
        )

        // Then
        assertEquals(2, resultTransactionIndices.size)
        assertTrue(resultTransactionIndices.contains(0))
        assertTrue(resultTransactionIndices.contains(3))
    }

    @Test
    fun `test GIVEN first element is not in position 0 WHEN searching by total amount THEN returns the correct pair of indices`() {
        // Given
        val transactions = intArrayOf(3, 2, 4)
        val totalAmount = 6

        // When
        val resultTransactionIndices = TwoSum().getTransactionsIndicesByAmountOn2(
            transactions,
            totalAmount
        )

        // Then
        assertEquals(2, resultTransactionIndices.size)
        assertTrue(resultTransactionIndices.contains(1))
        assertTrue(resultTransactionIndices.contains(2))
    }

    @Test
    fun `test GIVEN same amount transactions WHEN searching by total amount THEN returns the correct pair of indices`() {
        // Given
        val transactions = intArrayOf(3, 3)
        val totalAmount = 6

        // When
        val resultTransactionIndices = TwoSum().getTransactionsIndicesByAmountOn2(
            transactions,
            totalAmount
        )

        // Then
        assertEquals(2, resultTransactionIndices.size)
        assertTrue(resultTransactionIndices.contains(0))
        assertTrue(resultTransactionIndices.contains(1))
    }
}