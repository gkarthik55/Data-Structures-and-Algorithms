package com.learning08.leetcode.hashmap;

import java.util.HashMap;
import java.util.Map;

// 205. Isomorphic Strings
//
// Given two strings s and t, determine if they are isomorphic.
//
// Two strings s and t are isomorphic if the characters in s can be replaced to get t.
//
// All occurrences of a character must be replaced with another character while preserving the order of characters. 
// No two characters may map to the same character, but a character may map to itself.
//
// Example 1:
// Input : s = "egg", t = "add"
// Output: true
//
class LeetCode_01_HashMap_IsomorphicStrings 
{
	public static void main(String args[]) 
	{
		String s="badc", t="baba";

		System.out.println("In the given two strings s and t, the isomorphic value is "+
							checkIfIsomorphicStrings(s, t));
	}

	public static boolean checkIfIsomorphicStrings(String str1, String str2) 
	{
		int len=str1.length();
		
		Map<Character, Character> hashMap = new HashMap<Character, Character>();
		
		for(int i=0; i<len; i++)
		{
			if(!hashMap.containsKey(str1.charAt(i)))
			{
				if(hashMap.containsValue(str2.charAt(i)))
				{
					return false;
				}
				
				hashMap.put(str1.charAt(i), str2.charAt(i));
			}
			else
			{
				if(!hashMap.get(str1.charAt(i)).equals(str2.charAt(i)))
				{
					return false;
				}
			}
		}
		
		return true;
	}
}