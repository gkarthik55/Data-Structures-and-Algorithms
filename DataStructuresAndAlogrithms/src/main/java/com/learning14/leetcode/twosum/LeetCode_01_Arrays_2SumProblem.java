package com.learning14.leetcode.twosum;

// Two Sum : Check if a pair with given sum exists in Array 
// Problem Statement: Given an array of integers arr[] and an integer target.

// 1st variant: Return YES if there exist two numbers such that their sum is equal to the target. 
// Otherwise, return NO.

// 2nd variant: Return indices of the two numbers such that their sum is equal to the target. 
// Otherwise, we will return {-1, -1}.

// Example 1:
// Input Format: N = 5, arr[] = {2,6,5,8,11}, target = 14
// Result: YES (for 1st variant)
//       [1, 3] (for 2nd variant)
// Explanation: arr[1] + arr[3] = 14. So, the answer is “YES” for the first variant and [1, 3] for 
// 2nd variant

// Example 2:
// Input Format: N = 5, arr[] = {2,6,5,8,11}, target = 15
// Result: NO (for 1st variant)
//		[-1, -1] (for 2nd variant)
// Explanation: There exist no such two numbers whose sum is equal to the target.
// 
// Sort an array of 0's 1's and 2's

class LeetCode_01_Arrays_2SumProblem 
{
	public static void main(String[] args) 
	{
		int[] array = {2,6,5,8,11};
		int k = 15;

		print2SumProblem(array, k);
	}

	public static void print2SumProblem(int[] array, int k) 
	{
		int len = array.length;
		int count = 0; 
		
		for(int i=0; i<len; i++)
		{
			for(int j=i+1; j<len; j++)
			{
				if(array[i]+array[j] == k)
				{
					System.out.println("YES");
					System.out.println("["+i+","+j+"]");
					count ++;
					
					break;
				}
			}
		}
		
		if(count == 0)
		{
			System.out.println("NO");
			System.out.println("[-1,-1]");
		}
		
	}
}