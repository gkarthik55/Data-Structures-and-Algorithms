package com.learning08.leetcode.arraymanipulation;

class LeetCode_02_Arrays_RightRotateByK 
{
	public static void main(String[] args) 
	{
        int[] array = {1,2,3,4,5,6,7};
        int length = array.length;
        
        int k = 3;  // Rotate by 3 positions
        
        rightRotateByK(array, length, k);
        
        for (int i = 0; i < length; i++) 
        {
            System.out.print(array[i] + " ");
        }
	}

	public static void rightRotateByK(int[] array, int length, int k) 
	{
        // Reverse the entire array
        reverseArray(array, 0, length - 1);
        
        // Reverse the first k elements
        reverseArray(array, 0, k-1);
        
        // Reverse the last k+1 elements
        reverseArray(array, k, length-1);
    }
	
    public static void reverseArray(int[] array, int begin, int end) 
    {
    	while(begin<end)
    	{
    		int temp = array[begin];
    		array[begin] = array[end];
    		array[end] = temp;
    		
    		begin++;
    		end--;
    	}
    }
}