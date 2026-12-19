package day1;

import java.util.Scanner;

public class ReactangleArea {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Plz enter the length and breadth of rectangle");
		System.out.println("Only numbers are allowed e.g. 40, 745");
		int length = sc.nextInt();
		int breadth = sc.nextInt();
		
		int area = length*breadth;
		
		System.out.println("Area of rectangle ="+area);
	}
}
