package com.netjstech.array;

// Find duplicate in N+1 Array - Leetcode 287
public class DuplicateNumber {
	
	public static int findDuplicate(int[] nums) {
		// initialize pointers
		int slow = nums[0];
		int fast = nums[0];
		
		//1. detect cycle
		do {
			slow = nums[slow];
			System.out.println("slow " + slow);
			fast = nums[nums[fast]];
			System.out.println("fast " + fast);
			
		}while(slow != fast);
		System.out.println("OUT ");
		System.out.println("slow " + slow);
		System.out.println("fast " + fast);
		slow = nums[0];
		
		//2. Find entrance to the cycle
		while(slow != fast) {
			slow = nums[slow];
			fast = nums[fast];
		}
		return slow;
		
		  
	}

	public static void main(String[] args) {
		//int[] nums = { 2, 3, 4, 2, 1 };
		
		int[] nums = {1, 6, 3, 4, 5, 2, 2};
		
		int duplicate = findDuplicate(nums);
	    System.out.println("Duplicate Number: " + duplicate);

	}

}
