package com.Arrays;

import java.util.Arrays;

public class MergeSort {

	public static int[] divide(int[] arr) { // { 32, 19, 17, 15, 6, 4, 5, 2 };
		if (arr.length == 1) {
			return arr;
		}

		int mid = arr.length / 2; // 8 / 2 = 4 2/2 = 1
		int left[] = new int[mid]; // left[4]  left [ 32, 19, 17, 15] 
		int right[] = new int[arr.length - mid]; // right [4]  right [6,4, 5,2 ]

		for (int i = 0; i < mid; i++) { 
			left[i] = arr[i];
		}

		for (int i = mid; i < arr.length; i++) {  
			right[i - mid] = arr[i];
		}

		left = divide(left);
		right = divide(right);

		return merge(left, right, arr);
	}
	

	public static int[] merge(int[] arr1, int[] arr2, int[] res) {

		int i = 0;
		int j = 0;
		int k = 0;

		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] < arr2[j]) {
				res[k++] = arr1[i++];

			} 
			else {
				res[k++] = arr2[j++];
			}
		}

		while (i < arr1.length) {
			res[k++] = arr1[i++];
		}

		while (j < arr2.length) {
			res[k++] = arr2[j++];
		}
		
		return res;
	}

	public static void main(String[] args) {

		int[] arr = { 6, 4, 5, 2 ,32, 19, 17, 15};   

		int [] res = divide(arr);

		System.out.println(Arrays.toString(res));

	}

}
