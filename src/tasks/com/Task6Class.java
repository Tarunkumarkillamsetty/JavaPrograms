package tasks.com;

import java.util.Scanner;

public class Task6Class {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a Menu : ");
		int num = sc.nextInt();
		
		switch (num) {
		case 1: 
			System.out.println("Your chicken 65 order is placed");
			break;
		case 2 :
			System.out.println("Your panner order is placed");
			break;
		case 3 :
			System.out.println("Your Biryani order is placed");
			break;
		default :
			System.out.println("No order");
		}
		
	}
}
