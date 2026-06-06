package com.Arrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array size");
		int size = sc.nextInt();

		int[] arr = {1,2,3,4,5};
		int[] res = new int[arr.length];

		System.out.println("enter array values");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		int k = 0;
		for (int i = arr.length - 1; i >=0; i--) {
			res[k] = arr[i];
			k++;
		}
		
		System.out.println(Arrays.toString(res));
	}
}
