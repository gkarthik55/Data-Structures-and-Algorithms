package com.learning11.leetcode.slidingwindow;

// Given a binary array nums, return the maximum number of consecutive 1's in the array.

// Example 1:

// Input: nums = [1,1,0,1,1,1]
// Output: 3
// Explanation: The first two digits or the last three digits are consecutive 1s. 
// The maximum number of consecutive 1s is 3.

class LeetCode_11_Arrays_MaxConsecutiveOnes 
{
	public static void main(String[] args) 
	{
		int arr[] = new int[] {0,0,0,0,0,0,1};

		System.out.println("Array Elements.");
		for (int i = 0; i < arr.length; i++)
			System.out.print(arr[i] + " ");

		findMaxConsecutiveOnes(arr);
	}

	public static void findMaxConsecutiveOnes(int arr[]) 
	{
		int count = 0;
		int maxConsecutive = 0;
		int arrLength = arr.length;
		
		for(int i=0; i<arrLength; i++)
		{
			if(arr[i] == 1)
			{
				count++; 
				
				if(count>maxConsecutive)
				{
					maxConsecutive=count;
				}
			}
			
			if(arr[i] == 0)
			{
				count=0;
			}
		}
		
		System.out.println("\nMaximum number of consecutive 1's in the array :"+maxConsecutive);
	}
}