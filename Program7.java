package com.bridge;

import java.util.Scanner;

public class Program7 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		reverseNumber(N);
	}
	public static void reverseNumber(int n)
	{
		int rev=0;
		for(;n>0;n=n/10)
		{
			int d=n%10;
			rev=rev*10+d;
		}
		System.out.println(rev);
	}

}
