package p;

import java.util.Scanner;

public class Swapping_two_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);	
		int a=obj.nextInt();
		int b=obj.nextInt();
		
//		Method-1:
//		a=a+b;
//		b=a-b;
//		a=a-b;
		
//		Method-2:
//		a=a*b;
//		b=a/b;
//		a=a/b;
		
//		Method-3:
//		int c=a;
//		a=b;
//		b=c;
		
//		Method-4:
//		a=a+b-(b=a);
		
//		Method-5:
		b=a+b-(a=b);
		
		System.out.println(a+" "+b);
		
		
		obj.close();

	}

}
