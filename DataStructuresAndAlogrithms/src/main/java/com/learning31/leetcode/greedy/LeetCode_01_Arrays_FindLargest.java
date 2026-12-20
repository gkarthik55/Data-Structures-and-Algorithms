package com.learning31.leetcode.greedy;

//Problem Statement: Given an array, we have to find the largest element in the array.

//Example 1:
//Input: arr[] = {8,10,5,7,9};
//Output: 10
//Explanation:
//10 is the largest element in the array.

class LeetCode_01_Arrays_FindLargest
{
	public static void main(String args[]) 
	{
		int arr[] = new int[] {8,10,5,7,9};
		int length = arr.length;

		int largest = 0;
		
		for(int i=0; i<length; i++)
		{
			if(arr[i]>largest)
			{
				largest = arr[i];
			}
		}
		
		System.out.println("Largest Element is "+largest);
	}
}