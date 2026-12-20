package com.learning.leetcode;

class LeetCode_002_Arrays_SetMatrixZero2
{
	public static void main(String args[]) 
	{
		int matrix[][] = 
			{{0,1,2,0},
			 {3,4,5,2},
			 {1,3,1,5}};
		
		performSetMatrixZero(matrix);
	}
	
    public static void performSetMatrixZero(int[][] matrix) 
    {
    	int rowLength = matrix.length;
    	int colLength = matrix[0].length;
    	
    	int columnArr[] = new int[colLength];
    	int rowArr[] = new int[rowLength];
    	
    	//Maintain both rowArr and columnArr. 
    	for(int i=0; i<rowLength; i++)
    	{
    		for(int j=0; j<colLength; j++)
    		{
    			if(matrix[i][j] == 0)
    			{
    				rowArr[i] = -1;
    				columnArr[j] = -1;
    			}
    		}
    	}
    	
    	//Now iterate and mark it as zero.
    	for(int i=0; i<rowLength; i++)
    	{
    		for(int j=0; j<colLength; j++)
    		{
    			if(rowArr[i] == -1 || columnArr[j] == -1)
    			{
    				matrix[i][j] = 0;
    			}
    		}
    	}
    	
    	System.out.println("Array after performing set matrix zero:");
    	for(int i=0; i<rowLength; i++)
    	{
    		for(int j=0; j<colLength; j++)
    		{
    			System.out.print(matrix[i][j]+" ");
    		}
    		System.out.println(" ");
    	}
    }
}