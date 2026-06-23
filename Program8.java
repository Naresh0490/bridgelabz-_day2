package com.bridge;

import java.util.Scanner;

public class Program8 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N =scanner.nextInt();
		reverse(N);
		System.out.println(rev);
	}
	static int rev=0;
	public static void reverse(int n)
	{
		if(n==0)
		{
			return;
		}
		int d=n%10;
		rev=rev*10+d;
		reverse(n/10);
	}

}
