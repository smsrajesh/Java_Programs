package p;

import java.util.Scanner;

public class Max_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner obj=new Scanner(System.in);
		int n=obj.nextInt();
		int a[]=new int[n];
		int max=0;
		for(int i=0;i<n;i++)
		{
			a[i]=obj.nextInt();
		}
		for (int i = 0; i < a.length; i++) {
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("Maximun_Number is "+max);
		
		obj.close();
		

	}

}
