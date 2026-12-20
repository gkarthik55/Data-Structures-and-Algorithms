package com.learning10.leetcode.twopointers.equidirection;

import java.util.Arrays;

// 27. Remove Element
//
// Given an integer array nums and an integer val, remove all occurrences of val in nums in-place. The order of the elements may be changed. Then return the number of elements in nums which are not equal to val.
//
// Consider the number of elements in nums which are not equal to val be k, to get accepted, you need to do the following things:
//
// Change the array nums such that the first k elements of nums contain the elements which are not equal to val. The remaining elements of nums are not important as well as the size of nums.
// Return k.

// Example 1:
//
// Input: nums = [3,2,2,3], val = 3
// Output: 2, nums = [2,2,_,_]
// Explanation: Your function should return k = 2, with the first two elements of nums being 2.
// It does not matter what you leave beyond the returned k (hence they are underscores).

class LeetCode_01_Arrays_RemoveElement 
{
	public static void main(String args[]) 
	{
		int nums[] = {3,2,2,3}; 
		int val = 3;
		
		int count = removeElement(nums, val);
		
		System.out.println("Count :"+count);
	}

	 public static int removeElement(int[] nums, int val) 
	 {
		 int k=0;
		 int count=0;
		 
		 int len=nums.length;
		 
		 for(int i=0; i<len; i++)
		 {
			 if(nums[i] != val)
			 {
				 nums[k] = nums[i];
				 count++;
				 k++;
			 }
		 }
		 
		 System.out.println(Arrays.toString(nums));
		 
		 return count;
	 }
}