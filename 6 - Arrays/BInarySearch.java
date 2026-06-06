package com.Arrays;

public class BInarySearch {

	public static int binarySearch(int[] arr, int key) {
		int left = 0;
		int right = arr.length - 1;

		while (left <= right) {
			int mid = left + (right - left) / 2;

			if (arr[mid] == key) {
				return mid;
			} 
			else if (key < arr[mid]) {
				right = mid - 1;
			} 
			else {
				left = mid + 1;
			}
		}
		return -1;
	}

	public static void main(String[] args) {

		int[] arr = { 2, 14, 45, 67, 89, 90 };
		int key = 999;

		System.out.println(binarySearch(arr, key));

	}

}
