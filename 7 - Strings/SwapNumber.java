package com.Strings;

public class SwapNumber {

		public static String swapSpace(String s) {

			String res = " ";
			for (int i = 0; i < s.length(); i++) {
				char ch = s.charAt(i);

				if (ch >= 65 && ch <= 96) {
					int new_asci = ch + 32;
					char new_ch = (char) (new_asci);
					res += new_ch;
				} 
				else if (ch >= 97 && ch <= 122) {
					int new_asci = ch - 32;
					char new_ch = (char) (new_asci);
					res += new_ch;
				} 
				else if (ch == 32) {
					
				}
				else if(Character.isDigit(ch)) {
					res += "@";
				}
				else {
					res += " ";
				}
			}
			return res;
		}

		public static void main(String[] args) {

			String s = "99AbC @De";
			System.out.println(swapSpace(s));
		}
	}

