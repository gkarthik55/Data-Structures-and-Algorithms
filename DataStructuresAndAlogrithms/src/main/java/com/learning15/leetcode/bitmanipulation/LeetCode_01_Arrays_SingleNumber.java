package com.learning15.leetcode.bitmanipulation;

// Given a non-empty arrayGiven a non-empty array of integers nums, 
// every element appears twice except for one. Find that single one.

// You must implement a solution with a linear runtime complexity and use only constant extra space.
// of integers nums, every element appears twice except for one. Find that single one.

// Example 1:
// Input: nums = [2,2,1]
// Output: 1

class LeetCode_01_Arrays_SingleNumber 
{
	public static void main(String[] args) 
	{
		int[] nums = {2, 2, 1,};

        int result = singleNumber(nums);
        System.out.println("The single number is: " + result);
	}

	public static int singleNumber(int nums[]) 
	{
		// Start with unique = 0.
		// XOR every number in the array with unique.
		// By the properties of XOR, all numbers that appear twice will cancel out to 0, 
		// leaving only the number that appears once.
				
		int unique = 0;

		for(int num : nums)
		{
			unique = unique ^ num;
		}
		
		return unique;
	}
}