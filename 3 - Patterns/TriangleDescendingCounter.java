package com.pattern;

public class TriangleDescendingCounter {
	public static void main(String[] args) {
		int rows = 5;         // B0TH SIDE TRIANGLE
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
for (int i = rows-1; i >=1; i--) {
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
