package day2;

import java.util.Scanner;

public class PercentageCalculation {
	// percentage =  math+chem+phy *100/300
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter marks in phy, chem and maths");
		int phy = sc.nextInt();
		int chem = sc.nextInt();
		int maths = sc.nextInt();
		sc.close();
		
		// BODMAS
		double percenatge = (phy+maths+ chem) * 100 /300.0 ;
		System.out.println("Percenatge is "+percenatge);
	}
}
