package p;

import java.util.Scanner;

public class Fibonacci_Number {

	public static void main(String[] args) {

		Scanner obj=new Scanner(System.in);	
		int n=obj.nextInt();
		int a=1,b=1,c=0,d=0;
		if(n==0)
		{
			System.out.println(n+" is Fibonacci number");
		}
		else 
		{
			for(int i=0;i<=n;i++)
			{
				c=a+b;
				a=b;
				b=c;
				if(a==n)
				{
					System.out.println(n+" is Fibonacci number");
					d++;
					break;
				}
			}
			if(d==0)
			{
				System.out.println(n+" is Not Fibonacci number");

			}
		}
		
		obj.close();
	}

}
