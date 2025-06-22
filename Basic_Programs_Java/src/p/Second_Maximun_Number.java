package p;

import java.util.Scanner;

public class Second_Maximun_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner obj=new Scanner(System.in);
		int n=obj.nextInt();
		int a[]=new int[n];
		int max=0,smax=0;
		for(int i=0;i<n;i++)
		{
			a[i]=obj.nextInt();
		}
		for (int i = 0; i < a.length; i++) {
			
			if(a[i]>max)
			{
				smax=max;
				max=a[i];
			}
			else if(a[i]>smax && max>smax)
			{
				smax=a[i];
			}
		}
		
		System.out.println("Second_Maximun_Number is "+smax);
		obj.close();
	}

}
