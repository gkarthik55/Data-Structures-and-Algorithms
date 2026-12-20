package com.learning.leetcode;

class LeetCode_001_Arrays_SetMatrixZero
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
    	
    	for(int i=0; i<rowLength; i++)
    	{
    		for(int j=0; j<colLength; j++)
    		{
    			if(matrix[i][j] == 0)
    			{
    				markRow(matrix, i);
    				markColumn(matrix, j);
    			}
    		}
    	}
    	
    	markZero(matrix);
    	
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
    
    public static void markRow(int[][] matrix, int i) 
    {
    	int colLength = matrix[0].length;
    	
    	for(int j=0; j<colLength; j++)
    	{
    		if(matrix[i][j] != 0)
    		{
    			matrix[i][j] = -1; // Introduce -1
    		}
    	}
    }
    
    public static void markColumn(int[][] matrix, int j) 
    {
    	int rowLength = matrix.length;
    	
    	for(int i=0; i<rowLength; i++)
    	{
    		if(matrix[i][j] != 0)
    		{
    			matrix[i][j] = -1; // Introduce -1 
    		}
    	}
    }
    
    public static void markZero(int[][] matrix) 
    {
    	int rowLength = matrix.length;
    	int colLength = matrix[0].length;
    	
    	for(int i=0; i<rowLength; i++)
    	{
    		for(int j=0; j<colLength; j++)
    		{
    			if(matrix[i][j] == -1)
    			{
    				matrix[i][j] = 0;
    			}
    		}
    	}
    }
}