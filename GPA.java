package demo;

import java.util.ArrayList;
import java.util.Scanner;

public class GPA {

	public static void main(String args[]) {
		
		System.out.println("How many courses you have for the current semester ? ");
		Scanner scanner = new Scanner(System.in);
		
		int courses = scanner.nextInt();
		double sum = 0.0, avg = 0.0;
		
		ArrayList<Double> nbCourse = new ArrayList<Double>(courses);
		for(int i=0; i<courses; i++) {
			System.out.println("Enter your average of coure "+(i+1)+" : ");
			double val = scanner.nextDouble();
			nbCourse.add(val);
			sum += val;
		}
		
		avg = sum/courses;
		
		System.out.println("Sum: "+sum );
		System.out.println("Average: "+avg);
		
		if(avg>90) {
			System.out.println("You have 'A' Grade.");
		}
		else if(avg>80 && avg<=90) {
			System.out.println("You have 'B' Grade.");
		}
		else if(avg>70 && avg<=80) {
			System.out.println("You have 'C' Grade.");
		}
		else if(avg>60 && avg<=70) {
			System.out.println("You have 'D' Grade.");
		}
		else if(avg>60 && avg<=70) {
			System.out.println("You have 'E1' Grade.");
		}
		else if(avg>50 && avg<=60) {
			System.out.println("You have 'E2' Grade.");
		}
		else {
			System.out.println("You have Failed.");
		}
	}
	
	
}
