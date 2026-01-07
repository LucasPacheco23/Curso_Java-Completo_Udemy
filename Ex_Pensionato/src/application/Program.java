package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Room;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Room[] reserve = new Room[10];
		
		System.out.print("How many rooms will be rented? ");
		int n = sc.nextInt();
		
		for (int i=0; i<n; i++) {
			System.out.printf("Rent #" + (i+1) + ":%n");
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Email: ");
			String email = sc.nextLine();
			System.out.print("Room: ");
			int room = sc.nextInt();
			reserve[room] = new Room(name, email, room);
			System.out.println();
		}
		System.out.println("Busy rooms:");
		for (int i=0; i<reserve.length; i++) {
			if (reserve[i] != null) {
				System.out.println(reserve[i].toString());
			}
		}
		
		sc.close();

	}

}
