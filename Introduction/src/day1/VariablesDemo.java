package day1;

public class VariablesDemo {
	public static void main(String[] args) {
		// single line comments
		/*
		 multi line
		 comment
		 */
		/*
		 rules: 
space is not allowed, keywords not allowed
special symbols _
digits are allowed from second place.. cant start with digit
    (num1, n1, ...)

naming conventions:

1. variables  : firstName, dateOfBirth, name
   camelCase
2. method names: showData(), getMessage(), calculate(),print()
   camelCase
3. class name/ interface names : StudentData, LibraryMgmtApp 
   PascalCase
4. constant : PI = 3.14, RATE_OF_INTEREST = 7.25
5. package: day1,  basics_of_array, com.itvedant.wingz
   all.small
		 */
		
//		Varibale declarations
		// dataType variableName ;
		int num; // it doesnt have any value
		int data = 100 ;
		
		byte rollNo = 10;
		short marks = 1000;
		int enrollmentNo = 100000000;
		long adharCardNo = 1111222233334L;
		
		float percentage = 78.45F;
		double salary = 9999999999999999999.9999999;
		
		char division = 'A';
		boolean graduated = true;
//		System.out.println(num);	error	
		System.out.println("Hello world!!!");
		System.out.println("Welcome to Java");
		System.out.println("Roll no is: "+rollNo);
		
		
	}
}
