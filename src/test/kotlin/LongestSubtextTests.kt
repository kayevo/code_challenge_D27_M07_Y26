import org.example.LongestSubtext
import kotlin.test.Test
import kotlin.test.assertEquals

class LongestSubtextTests {

    @Test
    fun `test GIVEN merchants with one repeated merchant WHEN searching longest merchant sequence THEN returns the correct length`() {
        // Given
        val merchants = "aAuNa"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(4, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN no repeated merchants WHEN searching longest merchant sequence THEN returns the correct length`() {
        // Given
        val merchants = "abc"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(3, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN merchants WHEN searching longest merchant sequence THEN returns the correct length`() {
        // Given
        val merchants = "affabcd"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(5, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN one merchant WHEN searching longest merchant sequence THEN returns one`() {
        // Given
        val merchants = "N"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(1, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN all unique merchants WHEN searching longest merchant sequence THEN returns all merchants length`() {
        // Given
        val merchants = "aAuN"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(4, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN all repeated merchants WHEN searching longest merchant sequence THEN returns one`() {
        // Given
        val merchants = "aaaa"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(1, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN repeated merchants in the middle WHEN searching longest merchant sequence THEN returns the correct length`() {
        // Given
        val merchants = "abcabcbb"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(3, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN repeated merchants at the beginning WHEN searching longest merchant sequence THEN returns the correct length`() {
        // Given
        val merchants = "bbbbb"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(1, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN mixed repeated merchants WHEN searching longest merchant sequence THEN returns the correct length`() {
        // Given
        val merchants = "pwwkew"

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(3, longestMerchantSequence)
    }

    @Test
    fun `test GIVEN empty merchant history WHEN searching longest merchant sequence THEN returns zero`() {
        // Given
        val merchants = ""

        // When
        val longestMerchantSequence =
            LongestSubtext().getMerchantDiversityScoreOn2(merchants)

        // Then
        assertEquals(0, longestMerchantSequence)
    }
}