package com.learning08.leetcode.stringmanipulation;

import java.util.Arrays;

public class LeetCode_05_String_Anagram 
{
	public static void main(String[] args) 
	{
		String s = "anagram", t = "nagaram";
		
		Boolean result = isAnagram(s,t);
		if(result)
			System.out.println("The given two strings is Anagram.");
		else
			System.out.println("The given two strings is not Anagram.");
	}

	public static boolean isAnagram(String s, String t) 
	{
		char[] sArr = s.toCharArray();
		char[] tArr = t.toCharArray();
		
		Arrays.sort(sArr);
		Arrays.sort(tArr);
		
		if(String.valueOf(sArr).equals(String.valueOf(tArr)))
			return true;
		else 
			return false;
	}
}
