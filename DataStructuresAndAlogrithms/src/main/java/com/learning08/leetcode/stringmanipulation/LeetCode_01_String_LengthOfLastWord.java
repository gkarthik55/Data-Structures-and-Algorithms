package com.learning08.leetcode.stringmanipulation;

//58. Length of Last Word
//Given a string s consisting of words and spaces, return the length of the last word in the string.
//A word is a maximal substring consisting of non-space characters only.
//
//Example 1:
//Input: s = "Hello World"
//Output: 5
//Explanation: The last word is "World" with length 5.
//
//Example 2:
//Input: s = "   fly me   to   the moon  "
//Output: 4
//Explanation: The last word is "moon" with length 4.

class LeetCode_01_String_LengthOfLastWord
{
	public static void main(String args[]) 
	{
		String s = "a";		
		System.out.println("Length of Last Word :"+findLengthOfLastWord(s));
	}
	
	public static int findLengthOfLastWord(String str) 
	{
		int length=0;
		
		String str1 = str.trim();
		
		for(int i=str1.length()-1;i>=0;i--)
		{
			if(str1.charAt(i) != ' ')
			{
				length++;
			}
			else
			{
				break;
			}
		}
		
		return length;
	}
}