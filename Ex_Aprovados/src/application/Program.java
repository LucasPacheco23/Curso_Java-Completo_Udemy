package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Student;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantos alunos serao digitados? ");
		int n = sc.nextInt();
		
		Student[] vect = new Student[n];
		
		for (int i=0; i<vect.length; i++) {
			System.out.printf("Digite nome, primeira e segunda nota do " + (i+1) + "o aluno:%n");
			sc.nextLine();
			String name = sc.nextLine();
			double n1 = sc.nextDouble();
			double n2 = sc.nextDouble();
			vect[i] = new Student(name, n1, n2);
		}
		System.out.println("Alunos aprovados:");
		for (int i=0; i<vect.length; i++) {
			double avg = (vect[i].n1 + vect[i].n2) / 2.0;
			if (avg >= 6.0) {
				System.out.println(vect[i].name);
			}
		}
		
		sc.close();
	}

}
