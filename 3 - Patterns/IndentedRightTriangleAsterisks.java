package com.pattern;

public class IndentedRightTriangleAsterisks {
	public static void main(String[] args) {
		int rows =5;
for(int i=1;i<=5;i++) {
for(int j=1;j<=i;j++) {
System.out.print((char)(j+64)+" ");
}
System.out.println();
}
	}
}
