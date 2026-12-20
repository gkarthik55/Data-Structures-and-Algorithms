package com.learning11.leetcode.slidingwindow;

//  Maximum Sum of Subarrays with Length K
//
//  You are given an integer array nums and an integer k. Find the maximum subarray sum of all the subarrays of nums that meet the following conditions:
//  The length of the subarray is k.
//  Return the maximum subarray sum of all the subarrays that meet the conditions. If no subarray meets the conditions, return 0.
//
//  A subarray is a contiguous non-empty sequence of elements within an array.
//
//  Example 1:
//
//  Input: nums = [1,9,-1,-2,7,3,-1,2], k = 4
//  Output: 13
//  Explanation: The subarrays of nums with length 4 are:
//  - [9,-1,-2,7] which meets the requirements and has a sum of 13.
//
//  We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions.
class LeetCode_03_Arrays_MaximumSumSubarray 
{
	public static void main(String args[]) 
	{
		int nums[] = new int[] {1,9,-1,-2,7,3,-1,2};
		int k=4;
		
		int maximumSum = maximumSubarraySum(nums, k);
		
		System.out.println("Maximum Sum of Subarrays With Length K :"+maximumSum);
	}

	public static int maximumSubarraySum(int[] nums, int k) 
	{
		int windowSum = 0, maxSum = 0;

		// Initial window processing (first 'k' elements)
		for(int i=0; i<k; i++)
		{
			windowSum = windowSum + nums[i];
		}

		// Sliding window: move the window from position 'k' to 'len'
		for(int end=k; end<nums.length; end++)
		{
			windowSum = windowSum + nums[end] - nums[end-k];
			
			if(windowSum > maxSum)
			{
				maxSum = windowSum;
			}
		}
		
		return maxSum;
	}
}