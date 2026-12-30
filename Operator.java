package javaassignment;

import java.util.Scanner;

public class Operator {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter first number: ");
		double a = sc.nextDouble();
		
		System.out.println("Enter Second number: ");
		double b = sc.nextDouble();
		
		System.out.println("Enter an operator(+,-,*,/,%): ");
		
			char operator = sc.next().charAt(0);
			
			
			switch (operator)
			{
			case '+' :
				System.out.println("Result: "+(a+b));
				break;
			case '-' :
				System.out.println("Result: "+(a-b));
				break;
			case '*':
			System.out.println("Result: "+(a*b));
			break;
			case '/' :
				if(b!=0) 
				{
					System.out.println("Result: "+(a/b));
				}
				else
				{
					System.out.println("Cannot devide by zero");
				}
				
				
				break;
			case '%':
				if(b!=0)
				{
					System.out.println("Result: "+(a%b));

				
				}
				else
				{
					System.out.println("Cannot find modulus by zero");
					
				}
				
				break;
				default:
					System.out.println("Invalid Operator.");
								
				
			
			}
			sc.close();

	}

}
