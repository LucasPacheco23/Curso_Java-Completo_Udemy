package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourcedEmployee;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of employees: ");
		int n = sc.nextInt();
		
		List<Employee> listEmployee = new ArrayList<>();
		
		for (int i=0; i<n; i++) {
			System.out.printf("Employee #" + (i+1) + " data:\n");
			System.out.print("Outsourced (y/n)? ");
			char x = sc.next().charAt(0);
			if (x == 'n') {
				System.out.print("Name: ");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.print("Hours: ");
				int hours = sc.nextInt();
				System.out.print("Value per hour: ");
				double valuePerHour = sc.nextDouble();
				
				Employee employee = new Employee(name, hours, valuePerHour);
				listEmployee.add(employee);
			}
			else {
				System.out.print("Name: ");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.print("Hours: ");
				int hours = sc.nextInt();
				System.out.print("Value per hour: ");
				double valuePerHour = sc.nextDouble();
				System.out.print("Additional charge: ");
				double additionalCharge = sc.nextDouble();
				
				Employee employee = new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge);
				listEmployee.add(employee);
			}
		}
		System.out.println();
		System.out.println("Payments:");
		for (Employee emp : listEmployee) {
			System.out.println(emp.toString());
		}
		sc.close();
	}

}
