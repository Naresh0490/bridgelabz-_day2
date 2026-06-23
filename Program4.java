package com.bridge;

import java.util.Scanner;

public class Program4 {

	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int res = reverse(N);
		System.out.println(res);
	}
	public static int reverse(int n)
	{
		int rev=0;
		while(n!=0)
		{
			int d=n%10;
			rev=rev*10+d;
			n=n/10;
		}
		return rev;
	}

}
