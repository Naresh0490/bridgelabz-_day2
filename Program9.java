package com.bridge;

import java.util.Scanner;

public class Program9 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		char ch=scanner.next().charAt(0);
		checkVowelConsonant(ch);
	}
	public static void checkVowelConsonant(char ch)
	{
		switch(ch)
		{
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'A':
			case 'E':
			case 'I':
			case 'O':
			case 'U':
				System.out.println("Vowel");
				break;
			default:
				System.out.println("Consonant");
			
			
				
		}
	}

}
