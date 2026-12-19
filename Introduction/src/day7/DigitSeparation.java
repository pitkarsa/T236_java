package day7;

import java.util.Scanner;

public class DigitSeparation {
	public static void main(String[] args) {
		/*
		 while - digit separation case study
   e.g.no is      275    --separated digits--> 5, 7, 2


num =275
	int digit = num%10 ==> 5
	num = num/10 ==> 27
num=27
 	digit = num%10 ==> 7
        num = num/10 ==> 2
num=2
        digit = num%10   ==> 2
	num = num/10 ===> 0
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter any no");
		int num=sc.nextInt();
		sc.close();
		int digit, reverse=0;
		int temp = num; 

		while(num !=0 ) {
			digit = num%10;
			System.out.println("digit="+digit);
			num /= 10; 
			reverse=reverse*10 + digit;
		}		
		System.out.println(reverse + " is the reverse of num");
		// System.out.println("num="+num); //0
		if (reverse == temp) 
		{
			System.out.println("Palindrome no");
		}
		else {
			System.out.println("Not a Palindrome no");
		}
	}
}
