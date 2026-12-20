package com.learning25.leetcode.hashing;

import java.util.HashMap;
import java.util.Map;

// Given an array of integers: [1, 2, 1, 3, 2] and we are given some queries: [1, 3, 4, 2, 10]. 

// For each query, we need to find out how many times the number appears in the array. 
// For example, if the query is 1 our answer would be 2, and if the query is 4 the answer will be 0. 
class DSA_01_Hashing_SearchNumberOccurance
{
	public static void main(String args[]) 
	{
		int numArr[] = new int[] {1, 2, 1, 3, 2}; 
		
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
		
		int searchNums[] = new int[] {1, 3, 4, 2, 10};
		
		for(int sNum:searchNums)
		{
			if(numCount.containsKey(sNum))
			{
				System.out.println("Number "+sNum+" appear in the array for "+numCount.get(sNum)+" times.");
			}
			else
			{
				System.out.println("Number "+sNum+" does not appear in the array.");
			}
		}
		
		//Time Complexity:
		//Counting Frequencies: O(n), where n is the length of the input array.
		//Processing Queries:	O(m), where m is the number of queries.
		//Total Time Complexity: O(n+m), which is efficient given that you only traverse the array and queries once.
	}
}