package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Person;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantas pessoas serao digitadas? ");
		int n = sc.nextInt();
		
		Person[] vect = new Person[n];
		
		for (int i=0; i<vect.length; i++) {
			System.out.printf("Dados da " + i+1 + "a pessoa:%n");
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Age: ");
			int age = sc.nextInt();
			System.out.print("Heigth: ");
			double heigth = sc.nextDouble();
			vect[i] = new Person(name, age, heigth);
		}
		
		double sum=0.0;
		for (int i=0; i<vect.length; i++) {
			sum += vect[i].getHeigth();
		}
		double average = sum/vect.length;
		System.out.println();
		System.out.printf("Altura média: %.2f%n", average);
		
		double sum16=0.0;
		for (int i=0; i<vect.length; i++) {
			if (vect[i].getAge() < 16) {
				sum16++;
			}
		}
		double percent16 = sum16 * 100 / vect.length;
		System.out.printf("Pessoas com menos de 16 anos: %.2f%%", percent16);
		System.out.println();
		for (int i=0; i<vect.length; i++) {
			if(vect[i].getAge() < 16) {
				System.out.println(vect[i].getName());
			}
		}
		
		sc.close();
	}

}
