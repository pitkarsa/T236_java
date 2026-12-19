package day4;

import java.util.Scanner;

public class LargestOf3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter 3 no");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n3 = sc.nextInt();
		sc.close();
		// we use Logical operators (&& || !), for complex conditions
		// && -> all the individual conditions must be true
		//        to get final result as true
		
		// || -> at least one of all the individual conditions must be true 
		//        to get the final answer as true
		
		// ! -> reversing the entire condition 
		
		if( (n1 > n2) && (n1 > n3) ) {
			System.out.println(n1+" is largest");
		}
		else if ( (n2 > n1) && (n2> n3)) {
			System.out.println(n2 + " is largest");
		}
		else {
			System.out.println(n3+ " is largest");
		}
		
		
	}
}
