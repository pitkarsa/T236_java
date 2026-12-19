package day4;

import java.util.Scanner;

public class EvenOdd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// no which are divisible by 2 are even
		System.out.println("plz enter any no");
		int num = sc.nextInt();
		sc.close();
		
		if (num %2 == 0) {
			// num is a multiple of 2
			// num is divisible by 2
			System.out.println("even no");
		}
		else {
			System.out.println("odd no");
		}
				
	}
}
