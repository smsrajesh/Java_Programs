package p;

import java.util.Scanner;

public class Even_Odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);	
		int a=obj.nextInt();
		if (a%2==0) {
			System.out.println("even");
		}
		else {
			System.out.println("odd");
		}
		
		obj.close();

	}

}
