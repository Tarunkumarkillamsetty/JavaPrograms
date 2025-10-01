package tasks.com;

public class Calculator {
	
	
	public static void main(String[] args) {
		
		Calculator cal = new Calculator();
		
		cal.sum(10,20);
		cal.sum(15,20);
		cal.sum(15,20,30);
		cal.sum(10,20,30,40);
	//	cal.sum();
	}
	
//	public void sum (int a , int b) {
//		
//		System.out.println(a+b);
//	}
//	public void sum (int a , int b,int c) {
//		
//		System.out.println(a+b+c);
//	}
	// variable arguments;
	public void sum(int...in) {
		int sum=0;
		for(int a : in) {
			
			sum+=a;
		}
		
		System.out.println(sum);
		
	}

}
