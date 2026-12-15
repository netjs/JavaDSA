package com.netjstech.twopointer;

//Remove Duplicate Elements from a Sorted Array (Leetcode 26)
public class RemoveDuplicate {
	
	public static int removeDuplicates(int[] nums) {
		
		// slow pointer
		int k = 1;
		
		for(int i = 1; i < nums.length; i++) {
			if(nums[i] != nums[i - 1]) {
				nums[k++] = nums[i];
			}
		}
		return k;
	}
	
	public static void main(String[] args) {
	    //int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
	    
		//int[] nums = {1, 2, 3, 4, 5};
	    int[] nums = {6, 6, 7, 7, 8, 8, 9, 9, 10};
	    
	    int k = removeDuplicates(nums);
	    
	    System.out.println("Unique elements: ");
	    for(int i = 0; i < k; i++) {
	    		System.out.print(nums[i] + " ");
	    }

	}

}
