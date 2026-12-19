package day7;

import java.util.Scanner;

public class MiniCalculator_MenuDriven {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice =0,num1=0, num2=0,result;
		do {
			System.out.println("====== arithmetic operations =======");
			System.out.println("1.Addition \n2.Subtraction\n3.Multiplication\n4.Division\n5.Exit");
			System.out.println("Plz enter your choice");
			choice = sc.nextInt(); // 2
			if(choice<5) {
				System.out.println("plz enter two no:");
				num1 = sc.nextInt();
				num2 = sc.nextInt();
			}
			switch(choice) {
			case 1:
				result=num1+num2;
				System.out.println("Addition result is "+result);
				break;
			case 2:
				result=num1-num2;
				System.out.println("Subtraction result is "+result);
				break;
			case 3:
				result=num1*num2;
				System.out.println("Multiplication result is "+result);
				break;
			case 4:
				if (num2==0)
					System.err.println("Can not divide by zero !!");
				else {
					result=num1/num2;
					System.out.println("Division result is "+result);
				}
				break;
			case 5:
				System.out.println("Thank you for using Mini Calculator App !!");
				System.exit(0);// closing the app
			default:
				System.err.println("please enter the valid choice between 1 to 5");
			}
		} while(choice <=5);
		sc.close();
		System.out.println("Something went wrong.. closing the application");
	}
}
