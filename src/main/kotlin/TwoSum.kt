package org.example

/**
Original problem: Two Sum ID 1: LeetCode #1 - Two Sum

Problem: ID 01, Get transactions by amount.

Area: bank transactions management.

Description:
A camera purchase was paid using two separate bank transfers.
Given a list containing the amount of each bank transfer and
the total amount paid for the camera, return the indices of
the two transfers whose sum equals the total amount.

Assume:
- Exactly one valid pair exists.
- You may not use the same transaction twice.
- You may return the answer in any order.

Example 1:
Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9,
we return [0, 1].

Example 2:
Input: nums = [3,2,4], target = 6
Output: [1,2]

Example 3:
Input: nums = [3,3], target = 6
Output: [0,1]
 */
class TwoSum {

    @Suppress("unused")
    fun twoSum(nums: IntArray, target: Int): IntArray {
        return getTransactionsIndicesByAmountOn2(transactionAmounts = nums, totalAmount = target)
    }

    // Time complexity = O(nˆ2); Space complexity = O(1)
    fun getTransactionsIndicesByAmountOn2(
        transactionAmounts: IntArray,
        totalAmount: Int
    ): IntArray {
        /* Go for each position and compare it with
         all next positions until find the total amount.

         intArrayOf(2, 7, 11, 15)
         total amount = 9
        */

        var resultTransactionsIndex = IntArray(2)

        transactionAmounts.forEachIndexed { index, amount ->
            // amount = 2
            // compare with all other elements to find the total.
            val targetAmount = totalAmount - amount
            // targetAmount = 7
            for (comparedIndex in index + 1 until transactionAmounts.size) {
                if (transactionAmounts[comparedIndex] == targetAmount) {
                    resultTransactionsIndex = intArrayOf(index, comparedIndex)
                }
            }
        }
        return resultTransactionsIndex
    }
}