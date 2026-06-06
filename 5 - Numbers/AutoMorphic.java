package com.Numbers;

public class AutoMorphic {

	public static boolean automorph(int num, int sqrNum) {

		int temp = num; 

		while (temp != 0) {

			if ((temp % 10) != (sqrNum % 10)) {
				return false;
			}

			temp /= 10;
			sqrNum /= 10;
		}
		return true;
	}

	public static void main(String[] args) {

		int num = 25;
		int sqrNum = num * num;
		System.out.println(automorph(num, sqrNum));
	}
}