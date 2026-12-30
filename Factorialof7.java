package javaassignment;

public class Factorialof7 {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int number = 7;
		long factorial = 1;
		for(int i= 1;i<=number;i++)
		{
			factorial*=i;
		}
		System.out.println("Factorial of "+number+"is "+factorial+".");

	}

}
