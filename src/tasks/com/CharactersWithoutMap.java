package tasks.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class CharactersWithoutMap {
	
	public static void main(String[] args) {
		
		ArrayList <Character> list = new ArrayList<Character>(Arrays.asList('A','B','A','C','B'));
		
//		Scanner sc = new Scanner(System.in);
		
		System.out.println(list);
		
//		for(int i=0;i<5;i++) {
//			char c = sc.next().charAt(0);
//			list.add(c);
//		}
		int[] arr = new int[97];
		for(char c :list ) {
			int num = c;
			arr[num]++;
		}
		for(int i=0;i<97;i++) {
			if(arr[i]!=0) {
			System.out.println((char)i +" : "+ arr[i]);
			}
		}
		
	}

}
