package com.learning08.leetcode.stringmanipulation;

import java.util.Arrays;

// 14. Longest Common Prefix
// Write a function to find the longest common prefix string amongst an array of strings.
// If there is no common prefix, return an empty string "".
//
//Example 1:
//Input: strs = ["flower","flow","flight"]
//Output: "fl"
//
//Example 2:
//Input: strs = ["dog","racecar","car"]
//Output: ""
//Explanation: There is no common prefix among the input strings.

class LeetCode_02_String_LongestCommonPrefix
{
	public static void main(String args[]) 
	{
		String strs[] = new String[] {"flower","flow","flight"};		
		System.out.println("Longest Common Prefix :"+findLongestCommonPrefix(strs));
	}
	
	public static String findLongestCommonPrefix(String strs[]) 
	{
		Arrays.sort(strs);

		String str1 = strs[0];
		String str2 = strs[strs.length - 1];
		
		int index=0;
		
		while(index<str1.length())
		{
			if(str1.charAt(index) == str2.charAt(index))
			{
				index++;
			}
			else
			{
				break;
			}
		}
		
		if(index == 0)
			return "";
		else
			return str1.substring(0,index);
	}
}