package day2;

import java.util.Scanner;

public class CircleArea {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Plz enter the radius");
		double radius = sc.nextDouble();
		double PI = 3.1428;
		sc.close();
		
		double area = PI*radius*radius;
		System.out.println("Area of circle "+area);
	}
}
