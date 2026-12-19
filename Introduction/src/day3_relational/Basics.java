package day3_relational;

import java.util.Scanner;

public class Basics {
	public static void main(String[] args) {
		// relational operators and arithmetic operatrs work on numeric data types ( 

		// relational operators (return the boolean): < lt, <= le , > gt, >= ge,  
		// == (eq - equality), != (ne - inequality) 

		//int sum = n1 + n2; // n1, n2 are the operands on which + operator works
		// + concatination operator
		int n1=5, n2=3, n3=5;
		System.out.println(n1 == n2);

		System.out.println(n1 <= n2); // false - 
		System.out.println(n1 <= n3); // true
		System.out.println(n1 == n3); // true
		System.out.println(n1 != n2); // true
		System.out.println(n1 > n2); // true
		System.out.println(n2 >= n3); // false



		int num;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any no");
		num = sc.nextInt(); // -10, 100, 0
		sc.close();

		if(num >= 0) {
			// if / true block
			System.out.println(num + " is positive");
			System.out.println("if block");
		}
		else {
			// else/false block
			System.out.println(num + " is negative");
			System.out.println("else block");
		}

		if(num >= 0)
			System.out.println("positive");
		else
			System.out.println("negative");
		
		// if-else (when we have 2 choices - select any one)


		








	}
}
