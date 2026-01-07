package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Company;
import entities.Individual;
import entities.TaxPayers;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<TaxPayers> listTaxPayers = new ArrayList<>();
		
		System.out.print("Enter yhe number of tax payers: ");
		int n = sc.nextInt();
		
		for (int i=1; i<=n; i++) {
			System.out.printf("Tax payer #" + i + " data:\n");
			System.out.print("Individual or company (i/c)? ");
			char ch = sc.next().charAt(0);
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Anual income: ");
			double anualIncome = sc.nextDouble();
			if (ch == 'i') {
				System.out.print("Health expenditures: ");
				double healthExpenditures = sc.nextDouble();
				TaxPayers taxPayer = new Individual(name, anualIncome, healthExpenditures);
				listTaxPayers.add(taxPayer);
			}
			else {
				System.out.print("Numbre of employees: ");
				int numberOfEmployees = sc.nextInt();
				TaxPayers taxPayer = new Company(name, anualIncome, numberOfEmployees);
				listTaxPayers.add(taxPayer);
			}
		}
		
		System.out.println();
		System.out.println("Taxes paid:");
		for (TaxPayers tp : listTaxPayers) {
			System.out.print(tp.toString());
		}
		System.out.println();
		double sum = 0;
		for (TaxPayers tp : listTaxPayers) {
			sum += tp.tax();
		}
		System.out.printf("Total taxes: $ %.2f", sum);
		sc.close();
	}

}
