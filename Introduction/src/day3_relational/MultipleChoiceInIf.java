package day3_relational;

import java.util.Scanner;

public class MultipleChoiceInIf {
	public static void main(String[] args) {
		int num;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any no");
		num = sc.nextInt(); // -10, 100, 0
		sc.close();
		
		// +ve, -ve, zero
		
		if(num > 0) {
			System.out.println(num+ " is positive");
		}
		else if (num <0) {
			System.out.println(num+" is negative");
		}
		else {
			System.out.println("its a zero");
		}
		
		System.out.println("plz enter ur percentage");
		double perc = sc.nextDouble();
		
		if(perc >= 75.00) System.out.println("Distinction");
		else if(perc >= 60.00) System.out.println("First class");
		else if(perc >= 50.00) System.out.println("Second class");
		else if (perc >= 40.00) System.out.println("Passed");
		else System.out.println("failed");		
	}
}
