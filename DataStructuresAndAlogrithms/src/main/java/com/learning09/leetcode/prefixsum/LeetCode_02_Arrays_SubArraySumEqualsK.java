package com.learning09.leetcode.prefixsum;

import java.util.HashMap;

// 560. Subarray Sum Equals K
//
// Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.
//
// A subarray is a contiguous non-empty sequence of elements within an array.
//
// Example 1:
// Input: nums = [1,1,1], k = 2
// Output: 2
// 
// Example 2:
// Input: nums = [1,2,3], k = 3
// Output: 2
class LeetCode_02_Arrays_SubArraySumEqualsK 
{
	public static void main(String args[]) 
	{
        int[] nums = {3, 4, 7, 2};
        int k = 7;
        
        System.out.println(subarraySum(nums, k)); 
    }

	public static int subarraySum(int[] nums, int k) 
	{
        // HashMap to store the cumulative sum and its frequency
        HashMap<Integer, Integer> sumMap = new HashMap<>();
        
        sumMap.put(0, 1);  // To handle the case when the subarray starts from index 0

        int currSum = 0;  // Cumulative sum
        int count = 0;    // To count the number of subarrays with sum k

        // Traverse through the array
        for (int num : nums) 
        {
            currSum = currSum + num;

            // If (currSum - k) exists in the map, it means there is a subarray summing to k
            if (sumMap.containsKey(currSum - k)) 
            {
                count = count + sumMap.get(currSum - k);
            }

            // Store the current cumulative sum in the map
            sumMap.put(currSum, sumMap.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}