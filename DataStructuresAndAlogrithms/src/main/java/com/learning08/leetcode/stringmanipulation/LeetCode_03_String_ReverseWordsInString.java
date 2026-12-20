package com.learning08.leetcode.stringmanipulation;

class LeetCode_03_String_ReverseWordsInString
{
	public static void main(String args[]) 
	{
		String str = "  the sky  is blue ";		
		System.out.println("Reverse Words In String:"+performReverseWordsInString(str));
	}
	
	public static String performReverseWordsInString(String str) 
	{
		String[] strs = str.split(" +");
		
		StringBuilder sb = new StringBuilder();
		
		for(int i=strs.length-1; i>=0; i--)
		{
			sb.append(strs[i]);
			sb.append(" ");
			
		}
		
		return sb.toString().trim();
	}
}