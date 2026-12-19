package day3_relational;

import java.util.Scanner;

public class ArithmeticOperators {
	public static void main(String[] args) {
		// = assignment operator
		// +, -, *, /, % arithmetic 
		Scanner sc = new Scanner(System.in);
		int accountBalance =10000, depositAmount ;
		System.out.println("plz enter the amount to deposit");
		depositAmount = sc.nextInt();
		
//		accountBalance = accountBalance + depositAmount ;		
		accountBalance += depositAmount ;
		System.out.println("Updated balance = "+accountBalance);
		
		// arithmetic assignment operators OR
		// shorthand operators : +=, -=, *=, /=, %=
	}
}
