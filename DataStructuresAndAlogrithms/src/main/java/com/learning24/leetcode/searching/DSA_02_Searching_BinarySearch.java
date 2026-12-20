package com.learning24.leetcode.searching;

import java.util.Arrays;

class DSA_02_Searching_BinarySearch
{
	public static void main(String args[]) 
	{
		int arr[] = new int[] {12, 8, 5};
		int search = 12;
		
		int pos = performBinarySearch(arr, search);
		
		if(pos >= 0)
		{
			System.out.println("Element "+search+" is found at the Position "+pos);
		}
		else
		{
			System.out.println("Element "+search+" is not found in the Array");
		}
	}
	
	public static int performBinarySearch(int arr[], int search)
	{
		Arrays.sort(arr);
		System.out.println("Array values after Sorting:"+ Arrays.toString(arr));

		int begin = 0;
		int end = arr.length - 1; 
		
		while(begin <= end)
		{
			int mid = (begin+end)/2;
			
			if(arr[mid] == search)
			{
				return mid;
			}
			else if(search < arr[mid])
			{
				end = mid - 1;
			}
			else
			{
				begin = mid + 1;
			}
		}
		
		return -1; 
	}
}