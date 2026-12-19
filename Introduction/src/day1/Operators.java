package day1;

public class Operators {
	public static void main(String[] args) {
		// Assignment operator =
		// works from right to left
		
		int num = 10;
		int square ;
		square = num*num;
//		num*num = square ; invalid stmt
		
		System.out.println(num + " square is "+ square);
		
		// arithmetic operators : +, -, *, /, % (mod - returns a remainder)
		int num1 = 7, num2 = 10;
		int add = num1 + num2;
		System.out.println("ADdition is "+add);
		
		// division -> 
		int div = num1 / num2; // evaluation 7/10 ==> 0.7 (int answer is 0)
		double division = num1/ num2; // 0.0
		System.out.println(div + " "+division);
		
		double d = num2 /num1; // 1.42... (int answer is 1)
		// d = 1.0
		
		double intDiv = 10/7 ;
		double exactDiv = 10.0/7; // or 10/7.0 ==> java calculates 10.0 / 7.0
		
		//in any calculation, if there is mixture of data types
		// then java converts (type casting/ type conversion) of every value 
		// in to a single data type
		
		
		byte b = 10;
		short s= 100;
		int i =10000;
		
		int intVal = b; // widening 
		byte byteVal = (byte)i; // narrowing 
		
		
		
		double total = b+s+i; // all values will be temporarily convrted to int
		// b+s+i will be the int 10110
		// total is 10110.0
		
		// long : 80000000000000 , can be stored in double/ float 8*10^11
		
		// byte - short - int - long - float - double 
		// char - int - long - float- double
		// ----> widening is implicit 
		
		// <---- narrowing has to be handled by the developer
		// narrowing is explicit
		
		int data = 1000000000;
		byte byteData = (byte)data; // narrowing - explicit conversion
		long longData = data; // widening
		double doubleData = data; // widening
		
		double percent = 89.45;
		int perc = (int)percent; // narrowing
		
		int n1 = 10000, n2 =90000;
		short addition = (short) (n1 + n2);
		int intAnswer = n1+n2; 
		
		
		
		
		
		
		
		
		
		
		
	}
}
