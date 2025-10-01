package tasks.com;

public class Task4Class {
	public static void main(String[] args) {
		int marks = 99;
	String grade=	(marks > 90) && (marks<=100) ? "Grade A":
		(marks > 70) && (marks<=90)	? "Grade B" :
		(marks > 50) && (marks<=70)	? "Grade C" :
		(marks > 0) && (marks<=50) ? "Fail" : "invalid Marks";
	
	System.out.println(marks +" marks : "+grade);
	}
}
