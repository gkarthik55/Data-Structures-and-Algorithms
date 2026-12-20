package com.learning08.leetcode.arraymanipulation;

// Given an array nums containing n distinct numbers in the range [0, n], 
// return the only number in the range that is missing from the array.

// Example 1:

// Input: nums = [3,0,1]
// Output: 2
// Explanation: n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 
// 2 is the missing number in the range since it does not appear in nums.

class LeetCode_06_Arrays_MoveZerosToEnd2 
{
	public static void main(String[] args) 
	{
		int arr[] = new int[] {1,0,2,3,0,4,0,1};

		System.out.println("Array Elements.");
		for (int i = 0; i < arr.length; i++)
			System.out.print(arr[i] + " ");

		moveZerosToEnd(arr);
	}

	public static void moveZerosToEnd(int arr[]) 
	{
		int length = arr.length;
		int k = 0;
		
		for(int i=0; i<length; i++)
		{
			if(arr[i] != 0)
			{
				arr[k] = arr[i];
				k++;
			}
		}
		
		//Adding Zero's for Remaining elements.
		for(int j=k; j<length; j++)
		{
			arr[j] = 0;
		}

		System.out.println("\nArray Elements after moving Zeros To End.");
		for (int i = 0; i < arr.length; i++) 
		{
			System.out.print(arr[i] + " ");
		}
	}
}