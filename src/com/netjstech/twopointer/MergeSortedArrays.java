package com.netjstech.twopointer;

import java.util.Arrays;

/**
 * Merge sorted arrays by creating a new array
 * Two Pointers
 */
public class MergeSortedArrays {
	
	public static int[] merge(int[] arr1, int[] arr2) {
		int arr1Length = arr1.length;
		int arr2Length = arr2.length;

		
		int[] result = new int[arr1Length + arr2Length];
		
		int i = 0;
		int j = 0;
		
		int k = 0;
		
		while(i < arr1Length && j < arr2Length) {
			if(arr1[i] <= arr2[j]) {
				result[k] = arr1[i];
				k++;
				i++;
			}else {
				result[k++] = arr2[j++];
			}
		}
		
		// if elements left in arr1
		while(i < arr1Length) {
			result[k++] = arr1[i++];
		}
		// if elements left in arr2
		while(j < arr2Length) {
			result[k++] = arr2[j++];
		}
		  
		return result;
	}
	
	public static void main(String[] args) {
//	    int[] arr1 = {2, 4, 4, 8};
//	    int[] arr2 = {1, 4, 5, 9};
	    
	    int[] arr1 = {1, 2, 7};
	    int[] arr2 = {3, 4, 5, 6};
	    
	    int[] merged = merge(arr1, arr2);
	    System.out.println("Merged sorted array: " + Arrays.toString(merged));

	}

}
