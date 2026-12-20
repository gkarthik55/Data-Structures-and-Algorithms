package com.learning08.leetcode.arraymanipulation;

import java.util.HashMap;
import java.util.Map;

public class LeetCode_08_Arrays_MajorityElement 
{
	public static void main(String[] args) 
	{
		int arr[] = new int[] { 2, 2, 1, 1, 1, 2, 2 };

		System.out.println("Array Elements.");
		for (int i = 0; i < arr.length; i++)
			System.out.print(arr[i] + " ");

		int majority = findMajorityElement(arr);

		System.out.println("Majority Element is " + majority);
	}

	public static int findMajorityElement(int[] nums) 
	{
		Map<Integer, Integer> elementsCount = new HashMap<Integer, Integer>();

		for (int num : nums) 
		{
			if(elementsCount.get(num) == null)
			{
				elementsCount.put(num, 1);
			}
			else
			{
				int count = elementsCount.get(num)+1;
				elementsCount.put(num, count);
				
				if (count > (nums.length/2)) 
				{
					return num;
				}
			}
		}

		return 0;
	}
}
