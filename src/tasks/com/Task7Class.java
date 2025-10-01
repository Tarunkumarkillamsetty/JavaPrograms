package tasks.com;

import java.util.Scanner;

public class Task7Class {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Character : ");
		
		String character = sc.nextLine();
		
		System.out.println("Enter the Number 1 : ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter the Number2 : ");
		int num2 = sc.nextInt();
		
		switch (character) {
		case "+":
			System.out.println(num1 + num2);
			break;
		case "-" :
			System.out.println(num1 - num2);
			break;
		case "*":
			System.out.println(num1 * num2);
			break;
		case "/" :
			System.out.println(num1 / num2);
			break;
		case "%" :
			System.out.println(num1 % num2);
			break;
		default :
			System.out.println("Invalid");
			break;	
		
		}
	}
}
