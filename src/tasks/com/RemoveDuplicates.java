package tasks.com;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicates {
	
	public static void main(String[] args) {
		
		ArrayList <Integer> nums = new ArrayList<Integer>(Arrays.asList(25,35,3,6,55,22,66,25,22,66,90));
		
		System.out.println(nums);
		
		ArrayList<Integer> res= new ArrayList<Integer>();
		
		for(Integer i : nums){
			
			if(!res.contains(i)) {
				res.add(i);
			}
		}
		System.out.println(res);
		
		
	}

}
