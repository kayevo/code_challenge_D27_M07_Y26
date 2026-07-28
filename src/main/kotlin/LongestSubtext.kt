package org.example

/**
Original problem: Longest Substring Without Repeating Characters
ID 3: LeetCode #3 - Longest Substring Without Repeating Characters

Problem: ID 03, Get longest merchant sequence.

Area: financial fraud analysis.

Description:
A fraud detection system analyzes a customer's payment history. Each merchant is represented by a single character in chronological order of the transactions.
Find the length of the longest consecutive sequence of transactions in which the customer never paid the same merchant twice.
a → Amazon
A → Alphabet
u → Uber
N → Netflix

Example 1:
Input: merchants = "aAuNa"
Output: 4
Explanation:
The longest sequence without repeated merchants is "aAuN", which has length 4.

Example 2:
Input: merchants = "N"
Output: 1
Explanation:
The longest sequence without repeated merchants is "N", which has length 1.

Example 3:
Input: merchants = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

Example 4:
Input: merchants = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

Example 5:
Input: merchants = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 */
class LongestSubtext {

    @Suppress("unused")
    fun lengthOfLongestSubstring(s: String): Int {
        return getMerchantDiversityScoreOn2(merchants = s)
    }

    // Time complexity = O(nˆ2); Space complexity = O(n)
    @Suppress("unused")
    fun getMerchantDiversityScoreOn2(merchants: String): Int {
        var longestMerchantSequence = 0

        merchants.forEachIndexed { leftIndex, leftMerchant ->
            val merchantSet = HashSet<Char>()

            for (rightIndex in leftIndex until merchants.length) {
                val rightMerchant = merchants[rightIndex]

                if (merchantSet.contains(rightMerchant)) {
                    if (longestMerchantSequence < merchantSet.size) {
                        longestMerchantSequence = merchantSet.size
                    }
                    break
                } else {
                    merchantSet.add(rightMerchant)
                    continue
                }
            }

            longestMerchantSequence = maxOf(longestMerchantSequence, merchantSet.size)
        }

        return longestMerchantSequence
    }
}