package day1;

import java.util.Scanner;

public class Inputs {
	public static void main(String[] args) {
		// accepting user inputs
		Scanner sc = new Scanner(System.in);
		
//		System.out.println("Plz enter first no");
//		int n1 = sc.nextInt();
//		System.out.println("plz enter second no");
//		int n2 = sc.nextInt();
		
		System.out.println("Plz enter two numbers");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		sc.close();
		
		int total = n1 + n2;
		System.out.println("Total ="+total);
		
		
	}
}
