package com.learning10.leetcode.twopointers.equidirection;

//	392. Is Subsequence
//
//	Given two strings s and t, return true if s is a subsequence of t, or false otherwise.
//
//	A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).
//
//	Example 1:
//
//	Input: s = "abc", t = "ahbgdc"
//	Output: true
class LeetCode_09_Arrays_IsSubsequence 
{
	public static void main(String args[]) 
	{
		String s = "axc";
		String t = "ahbgdc";

		boolean isSubsequence = isSubsequence(s, t);
		
		if(isSubsequence)
		{
			System.out.println("s is a subsequence of t.");
		}
		else
		{
			System.out.println("s is a not subsequence of t.");
		}
	}

	public static boolean isSubsequence(String sArr, String tArr) 
	{
		int sPointer = 0;
		int tPointer = 0;
		
		while(sPointer<sArr.length() && tPointer<tArr.length())
		{
			if(sArr.charAt(sPointer) == tArr.charAt(tPointer))
			{
				sPointer++;
				tPointer++;
			}
			else
			{
				tPointer++;
			}
		}
		
		if(sPointer == sArr.length())
			return true;
		else
			return false;
	}
}