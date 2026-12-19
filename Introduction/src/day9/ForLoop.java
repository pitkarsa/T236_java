package day9;

import java.util.Scanner;

public class ForLoop {
	public static void main(String[] args) {
		int i;
		//		for(i=10; i> 5;i--) {
		//			System.out.println(i);
		//		}
		//		
		//		char ch;
		//		for(ch='a'; ch<='d';ch++) // a - 65
		//		{
		//			System.out.println(ch);
		//		}
		//		
		//		// e to a
		//		for(ch='e'; ch >= 'a'; ch--) {
		//			System.out.println(ch);
		//		}
		//		
		//		for(;;) {
		//			System.out.println("hi");
		//		}
		//		while(true) {
		//			System.out.println("hello");
		//		}
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter any no");
		int num=sc.nextInt();
		int j;
		for(j=1; j<=5;j++) ;// empty for loop		
		// j=1,2,3,4,5 - does nothing as loop body is empty
		//at j=6, loop terminates
		
			System.out.println(j); //6
			
			
		for(int k=1; k<=5; k++) ;
		System.out.println(k); //compilation error
		
		// 12345
		// 6
		// 1
		// compilation failed
		
		System.out.println(j);	
			
	}// end of main
}











