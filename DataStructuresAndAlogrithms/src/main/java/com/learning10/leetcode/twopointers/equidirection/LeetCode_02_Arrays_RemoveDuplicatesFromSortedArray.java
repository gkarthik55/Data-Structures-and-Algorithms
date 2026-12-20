package com.learning10.leetcode.twopointers.equidirection;

// 26. Remove Duplicates from Sorted Array
// Problem Statement: Given an integer array sorted in non-decreasing order, remove the duplicates in place such that 
// each unique element appears only once. The relative order of the elements should be kept the same.

// If there are k elements after removing the duplicates, then the first k elements of the array should hold the final result. 
// It does not matter what you leave beyond the first k elements.
// Note: Return k after placing the final result in the first k slots of the array.

// Examples
// Example 1:
// Input: arr[1,1,2,2,2,3,3]
// Output: arr[1,2,3,_,_,_,_]
// Explanation: Total number of unique elements are 3, i.e [1,2,3] and 
// Therefore return 3 after assigning [1,2,3] in the beginning of the array.
//
class LeetCode_02_Arrays_RemoveDuplicatesFromSortedArray 
{
	public static void main(String args[]) 
	{
		int arr[] = new int[] { 1, 1, 1, 2, 2, 3, 3, 3, 3, 4, 4 };

		System.out.println("Array Elements.");
		for (int i = 0; i < arr.length; i++)
			System.out.print(arr[i] + " ");

		removeDuplicates(arr);
	}

	public static int removeDuplicates(int[] nums) 
    {
        int length = nums.length;
    	int k = 0;

		for (int i=0; i<length-1; i++) 
		{
			if (nums[i] != nums[i+1]) 
			{
				nums[k] = nums[i];
				k++;
			}
		}    

		// Now add the last element.
		nums[k] = nums[length - 1];
		k++;

		// This is optional. Setting Zero for remaining elements. 
        for(int j=k; j<length; j++)
        {
            nums[j]=0;
        }
        
        System.out.println("\nArray Elements after removing the Duplicates.");
		for (int i = 0; i < nums.length; i++)
			System.out.print(nums[i] + " ");

		System.out.println("\nTotal number of unique elements are " + k);
		
        return k;
    }
}