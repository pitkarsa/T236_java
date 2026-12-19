package day4;

import java.util.Scanner;

public class DivisibilityTest {
	// check if the entered no is a multiple of 3 or 5 or both
	// case studies
	// 15 --> m of 3 and 5
	// 6 --> m of 3
	// 10 --> m of 5

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter any no");
		int num = sc.nextInt();
		sc.close();

		/*
		  if ( num % 3 == 0 && num%5 == 0) {
		 
			System.out.println("multiple of 3 and 5");
		}
		else if (num % 3 ==0) {
			System.out.println("multiple of 3 ");
		}
		else if (num % 5 ==0) {
			System.out.println("multiple of 5");
		}
//		else {
//			System.out.println("not a multiple of 3 or 5");
//		}

 */
		// 6 , 10, 15
		if ( (num%3==0)|| (num%5==0)) {
			System.out.println("no is divisible by 3 or 5 or both");
		}
		// 7, 8, 11
		if ( !((num%3==0)|| (num%5==0)) ) {
			System.out.println("no is not divisible by 3 or 5 ");
		}
		
		
	}
}


