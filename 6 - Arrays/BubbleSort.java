package com.Arrays;

import java.util.Arrays;

public class BubbleSort {

	public static int[] bubblesort(int[] arr) {

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		return arr;
	}

	public static void main(String[] args) {

		int[] arr = { 89, 78, 67, 56, 45, 34 };
		int[] res = bubblesort(arr);
		System.out.println(Arrays.toString(arr));

	}

}
