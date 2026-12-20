package com.learning11.leetcode.slidingwindow;

import java.util.ArrayList;
import java.util.List;

// 3. Longest Substring Without Repeating Characters
//
// Given a string s, find the length of the longest substring  without repeating characters.
//
// Example 1:
// Input: s = "abcabcbb"
// Output: 3
// Explanation: The answer is "abc", with the length of 3.
//
// Example 2:
// Input: s = "bbbbb"
// Output: 1
// Explanation: The answer is "b", with the length of 1.
//
class LeetCode_01_Arrays_LongestSubstringWithoutRepeatingCharacters 
{
	public static void main(String args[])
	{
		String s = "abcabcbb";

		System.out.println("Longest Substring Without Repeating Characters :" + 
							findLongestSubstring(s));
	}

	public static int findLongestSubstring(String str)
	{
		int begin=0;
		int end=0;
		int maxLength=0;
		
		List<Character> charList = new ArrayList<>();

		while(end<str.length())
		{
			if(!charList.contains(str.charAt(end)))
			{
				charList.add(str.charAt(end));
				end++;
				
				maxLength = Math.max(maxLength, end-begin);
			}
			else
			{
				charList.remove(Character.valueOf(str.charAt(begin)));
				begin++;
			}
		}
		
		return maxLength;
	}
}