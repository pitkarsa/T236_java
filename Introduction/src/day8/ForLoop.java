package day8;

public class ForLoop {
	public static void main(String[] args) {
//		int i;
//		for( i=1; i<=5; i++) {
//			System.out.println("inside loop i="+i);
//		}
//		System.out.println("outside loop i="+i);
//		System.out.println("loop terminated at i="+i);
//		
		// display all even no between 10 to 1
		// 10 8 6 4 2
		for(int i=10; i >=1; i-- ) {
			if(i%2 ==0) {
				System.out.println(i+" is even");
			}
			else {
				System.out.println("else"+i);
			}
		}
		
		for(int j=10; j>=1; j= j-2) {
			System.out.println(j);
		}
		
		// fibonacci -->
//		0,1, 1,2, 3, 5, 8, 13, 21, 34,  , 89 
		
		
		
		
		
		
		
		
		/*
		  i =1 --> initialize i (once)
		  
		  i <= 5 ? true
		     Sop (i) --> 1
		  
		 */
	}
}
