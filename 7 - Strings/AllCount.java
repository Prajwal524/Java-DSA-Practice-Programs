package com.Strings;

public class AllCount {
	
	public static void allcount(String s) {
		
		int digitCount=0;
		int vowelsCount=0;
		int consonantsCount=0;
		int spaceCount=0;
		int specialCount=0;
		
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			
			if(Character.isDigit(ch)) {
				digitCount++;
				continue; // continue the excecution
			}
			
			if(ch == ' ' || ch ==32) {
				spaceCount++;
				continue;   // continue the excecution
			}
			
			if(ch>=65 && ch<=90 || ch>=97 && ch<=122) {
				if (ch == 'a' || ch == 'e' || ch == 'o' || ch == 'i' || ch == 'u' || ch == 'A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
					vowelsCount++;
				}
				else {
					consonantsCount++;
				}
			}
			else {
				specialCount++;
			}
		}
		
		System.out.println("Digit : " +digitCount);
		System.out.println("Space : " +spaceCount);
		System.out.println("Special char : " +specialCount);
		System.out.println("Vowels : " +vowelsCount);
		System.out.println("Consonants : " +consonantsCount);
	}

	public static void main(String[] args) {
		
		String s = "@HellO #99";
		allcount(s);
		
	}

}
