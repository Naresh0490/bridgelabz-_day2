package com.bridge;

import java.util.Scanner;

public class Program5 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		sumOfNaturalNumbers(N);
	}
	public static void sumOfNaturalNumbers(int n)
	{
		int sum=0;
		for(int i=1;i<=n;i++)
		{
			sum+=i;
		}
		System.out.println(sum);
	}

}
