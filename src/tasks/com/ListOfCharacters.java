package tasks.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class ListOfCharacters {
	
	public static void main(String[] args) {
		
		ArrayList <Character> chars = new ArrayList <Character>(Arrays.asList('A','A','B','C','C'));
		
		System.out.println(chars);
		
		HashMap <Character , Integer> result = new HashMap<Character , Integer>();
		
		for(Character ch : chars) {
			if(result.containsKey(ch)) {
				Integer count = result.get(ch);
				result.put(ch, count+1);
			}else {
				result.put(ch, 1);
				
			}

		}
		
		System.out.println(result);
		
	}

}
