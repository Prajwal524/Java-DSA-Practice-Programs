package com.condition;

public class IfElseLadder {
	public static void main(String[] args) {
		int per = 86;
		if(per>=85) {
			System.out.println("distinction");
		}
		else if(per>=60) {
			System.out.println("first class");
		}
		else if(per>=40) {
			System.out.println("second class");
		}
		else if(per>=35) {
			System.out.println("just pass");
		}
		else {
			System.out.println("fail");
		}
	}
}
