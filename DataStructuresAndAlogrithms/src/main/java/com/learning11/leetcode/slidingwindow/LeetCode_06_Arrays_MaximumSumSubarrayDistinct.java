package com.learning11.leetcode.slidingwindow;

import java.util.HashSet;
import java.util.Set;

//2461. Maximum Sum of Distinct Subarrays With Length K
//
//You are given an integer array nums and an integer k. Find the maximum subarray sum of all the subarrays of nums that meet the following conditions:
//
//The length of the subarray is k, and All the elements of the subarray are distinct.
//Return the maximum subarray sum of all the subarrays that meet the conditions. If no subarray meets the conditions, return 0.
//
//A subarray is a contiguous non-empty sequence of elements within an array.
//
//Example 1:
//
//Input: nums = [1,5,4,2,9,9,9], k = 3
//Output: 15
//Explanation: The subarrays of nums with length 3 are:
//- [4,2,9] which meets the requirements and has a sum of 15.
//
//We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions.
class LeetCode_06_Arrays_MaximumSumSubarrayDistinct 
{
	public static void main(String args[]) 
	{
		int nums[] = new int[] {1,5,9,9};
		int k = 2;

		long maximumSum = maximumSubarraySum(nums, k);

		System.out.println("Maximum Sum of Subarrays With Length K :" + maximumSum);
	}

	public static long maximumSubarraySum(int[] nums, int k) 
	{
		 // Check if k is larger than the array length
        if (k > nums.length) 
        {
            return 0;  // Impossible to have a subarray of size k
        }

        HashSet<Integer> set = new HashSet<>();
		long maxSum = 0, currentSum = 0;
        int start = 0;

		// Slide the window over the array
		for (int end=0; end<nums.length; end++) 
		{
			// Remove elements from the start if we encounter a duplicate
			while (set.contains(nums[end])) 
			{
				set.remove(nums[start]);
				currentSum = currentSum - nums[start];
				start++;
			}

			// Add the current element to the window
			set.add(nums[end]);
			currentSum = currentSum + nums[end];

			// Check if the window size is exactly k
			if (end-start+1 == k) 
			{
				maxSum = Math.max(maxSum, currentSum);

				// Slide the window by removing the start element
				set.remove(nums[start]);
				currentSum = currentSum - nums[start];
				start++;
			}
		}

		return maxSum;
	}
}