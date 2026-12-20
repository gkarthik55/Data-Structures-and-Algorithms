package com.learning10.leetcode.twopointers.oppdirection;

//	125. Valid Palindrome
//
//	A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and  removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric  characters include letters and numbers.
//
//	Given a string s, return true if it is a palindrome, or false otherwise.
//
//	Example 1:
//
//	Input: s = "A man, a plan, a canal: Panama"
//	Output: true
//	Explanation: "amanaplanacanalpanama" is a palindrome.

class LeetCode_02_Arrays_ValidPalindrome 
{
	public static void main(String args[]) 
	{
		String str = "A man, a plan, a canal: Panama";

		boolean isPalindrome = isPalindrome(str);
		
		if(isPalindrome)
		{
			System.out.println("The give phrase is a palindrome.");
		}
		else
		{
			System.out.println("The give phrase is not a palindrome.");
		}
	}

	public static boolean isPalindrome(String str) 
	{
		char charArr[] = str.toCharArray();
		
		int low = 0;
		int high = charArr.length - 1;
		
		while(low < high)
		{
			if(!Character.isLetterOrDigit(charArr[low]))
			{
				low++;
			}
			else if(!Character.isLetterOrDigit(charArr[high]))
			{
				high--;
			}
			else
			{
				if(Character.toLowerCase(charArr[low]) != Character.toLowerCase(charArr[high]))
				{
					return false;
				}
				
				low++;
				high--;
			}
		}
		
		return true;
	}
}