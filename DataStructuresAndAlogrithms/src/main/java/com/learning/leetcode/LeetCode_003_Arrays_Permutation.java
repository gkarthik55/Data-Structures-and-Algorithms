package com.learning.leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class LeetCode_003_Arrays_Permutation
{
	public static void main(String args[]) 
	{
        int[] nums = {1, 2, 3};
        
        List<List<Integer>> result = new ArrayList<>();
        
        List<Integer> arrayList = new ArrayList<>();
        Map<Integer, Integer> mapForElements = new HashMap<>();
        
        performPermutation(nums, arrayList, mapForElements, result);
        
        System.out.println(result);
	}
   
    public static void performPermutation(int[] nums, List<Integer> arrayList, Map<Integer, Integer> mapForElements, List<List<Integer>> result) 
    {
    	int length = nums.length;
    	
    	//Base condition when all the values are added to arrayList.
    	if(arrayList.size() == length)
    	{
    		result.add(new ArrayList<Integer>(arrayList));
    		return; //Point to be noted.
    	}
    	
    	//Backtracking Logic and Recursion.
    	for(int i=0; i<length; i++)
    	{
    		if(mapForElements.get(i) == null)//Check if the Element is not marked.
    		{
    			mapForElements.put(i, 1);
    			arrayList.add(nums[i]);
    			
    			//Recursion
    			performPermutation(nums,arrayList,mapForElements,result);
    			
    			arrayList.remove(arrayList.size()-1); //Remove from ArrayList.
    			mapForElements.remove(i); //Remove from Map.
    		}
    	}
    
    }
}