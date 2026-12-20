package com.learning13.leetcode.subarrayenumeration;

import java.util.ArrayList;
import java.util.List;

class LeetCode_01_Arrays_PrintAllSubArray 
{
	public static void main(String[] args) 
	{
		int[] array = {2, 3, 5};
		int k = 5;

		List<List<Integer>> result = findSubarraysWithSumK(array, k);
		
		System.out.println("Subarrays with sum " + k + ": " + result);
	}

	public static List<List<Integer>> findSubarraysWithSumK(int[] array, int k) 
	{
		List<List<Integer>> subarrays = new ArrayList<>();

		for (int start = 0; start < array.length; start++) 
		{
			int sum = 0;
			List<Integer> currentSubarray = new ArrayList<>();

			for (int end = start; end < array.length; end++) 
			{
				sum += array[end];
				currentSubarray.add(array[end]);

				if (sum == k) 
				{
					subarrays.add(new ArrayList<>(currentSubarray));
					
					// The reason we use subarrays.add(new ArrayList<>(currentSubarray)); 
					// instead of subarrays.add(currentSubarray); is to ensure that we add a copy of the 
					// current subarray to the result list, not a reference to the currentSubarray list itself.
				}
			}
		}

		return subarrays;
	}
}