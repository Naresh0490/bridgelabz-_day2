package com.bridge;

import java.util.Scanner;

public class Program2 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number");
		int digit=scanner.nextInt();
		if(digit==1)
		{
			System.out.println("Unit");
		}
		else if(digit==10)
		{
			System.out.println("Ten");
		}
		else if(digit==100)
		{
			System.out.println("Hundred");
		}
		else if(digit==1000)
		{
			System.out.println("Thousand");
		}
		else
		{
			System.out.println("Invalid-Input");
		}
	}

}
