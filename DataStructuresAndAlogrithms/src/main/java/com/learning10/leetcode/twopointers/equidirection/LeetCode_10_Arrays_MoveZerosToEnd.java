package com.learning10.leetcode.twopointers.equidirection;

//	283. Move Zeroes
//
//	Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
//
//	Note that you must do this in-place without making a copy of the array.
//
//	Example 1:
//
//	Input: nums = [0,1,0,3,12]
//	Output: [1,3,12,0,0]

class LeetCode_10_Arrays_MoveZerosToEnd 
{
	public static void main(String[] args) 
	{
		int arr[] = new int[] {0,1,0,3,12};

		System.out.println("Array Elements.");
		
		for (int i = 0; i < arr.length; i++)
			System.out.print(arr[i] + " ");

		moveZerosToEnd(arr);
	}

	public static void moveZerosToEnd(int nums[])
	{
		int k = 0;
		
		for(int i=0; i<nums.length; i++)
		{
			if(nums[i] != 0)
			{
				nums[k] = nums[i];
				k++;
			}
		}
		
		//Add Zeros for remaining Array
		for(int j=k; j<nums.length; j++)
		{
			nums[j] = 0; 
		}
		
		System.out.println("\nArray Elements after moving Zeros To End.");
		for (int i = 0; i < nums.length; i++) 
		{
			System.out.print(nums[i] + " ");
		}
	}
}