package com.learning.leetcode;

import java.util.Arrays;

class LeetCode_004_Arrays_NextPermutation
{
	public static void main(String args[]) 
	{
        int[] nums = {1, 2, 3};
        performNextPermutation(nums);
        
        System.out.println(Arrays.toString(nums)); // Output should be [1, 3, 2]
	}
   
    public static void performNextPermutation(int[] nums) 
    {
        int n = nums.length;
        int pivot = -1;

        // Step 1: Find the first decreasing element
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                pivot = i;
                break;
            }
        }

        // Step 2: If no such element is found, reverse the entire array
        if (pivot == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        // Step 3: Find the element to swap with the pivot
        for (int i = n - 1; i > pivot; i++) {
            if (nums[i] > nums[pivot]) {
                swap(nums, i, pivot);
                break;
            }
        }

        // Step 4: Reverse the sequence after the pivot
        reverse(nums, pivot + 1, n - 1);
    }
    
    private static void swap(int[] nums, int i, int j) 
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void reverse(int[] nums, int start, int end) 
    {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
}