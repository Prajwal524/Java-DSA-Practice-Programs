package com.Arrays;

public class MinElement {

		public static int minElement(int arr[]) {
			int min_val = arr[0]; // Integer.MAX_VALUE
			for (int i = 0; i < arr.length; i++) {
				int cur_val = arr[i];
				if (cur_val < min_val) {
					min_val = cur_val;
				}
			}
			return min_val;
		}

		public static void main(String[] args) {
			int arr[] = { -10, -39, -389, 16, 37, 90 };
			int res = minElement(arr);
			System.out.println(res);

		}

	}
