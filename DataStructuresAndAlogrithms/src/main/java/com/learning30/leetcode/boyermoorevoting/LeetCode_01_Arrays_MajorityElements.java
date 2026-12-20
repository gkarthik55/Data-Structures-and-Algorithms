package com.learning30.leetcode.boyermoorevoting;

import java.util.HashMap;
import java.util.Map;

// Problem Statement: Given an array of N integers, write a program to return an element 
// that occurs more than N/2 times in the given array.
// You may consider that such an element always exists in the array.

// Examples
// Input Format: N = 3, nums[] = {3,2,3}
// Result: 3
// Explanation: When we just count the occurrences of each number and compare with half of the 
// size of the array, you will get 3 for the above solution.

class LeetCode_01_Arrays_MajorityElements 
{
	public static void main(String[] args) 
	{
		int[] array = {2,2,1,1,1,2,2};
		
		performMajorityElements(array);
	}

	public static void performMajorityElements(int[] array) 
	{
		int len = array.length;
		int max = len/2;
		
		Map<Integer, Integer> elementsAndCount = new HashMap<Integer, Integer>();
		
		for(int i=0; i<len; i++)
		{
			elementsAndCount.put(array[i], elementsAndCount.getOrDefault(array[i], 0)+1);
		}
		
		for(Map.Entry<Integer, Integer> entry: elementsAndCount.entrySet())
		{
			if(entry.getValue() > max)
			{
				System.out.println("Majority Element that occurs more than N/2 times :"+entry.getKey());
			}
		}
	}
}