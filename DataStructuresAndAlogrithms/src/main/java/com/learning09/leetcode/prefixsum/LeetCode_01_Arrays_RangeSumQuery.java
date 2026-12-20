package com.learning09.leetcode.prefixsum;

// 303. Range Sum Query - Immutable

//Given an integer array nums, handle multiple queries of the following type:
//1. Calculate the sum of the elements of nums between indices left and right inclusive where left <= right.
//Implement the NumArray class:
//NumArray(int[] nums) Initializes the object with the integer array nums.
//int sumRange(int left, int right) Returns the sum of the elements of nums between indices left 
//and right inclusive (i.e. nums[left] + nums[left + 1] + ... + nums[right]).
//Example 1:
//Input
//["NumArray", "sumRange", "sumRange", "sumRange"]
//[[[-2, 0, 3, -5, 2, -1]], [0, 2], [2, 5], [0, 5]]
//
//Output
//[null, 1, -1, -3]
//
//Explanation
//NumArray numArray = new NumArray([-2, 0, 3, -5, 2, -1]);
//numArray.sumRange(0, 2); // return (-2) + 0 + 3 = 1
//numArray.sumRange(2, 5); // return 3 + (-5) + 2 + (-1) = -1
//numArray.sumRange(0, 5); // return (-2) + 0 + 3 + (-5) + 2 + (-1) = -3

class LeetCode_01_Arrays_RangeSumQuery 
{
	static int[] prefixSum;
	
	public static void main(String args[]) 
	{
		int arr[] = new int[] {-2, 0, 3, -5, 2, -1};
		
		LeetCode_01_Arrays_RangeSumQuery.numArray(arr);
		
		System.out.println("Sum Range of (0, 2) :"+LeetCode_01_Arrays_RangeSumQuery.sumRange(0, 2));
		System.out.println("Sum Range of (2, 5) :"+LeetCode_01_Arrays_RangeSumQuery.sumRange(2, 5));
		System.out.println("Sum Range of (0, 5) :"+LeetCode_01_Arrays_RangeSumQuery.sumRange(0, 5));
	}

	public static void numArray(int[] nums) 
	{
		prefixSum = new int[nums.length];
		prefixSum[0] = nums[0];
		
		// Calculate the prefix sum
		for (int i = 1; i <nums.length; i++) 
		{
			prefixSum[i] = prefixSum[i-1] + nums[i];
		}
	}

	// Method to calculate sum between left and right indices
	public static int sumRange(int left, int right) 
	{
		if(left == 0)
			return prefixSum[right];
		else
			return prefixSum[right] - prefixSum[left-1];
		
		//Formula : Arr[j] - Arr[i-1] 
	}
}