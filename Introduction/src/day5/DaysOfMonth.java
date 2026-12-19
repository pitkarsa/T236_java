package day5;

import java.util.Scanner;

public class DaysOfMonth {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter the month no (1 to 12)");
		int monthNo = sc.nextInt();
		sc.close();
		
		switch(monthNo) {
		case 1,3,5,7,8,10,12:
			System.out.println("31 days");
			break;
		case 2:
			System.out.println("28 or 29 days");
			break;
		case 4,6,9,11:
			System.out.println("30 days");
			break;
		default: System.out.println("plz enter the valid month no");
			
		}
		
		
	}
}
