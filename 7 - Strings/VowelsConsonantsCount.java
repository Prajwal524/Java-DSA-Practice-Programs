package com.Strings;

import java.io.ObjectInputStream.GetField;

public class VowelsConsonantsCount {

	public static void get_count(String s) {
		int v_count = 0;
		int c_count = 0;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'o' || ch == 'i' || ch == 'u') {
				v_count++;
			} 
			else {
				c_count++;
			}
		}
		System.out.println(v_count);
		System.out.println(c_count);

	}

	public static void main(String[] args) {
		String s = "prajwal";
		get_count(s);
		
	}

}
