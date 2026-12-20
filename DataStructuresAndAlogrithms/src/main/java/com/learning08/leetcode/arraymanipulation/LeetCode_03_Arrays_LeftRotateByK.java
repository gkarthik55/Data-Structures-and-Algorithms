package com.learning08.leetcode.arraymanipulation;

import java.util.Arrays;

class LeetCode_03_Arrays_LeftRotateByK 
{
	public static void main(String[] args) 
	{
        int[] array = {1, 2, 3, 4, 5};
        int len = array.length;
        int k = 2;
        
        leftRotateByK(array, len, k);
        
        for (int i = 0; i < len; i++) 
        {
            System.out.print(array[i] + " ");
        }
	}

	public static void leftRotateByK(int[] array, int len, int k) 
	{
        // Reverse the first k elements
        reverseArray(array, 0, k - 1);
        
        // Reverse the remaining len-k elements
        reverseArray(array, k, len - 1);
        
        // Reverse the entire array
        reverseArray(array, 0, len - 1);
    }
	
    public static void reverseArray(int[] array, int start, int end) 
    {
        while (start < end) 
        {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start++;
            end--;
        }
        
        System.out.println(Arrays.toString(array));
    }
}