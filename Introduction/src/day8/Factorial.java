package day8;

import java.util.Scanner;

public class Factorial {	
	public static void main(String[] args) {
		/*
		 5! = 5*4*3*2*1
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter any number");
		int num=sc.nextInt();
		sc.close();
		int i=num, fact=1;
		while (i > 1) {
			fact = fact*i;
			i--;
		}
		System.out.println("Factorial of "+num + " is "+fact);		
	}
}
