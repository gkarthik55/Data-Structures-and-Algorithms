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
class LeetCode_02_Arrays_MaximumSumSubarray_BruteForce 
{
	public static void main(String args[]) 
	{
		int nums[] = new int[] {1,9,-1,-2,7,3,-1,2};
		int k=4;
		
		maximumSubarraySum(nums, k);
	}

	public static void maximumSubarraySum(int[] nums, int k) 
	{
		int len = nums.length;
		int maxSum = 0;

		for(int i=0; i<len-k; i++)
		{
			int windowSum = 0;
			
			for(int j=i; j<i+k; j++)
			{
				windowSum = windowSum + nums[j];
			}
			
			if(windowSum > maxSum)
			{
				maxSum = windowSum;
			}
		}
		
		System.out.println("Maximum Sum of Distinct Subarrays With Length K :"+maxSum);
	}
}