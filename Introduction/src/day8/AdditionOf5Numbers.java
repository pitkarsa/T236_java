package day8;

import java.util.Scanner;

public class AdditionOf5Numbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i=1, sum=0;
		int num;
		while (i <=5) {
			System.out.println("plz enter any no");
			num = sc.nextInt();
			sum = sum + num;
			i++;
		}
		sc.close();
		System.out.println("Total ="+sum);
	}
}
