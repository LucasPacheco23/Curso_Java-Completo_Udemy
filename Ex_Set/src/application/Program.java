package application;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import entities.Student;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Set<Student> set = new HashSet();
		
		System.out.print("How many students for course A? ");
		int na = sc.nextInt();
		for (int i=0; i< na; i++) {
			int userCode = sc.nextInt();
			
			set.add(new Student(userCode));
		}
		System.out.print("How many students for course B? ");
		int nb = sc.nextInt();
		for (int i=0; i< nb; i++) {
			int userCode = sc.nextInt();
			
			set.add(new Student(userCode));
		}
		System.out.print("How many students for course C? ");
		int nc = sc.nextInt();
		for (int i=0; i< nc; i++) {
			int userCode = sc.nextInt();
			
			set.add(new Student(userCode));
		}
		
		System.out.println("Total students: " + set.size());
		
		
		sc.close();
	}

}
