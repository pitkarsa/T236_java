package day6;

public class Loop4 {
	public static void main(String[] args) {
		// 11 to 20 LOOP
		/* 
		 3 ==> multiple of 3
		 5 ==> multiple of 5
		 3 & 5 ==> multiple of 3 n 5
		 others.. not a multiple of 3 or 5
		 */
		 
		 int i=11;
		 while(i <=20) {
			 if(i %3==0 && i%5 ==0)
				 System.out.println(i+" multiple of 3 and 5");
			 else if(i%5 ==0)
				 System.out.println(i+" multiple of 5");
			 else if(i %3==0 )
				 System.out.println(i+" multiple of 3");
			 else
				 System.out.println(i+" not a multiple of 3 or 5");
			 i++;
		 }
	}
}
