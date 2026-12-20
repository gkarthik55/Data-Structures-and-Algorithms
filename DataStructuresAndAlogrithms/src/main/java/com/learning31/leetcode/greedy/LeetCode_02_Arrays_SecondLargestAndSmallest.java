package com.learning31.leetcode.greedy;


class LeetCode_02_Arrays_SecondLargestAndSmallest
{
	public static void main(String args[]) 
	{
		int arr[] = new int[] {1,2,4,7,7,5};
		
		findSecondLargestAndSmallest(arr);
	}
	
	public static void findSecondLargestAndSmallest(int arr[])
	{
		int length = arr.length;
		
		if(length==1)
		{
			System.out.println("-1");
			return;
		}

		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		int smallest = Integer.MAX_VALUE;
		int secondSmallest = Integer.MAX_VALUE;
		
		for(int i=0; i<length; i++)
		{
			if(arr[i]>largest)
			{
				secondLargest = largest; // Setting Previous Largest Value
				largest = arr[i];
			}
			
			if(arr[i]>secondLargest && arr[i]<largest)
			{
				secondLargest = arr[i]; // Setting Second Largest Value
			}
		
			if(arr[i]<smallest)
			{
				secondSmallest = smallest;
				smallest = arr[i];
			}
			
			if(arr[i]<secondSmallest && arr[i]>smallest)
			{
				secondSmallest = arr[i];
			}
		}
		
		//System.out.println("Largest Element is "+largest);
		System.out.println("Second Largest Element is "+secondLargest);
		
		//System.out.println("Smallest Element is "+smallest);
		System.out.println("Second Smallest Element is "+secondSmallest);
	}
}