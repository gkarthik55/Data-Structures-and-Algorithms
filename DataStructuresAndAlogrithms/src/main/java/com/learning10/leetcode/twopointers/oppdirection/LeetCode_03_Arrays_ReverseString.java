package com.learning10.leetcode.twopointers.oppdirection;

// 344. Reverse String
//
// Write a function that reverses a string. The input string is given as an array of characters s.
// You must do this by modifying the input array in-place with O(1) extra memory.
//
// Example 1:
// Input: s = ["h","e","l","l","o"]
// Output: ["o","l","l","e","h"]
//
// Example 2:
// Input: s = ["H","a","n","n","a","h"]
// Output: ["h","a","n","n","a","H"]
//		
class LeetCode_03_Arrays_ReverseString 
{
	public static void main(String args[]) 
	{
		String str = "hello";
		
		reverseString(str.toCharArray());
	}

	public static void reverseString(char charArr[]) 
	{
		int low = 0;
		int high = charArr.length - 1;
		
		while(low < high)
		{
			char temp = charArr[low];
			charArr[low] = charArr[high];
			charArr[high] = temp;
			
			low++;
			high--;
		}
		
		System.out.println("Reverse of a string :"+ String.valueOf(charArr));
	}
}