package com.learning13.leetcode.subarrayenumeration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class LeetCode_02_Arrays_PrintAllSubArray2 
{
	public static void main(String[] args) 
	{
		int[] array = { 2, 3, 5 };
		int k = 5;

		List<List<Integer>> result = printAllSubarrayWithSumK(array, k);
		System.out.println("The subarray for sum " + k + ": " + result);
	}

	public static List<List<Integer>> printAllSubarrayWithSumK(int[] array, int k) 
	{
		List<List<Integer>> subarrays = new ArrayList<>();
		Map<Integer, List<Integer>> sumMap = new HashMap<>();
		int sum = 0;

		// Initialize the HashMap with sum 0 at index -1
		sumMap.put(0, new ArrayList<>(Arrays.asList(-1)));

		for (int i = 0; i < array.length; i++) 
		{
			sum = sum + array[i];

			// If there's a previous prefix sum that matches sum - k
			if (sumMap.containsKey(sum - k)) 
			{
				for (int start : sumMap.get(sum - k)) 
				{
					subarrays.add(convertArrayToList(Arrays.copyOfRange(array, start + 1, i + 1)));
				}
			}

			// Add the current index to the HashMap for the current sum
			sumMap.computeIfAbsent(sum, x -> new ArrayList<>()).add(i);
		}

		return subarrays;
	}

	// Utility method to convert an int[] array to a List<Integer>
	private static List<Integer> convertArrayToList(int[] arr) 
	{
		List<Integer> list = new ArrayList<>();
		
		for (int num : arr) 
		{
			list.add(num);
		}
		
		return list;
	}
}