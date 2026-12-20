package com.learning31.leetcode.greedy;

//Check if Array Is Sorted and Rotated

//Given an array nums, return true if the array was originally sorted in non-decreasing order, 
//then rotated some number of positions (including zero). Otherwise, return false.

//There may be duplicates in the original array.

//Example 1:

//Input: nums = [3,4,5,1,2]
//Output: true
//Explanation: [1,2,3,4,5] is the original sorted array.
//You can rotate the array by x = 3 positions to begin on the the element of value 3: [3,4,5,1,2].
	
class LeetCode_04_Arrays_CheckIfSortedAndRotated
{
	public static void main(String args[]) 
	{
		int[] nums1 = {3, 4, 5, 1, 2};
        int[] nums2 = {2, 1, 3, 4};
        int[] nums3 = {1, 2, 3, 4, 5};
        int[] nums4 = {1, 3, 2};

        System.out.println("Is nums1 sorted and rotated? " + checkIfSortedAndRotated(nums1)); // true
        System.out.println("Is nums2 sorted and rotated? " + checkIfSortedAndRotated(nums2)); // false
        System.out.println("Is nums3 sorted and rotated? " + checkIfSortedAndRotated(nums3)); // true (no rotation, but still sorted)
        System.out.println("Is nums4 sorted and rotated? " + checkIfSortedAndRotated(nums4)); // false
	}
	
	public static boolean checkIfSortedAndRotated(int[] arr) 
	{
        int countBreaks = 0;
        int length = arr.length;

        for(int i=0; i<length; i++)
        {
        	if(arr[i] > arr[(i+1)%length])
        	{
        		countBreaks++;
        	}
        }
        
        if(countBreaks > 1)
        {
        	return false;
        }
        else
        {
        	return true;
        }
    }
}