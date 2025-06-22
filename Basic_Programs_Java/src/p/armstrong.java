package p;

import java.util.Scanner;

public class armstrong {

	public static void main(String[] args) 
	{
		Scanner obj=new Scanner(System.in);
		int n=obj.nextInt();
		int temp=n;
		int rev=0;
		int c=0;
		while(temp>0)
		{
			temp=temp/10;
			c++;
		}
		temp=n;
		while (temp>0)
		{
			int k=temp%10;
			rev=(int) (rev+Math.pow(k, c));
			temp=temp/10;
		}
		if(n==rev)
		{
			System.out.println(n+" is an ARMSTRONG Number");
		}
		else {
			System.out.println("Not an ARMSTRONG Number");
		}
		obj.close();
	}

}
