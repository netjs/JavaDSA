package com.netjstech.twopointer;

import java.util.Arrays;

public class ReverseArray {
	// Reversing using a new array
	public static int[] reverseArray(int[] arr) {
		int n = arr.length;
		int[] temp = new int[n];
		for(int i = 0; i < n; i++) {
			temp[i] = arr[n - i - 1];
		}
		return temp;
	}
	
	// Reverse array in-place
	public static void reverseArrayInPlace(int[] arr) {
		// pointers
		int left = 0;
		int right = arr.length - 1;
		
		while(left < right) {
			// swap the elements pointed by pointers
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			// increment left pointer
			left++;
			// decrement right pointer
			right--;
		}

	}
	
	
	public static void main(String[] args) {
		int[] arr = {1, 5, 11, 2, 4, 5};
		
		//int[] arr = {-11, 55, 11, 2, 4, 5, 0, 18};
		reverseArrayInPlace(arr);
		
		System.out.println("Reversed Array: " + Arrays.toString(arr));

	}

}
