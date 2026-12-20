package com.learning08.leetcode.arraymanipulation;

import java.util.Arrays;

class LeetCode_04_Arrays_MergeSortedArray 
{
	public static void main(String[] args) 
	{
		int nums1[] = {1,2,3,0,0,0}, nums2[] = {2,5,6};
		int m=3, n=3;
		
		merge(nums1,nums2,m,n);
	}

	public static void merge(int[] nums1,int[] nums2,int m,int n)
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