package day4;

import java.util.Scanner;

public class NestedIf {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter 3 no");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n3 = sc.nextInt();
		sc.close();
		
		if(n1 > n2) {
			if(n1 > n3) {
				System.out.println(n1 + " is largest");
			}
			else {
				System.out.println(n3 + " is largest");
			}
		}
		else // n1 is smaller than n2
		{
			if(n2 > n3) {
				System.out.println(n2 + " is largest");
			}
			else {
				System.out.println(n3 + " is largest");
			}
		}
		
	}
}
/*
when we have dependency in condition, we need to use nested if
if ( r1 > 60){
 	if(r2 > 75) {
 		if(r3 >50){
 		
*/