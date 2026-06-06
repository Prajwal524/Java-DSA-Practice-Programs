package com.Arrays;

public class AvgOfEven {

	public static void main(String[] args) {
		int [] arr = {24,23,34,45,56,67,76,89,98};
		int sum = 0;
		int count= 0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] % 2 == 0) {
				sum += arr[i];
				count = count + 1;
			}
		}
		
		System.out.println("Avg of array elements is "+ (double)(sum/count));
	}

}
