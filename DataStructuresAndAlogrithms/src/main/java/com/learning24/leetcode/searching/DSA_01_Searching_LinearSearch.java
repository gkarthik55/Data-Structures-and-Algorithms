package com.learning24.leetcode.searching;

class DSA_01_Searching_LinearSearch
{
	public static void main(String args[]) 
	{
		int arr[] = new int[] {12, 8, 5, 1, 26, 35, 79};
		int search = 12;
		
		int pos = performLinearSearch(arr, search);
		
		if(pos >= 0)
		{
			System.out.println("Element is found at the Position : "+pos);
		}
		else
		{
			System.out.println("Element is not found in the Array");
		}
	}
	
	public static int performLinearSearch(int arr[], int search)
	{
		int len = arr.length;
		
		for(int i=0; i<len; i++)
		{
			if(arr[i] == search)
				return i;
		}
	
		return -1; 
	}
}