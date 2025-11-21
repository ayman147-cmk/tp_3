 // package tp3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Entrer la valeur de n:");
		Scanner input = new Scanner(System.in);
		int n = input.nextInt();
		double somme = 0;

		for (int i = 1; i <= n; i++) {
			somme = somme + 1.0 / i;
		}
		
		System.out.println(somme);
		input.close();

	}

}

/*
Microsoft Windows [version 10.0.19045.6466]
(c) Microsoft Corporation. Tous droits réservés.

C:\Users\USER\Desktop\java-tp-3\Exercice-1-tp3>javac Main.java

C:\Users\USER\Desktop\java-tp-3\Exercice-1-tp3>java Main
Entrer la valeur de n:
2
1.5

C:\Users\USER\Desktop\java-tp-3\Exercice-1-tp3>
*/
