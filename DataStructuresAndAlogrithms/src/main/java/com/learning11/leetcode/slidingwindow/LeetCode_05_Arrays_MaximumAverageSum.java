package com.learning11.leetcode.slidingwindow;

//	643. Maximum Average Subarray I
//
//	You are given an integer array nums consisting of n elements, and an integer k.
//
//	Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10-5 will be accepted.
//
//	Example 1:
//	Input: nums = [1,12,-5,-6,50,3], k = 4
//	Output: 12.75000
//	Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
//
//	Example 2:
//	Input: nums = [5], k = 1
//	Output: 5.00000
//
class LeetCode_05_Arrays_MaximumAverageSum 
{
	public static void main(String args[]) 
	{
		int nums[] = new int[] {1,12,-5,-6,50,3};
		int k=4;
		
		float maximumSum = maximumSubarraySum(nums, k);
		
		System.out.println("Maximum Sum of Subarrays With Length K :"+maximumSum);
	}

	public static float maximumSubarraySum(int[] nums, int k) 
	{
		int currentSum=0;
		float maxSum=0;
		
		int len = nums.length;
		
		//Loop through the first 'k' elements and calculate the sum.
		for(int i=0; i<k; i++)
		{
			currentSum = currentSum + nums[i];
		}
		
		maxSum = currentSum;
		
		//Now perform the Sliding window technique.
		for(int j=k; j<len; j++)
		{
			currentSum = currentSum + nums[j] - nums[j-k];
			
			if(currentSum > maxSum)
			{
				maxSum = currentSum;
			}
		}
		
		return maxSum/k;
	}
}