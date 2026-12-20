package com.learning25.leetcode.hashing;

import java.util.HashMap;
import java.util.Map;

// Given the string: “abcdabefc” we are given some queries: [a, c, z]. 

// For each query, we need to find out how many times the character appears in the string. 
// For example, if the query is ‘a’ our answer would be 2, and if the query is ‘z’ the answer will be 0. 
class DSA_02_Hashing_CharacterCount
{
	public static void main(String args[]) 
	{
		Map<Character, Integer> hashMap = new HashMap<>();
		
		String str = "abcdabefc";
		char charArr[] = str.toCharArray();
		
		for(char ch:charArr)
		{
			if(hashMap.containsKey(ch))
			{
				int val = hashMap.get(ch);
				hashMap.put(ch, ++val);
			}
			else
			{
				hashMap.put(ch, 1);
			}
		}
		
		char searchChar[] = new char[]{'a','c','z'};
		
		for(char sCh:searchChar)
		{
			if(hashMap.containsKey(sCh))
			{
				System.out.println("Character '"+sCh+"' appear in the array for "+hashMap.get(sCh)+" times.");
			}
			else
			{
				System.out.println("Character '"+sCh+"' does not appear in the array.");
			}
		}
		
	}
}