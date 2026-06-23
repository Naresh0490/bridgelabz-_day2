package com.bridge;

import java.util.Scanner;

public class Program3 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int sum=0;
		while(N>=0)
		{
			sum+=N;
			N--;
		}
		System.out.println(sum);
	}

}
