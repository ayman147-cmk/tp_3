 // package tp3;

import java.util.Scanner;

public class Tableau {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			int nombre = 2 * i + 1;
			System.out.println(nombre + " a pour carre " + (nombre * nombre));
		}
	}
}


/*
Microsoft Windows [version 10.0.19045.6466]
(c) Microsoft Corporation. Tous droits réservés.

C:\Users\USER\Desktop\java-tp-3\Exercice-3-tp-3>javac Tableau.java

C:\Users\USER\Desktop\java-tp-3\Exercice-3-tp-3>java Tableau
5
1 a pour carre 1
3 a pour carre 9
5 a pour carre 25
7 a pour carre 49
9 a pour carre 81

C:\Users\USER\Desktop\java-tp-3\Exercice-3-tp-3>

*/