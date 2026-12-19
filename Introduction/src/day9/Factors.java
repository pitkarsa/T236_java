package day9;

import java.util.Scanner;

public class Factors {
	// 1. Prime or composite (1 not prime not composite)
	
	// 2. perfect no: 6 --> 1,2,3 (6)
	// addition of all the factors except the no itself,
//	gives same no
	// factors of 6 are 1,2,3,6,
	// 1+2+3 ==> 6
	
	// 3. count prime no between 2 to 50
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter any no");
		int num=sc.nextInt();
		sc.close();		
		
		for(int i=1; i<=num; i++) {
			if(num % i ==0) {
				System.out.println(i+" is a factor of "+num);
			}
			else {
				System.out.println(i+" is NOT a factor of "+num);
			}
		}
		
		
		
		
		
		
		
		
		
		
	}
	
}
