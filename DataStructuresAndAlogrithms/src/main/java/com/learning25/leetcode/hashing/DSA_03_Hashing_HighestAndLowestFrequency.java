package com.learning25.leetcode.hashing;

import java.util.HashMap;
import java.util.Map;

// Given an array of size N. Find the highest and lowest frequency element.

// Example 1:
// Input: array[] = {10,5,10,15,10,5};
// Output: 10 15
// Explanation: The frequency of 10 is 3, i.e. the highest and the frequency of 15 is 1 i.e. the lowest.

class DSA_03_Hashing_HighestAndLowestFrequency
{
	public static void main(String args[]) 
	{
		//Same approach as DSA_01_Hashing_SearchNumberOccurance
		
		int numArr[] = new int[] {10, 5, 10, 15, 10, 5};
		
        // Step 1: Count frequencies of each element in the array

		//Add the numbers and their count to Hashmap.
		Map<Integer, Integer> numCount = new HashMap<Integer, Integer>();
		
		for(int num: numArr)
		{
			if(numCount.containsKey(num))
			{
				int count = numCount.get(num);
				numCount.put(num, ++count);
			}
			else
			{
				numCount.put(num, 1);
			}
		}
		
        // Step 2: Find the highest and lowest frequency elements
		int lowestVal=Integer.MAX_VALUE;
		int lowestKey=0;
		
		int highestVal=Integer.MIN_VALUE;
		int highestKey=0;
		
		for(Map.Entry<Integer, Integer> entry : numCount.entrySet())
		{
			if(entry.getValue() < lowestVal)
			{
				lowestVal = entry.getValue();
				lowestKey = entry.getKey();
			}
			
			if(entry.getValue() > highestVal)
			{
				highestVal = entry.getValue();
				highestKey = entry.getKey();
			}
		}
		
        System.out.println("Element "+highestKey+" has the highest frequency of " + highestVal);
        System.out.println("Element "+lowestKey+" has the lowest frequency of " + lowestVal);
	}
}