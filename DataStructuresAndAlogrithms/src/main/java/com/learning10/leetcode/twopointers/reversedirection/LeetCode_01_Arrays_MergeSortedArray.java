package com.learning10.leetcode.twopointers.reversedirection;

import java.util.Arrays;

class LeetCode_01_Arrays_MergeSortedArray 
{
	public static void main(String[] args) 
	{
		int nums1[] = {1,2,3,0,0,0}, nums2[] = {2,5,6};
		int m=3, n=3;
		
		merge(nums1, m, nums2, n);
	}

	public static void merge(int[] nums1, int m, int[] nums2, int n)
	{
		int k=m+n-1;
		
		int i = m-1;
		int j = n-1;
		
        // Iterate and merge in reverse order
		while(i>=0 && j>=0)
		{
			if(nums1[i] > nums2[j])
			{
				nums1[k] = nums1[i];
				k--;
				i--;
			}
			else
			{
				nums1[k] = nums2[j];
				k--;
				j--;
			}
		}
		
        // If nums2 has remaining elements, copy them
		while(j>=0)
		{
			nums1[k] = nums2[j];
			k--;
			j--;
		}
		
		System.out.println(Arrays.toString(nums1));
    }
}