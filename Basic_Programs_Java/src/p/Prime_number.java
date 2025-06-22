package p;

import java.util.Scanner;

public class Prime_number {

	public static void main(String[] args) {
		
		Scanner obj=new Scanner(System.in);	
		int n=obj.nextInt();
		int count=0;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
				count++;
		}
		if(count>0)
		{			
			System.out.println("not a prime");
		}
		else {
			System.out.println("prime");
		}
		
		obj.close();

	}

}
