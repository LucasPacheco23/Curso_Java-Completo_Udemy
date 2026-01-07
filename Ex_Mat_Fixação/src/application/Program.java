package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int m = sc.nextInt();
		int n = sc.nextInt();
		
		int[][] mat = new int[m][n];
		
		for (int i=0; i<mat.length; i++) {
			for (int j=0; j<mat[i].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}
		int x = sc.nextInt();
		for (int i=0; i<mat.length; i++) {
			for (int j=0; j<mat[i].length; j++) {
				if (mat[i][j] == x) {
					System.out.printf("Position " + i + "," + j + "%n");
					if (j > 0) {
						System.out.printf("Left: " + mat[i][j-1] + "%n");
					}
					if (i > 0) {
						System.out.printf("Up: " + mat[i-1][j] + "%n");
					}
					if (j < mat[i].length-1) {
						System.out.printf("Rigth: " + mat[i][j+1] + "%n");
					}
					if (i < mat.length-1) {
						System.out.printf("Down: " + mat[i+1][j] + "%n");
					}
				}
			}
		}
		
		sc.close();
	}

}
