package day5;

import java.util.Scanner;

public class DayOfWeek {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter the day no of week(1 to 7)");
		int day = sc.nextInt();
		sc.close();
		double perc=87.65;
		
		switch(day) // integral values, char, String
		// switch case can't be used for float/double
		{
			case 1: // if (day==1)
				System.out.println("Monday");
				break;
			case 2: 
				System.out.println("Tuesday");
				break;
			case 3: 
				System.out.println("Wednesday");
				break;
			case 4: 
				System.out.println("Thursday");
				break;
			case 5: 
				System.out.println("Friday");
				break;
			case 6: 
				System.out.println("Saturday");
				break;
			case 7: 
				System.out.println("Sunday");
				break;
			default:
				System.out.println("plz enter the valid no between 1 to 7");
		}
		
		char ch = 'w';
		switch(ch) {
		case 'a','A','e','E','i','I','o','O','u','U':
			System.out.println("its a vowel");
			break;
		default:
			System.out.println("its not a vowel");
		}
		
		String str = "Hi";
		switch(str) {
		case "Hi":
			System.out.println("Hello");
			break;
		case "GM":
			System.out.println("GM");
			break;
		}
	}
}
