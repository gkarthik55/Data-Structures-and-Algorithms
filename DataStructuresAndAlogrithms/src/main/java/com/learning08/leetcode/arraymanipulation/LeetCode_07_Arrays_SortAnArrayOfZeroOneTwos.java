package com.learning08.leetcode.arraymanipulation;

import java.util.Arrays;

// Sort an array of 0s, 1s and 2s

// Problem Statement: Given an array consisting of only 0s, 1s, and 2s. 
// Write a program to in-place sort the array without using inbuilt sort functions. 
// ( Expected: Single pass-O(N) and constant space)

//Examples
//Input: nums = [2,0,2,1,1,0]
//Output: [0,0,1,1,2,2]

class LeetCode_07_Arrays_SortAnArrayOfZeroOneTwos 
{
	public static void main(String[] args) 
	{
		int[] array = {2, 0, 1, 2, 1, 1, 0};
		performSortOfArray(array);
	}

	public static void performSortOfArray(int[] array) 
	{
		int len = array.length;
		int zeroCount=0, oneCount=0, twoCount=0;
		
		for(int i=0; i<len; i++)
		{
			if(array[i] == 0)
			{
				zeroCount++;
			}
			else if(array[i] == 1)
			{
				oneCount++;
			}
			else
			{
				twoCount++;
			}
		}
		
		int k=0;
		for(int p=0; p<zeroCount; p++)
		{
			array[k]=0;
			k++;
		}
		for(int q=0; q<oneCount; q++)
		{
			array[k]=1;
			k++;
		}
		for(int r=0; r<twoCount; r++)
		{
			array[k]=2;
			k++;
		}
		
		System.out.println("Array Elements after sorting :"+Arrays.toString(array));
	}
}