package com.Strings;

import java.util.Arrays;

public class Basics {

	public static void main(String[] args) {

		String s1 = "hello";
		String s2 = "h" + "ello";

		String s3 = new String("hello");

		System.out.println(s1 == s2);
		System.out.println(s1 == s3);
		System.out.println(s2 == s3);

		System.out.println(s1.equals(s3));
		System.out.println(s1.equals(s2));
		
		String s4 = "HeLlo";
		char ch = s4.charAt(3);
		int len = s4.length();
		String l_res = s4.toLowerCase();
		String u_res = s4.toUpperCase();
	    System.out.println(l_res);
	    System.out.println(u_res);
	    
	    char [] ch_arr = s4.toCharArray();
	    System.out.println(ch_arr);
	    Arrays.sort(ch_arr);
	    System.out.println(Arrays.toString(ch_arr));
	    
	    System.out.println(s1 == l_res);
		
	}

}
