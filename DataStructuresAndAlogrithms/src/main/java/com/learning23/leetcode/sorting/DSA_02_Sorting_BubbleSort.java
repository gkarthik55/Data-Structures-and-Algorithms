package com.learning23.leetcode.sorting;

class DSA_02_Sorting_BubbleSort
{
	public static void main(String args[]) 
	{
		int elements[] = {12,5,43,8,10,2};
		
		BubbleSort(elements);
	}
	
	public static void BubbleSort(int elementsArr[])
	{
		System.out.println("Elements before Sorting");
		for(int element : elementsArr)
		{
			System.out.print(element+" ");
		}
		
		//Sorting the Elements.
		int length = elementsArr.length;
		int temp = 0;
		
		for(int i=0; i<length; i++)
		{
			for(int j=0; j<length-i-1; j++)
			{
				if(elementsArr[j] > elementsArr[j+1])
				{
					//Swap it
					temp = elementsArr[j];
					elementsArr[j] = elementsArr[j+1];
					elementsArr[j+1] = temp;
				}
			}
		}
		
		System.out.println("\nElements after Sorting");
		for(int element : elementsArr)
		{
			System.out.print(element+" ");
		}
	}
}