package com.pattern;

public class DiamondTriangleFullNumbers {
	public static void main(String[] args) {
		int rows = 5;         // TRIANGLE
for (int i = 1; i <= rows; i++) {
for (int k = 1; k <= rows - i; k++) {
System.out.print(" "+" ");
}
for (int j = 1; j <= i; j++) {
System.out.print("*" + " ");
}
for (int j = 1; j <= i - 1; j++) {
System.out.print("*" + " ");
}
System.out.println();
}
	}
}
