package com.Strings;

import java.util.Arrays;

public class Split1{

	public static void main(String[] args) {
		String s = "dhee coding lab";
		String[] arr = s.split(" ");
		String [] res = new String[arr.length] ;
		int k = 0;
		for (int i = arr.length -1 ; i >= 0; i--) {
			res[k++] = arr[i];
		}
		System.out.print(Arrays.toString(res));
	}

}
