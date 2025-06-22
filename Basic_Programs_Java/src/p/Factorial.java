package p;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) 
	{
		Scanner obj=new Scanner(System.in);	
		int n=obj.nextInt();
		int temp=n;
		int k=1;
		while(temp>0)
		{
			k=k*temp;
			temp--;
		}
		System.out.println(n+" Factorial is : "+k);
		obj.close();
	}

}
