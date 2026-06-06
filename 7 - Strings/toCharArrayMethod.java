package com.Strings;

import java.util.Arrays;

public class toCharArrayMethod {
	
	public static char [] charArray(String s) {
		
		char [] arr = new char[s.length()];
		
		for(int i=0;i<s.length();i++) {
			arr[i] = s.charAt(i);
		}
		return arr;
		
	}

	public static void main(String[] args) {
		
		String s = "hello";
		
		char [] res = charArray(s);
		System.out.println(res);
		System.out.println(Arrays.toString(res));
		
	}

}
