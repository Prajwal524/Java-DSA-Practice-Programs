package com.Strings;

public class Task1 {

	public static void main(String[] args) {

		String s = "ABDEF";
		String new_str = " ";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			new_str = (char)(ch+1) + new_str ;
		}
		System.out.println(new_str);
	}

}

//bubble sort , comparing two arrays , convert to lowercase