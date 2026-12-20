package com.learning11.leetcode.slidingwindow;

import java.util.HashSet;
import java.util.Set;

//  2461. Maximum Sum of Distinct Subarrays With Length K
//
//  You are given an integer array nums and an integer k. Find the maximum subarray sum of all the subarrays of nums that meet the following conditions:
//
//  The length of the subarray is k, and All the elements of the subarray are distinct.
//  Return the maximum subarray sum of all the subarrays that meet the conditions. If no subarray meets the conditions, return 0.
//
//  A subarray is a contiguous non-empty sequence of elements within an array.
//
//  Example 1:
//
//  Input: nums = [1,5,4,2,9,9,9], k = 3
//  Output: 15
//  Explanation: The subarrays of nums with length 3 are:
//  - [4,2,9] which meets the requirements and has a sum of 15.
//
//  We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions.
class LeetCode_04_Arrays_MaximumSumSubarrayDistinct_BruteForce 
{
	public static void main(String args[]) 
	{
		int nums[] = new int[] {1,5,4,2,9,9,9};
		int k=3;
		
		maximumSubarraySum(nums, k);
	}

	public static void maximumSubarraySum(int[] nums, int k) 
	{
		int len = nums.length;
		int maxSum = 0;
		
		for(int i=0; i<len-k; i++)
		{
			int windowSum = 0;
			
			Set<Integer> hashSet = new HashSet<>();
			
			for(int j=i; j<i+k; j++)
			{
				if(hashSet.contains(nums[j]))
				{
					break;
				}
				
				hashSet.add(nums[j]);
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