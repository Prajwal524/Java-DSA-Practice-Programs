package com.pattern;

public class ComplexGeometricCrossPattern {
	public static void main(String[] args) {
		int rows = 5;
int k = 0;
for (int i = 1; i <= rows; i++) {
for (int j = 1; j <= i; j++) {
System.out.print(k + " ");
k++;
if (k > 4) {
k = 0;
}
}
System.out.println();
}
	}
}
