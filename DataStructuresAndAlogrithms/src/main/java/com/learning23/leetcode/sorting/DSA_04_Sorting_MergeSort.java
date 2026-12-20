package com.learning23.leetcode.sorting;

class DSA_04_Sorting_MergeSort
{
	public static void main(String args[]) 
	{
		int elements[] = {8,5,9,1,6,7};
		
		performMergeSort(elements);
	}
	
	public static void performMergeSort(int elementsArr[])
	{
		System.out.println("Elements before Sorting");
		for(int element : elementsArr)
		{
			System.out.print(element+" ");
		}
		
		divideAndConquer(elementsArr, 0, elementsArr.length-1);
		
		System.out.println("\nElements after Sorting");
		for(int element : elementsArr)
		{
			System.out.print(element+" ");
		}
	}
	
	public static void divideAndConquer(int elementsArr[], int begin, int end)
	{
		if(begin<end)
		{
			int mid = (begin+end)/2;
			
			//First Half
			divideAndConquer(elementsArr, begin, mid);
			
			//Second Half
			divideAndConquer(elementsArr, mid+1, end);
			
			performMerge(elementsArr, begin, mid, end);
		}
	}
	
	public static void performMerge(int elementsArr[], int begin, int mid, int end)
	{
		int leftSize = mid - begin + 1; 
		int rightSize = end - mid; 
		
		int leftArray[] =new int[leftSize];
		int rightArray[] =new int[rightSize];
		
		//Copy the Left and Right Array elements.
		for(int i=0; i<leftSize; ++i)
		{
			leftArray[i] = elementsArr[begin+i];
		}
		
		for(int j=0; j<rightSize; ++j)
		{
			rightArray[j] = elementsArr[mid+1+j];
		}
		
		//Now start the comparison and merge. 
		int i=0, j=0; //i for leftArray and j for rightArray
		int k=begin; // k for newArray
		
		while(i<leftSize && j<rightSize)
		{
			if(leftArray[i] <= rightArray[j])
			{
				elementsArr[k] = leftArray[i];
				i++; // Move to next element.
			}
			else
			{
				elementsArr[k] = rightArray[j];
				j++; // Move to next element.
			}
			k++;
		}	
		
		//Now Copy the remaining LeftArray.
		while(i<leftSize)
		{
			elementsArr[k] = leftArray[i];
			i++;
			k++;
		}
			
		//Now Copy the remaining RightArray.
		while(j<rightSize)
		{
			elementsArr[k] = rightArray[j];
			j++;
			k++;
		}
		
	}
}