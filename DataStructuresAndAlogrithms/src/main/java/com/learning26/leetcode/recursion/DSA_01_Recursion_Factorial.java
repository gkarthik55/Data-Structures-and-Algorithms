package com.learning26.leetcode.recursion;

class DSA_01_Recursion_Factorial
{
	public static void main(String args[]) 
	{
		int num = 3;
		int result = factorial(num);
		
		System.out.println("Factorial of a Number :"+result);
	}
	
	public static int factorial(int num)
	{
		if(num == 0)
			return 1;
		else
			return num * factorial(num-1);	
	}
}