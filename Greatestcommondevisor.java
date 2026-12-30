package javaassignment;

import java.util.Scanner;

public class Greatestcommondevisor {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter First Number: ");
		int a =sc.nextInt();
		
		System.out.println("Enter second number: ");
		int b = sc.nextInt();
		
		int x = Math.abs(a);
		int y = Math.abs(b);
		
		while (y!=0)
		{
			int remainder = x % y;
			x = y;
			y = remainder;
			
		}
		System.out.println("GCD of "+a+"and"+b+ "is "+ x+".");
		sc.close();
		
		

	}

}
